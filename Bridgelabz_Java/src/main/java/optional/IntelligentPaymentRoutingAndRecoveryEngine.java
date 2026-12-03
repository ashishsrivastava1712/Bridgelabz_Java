/*
 * Program     : Intelligent Payment Routing and Recovery Engine
 * Description : FinTech payment gateway that resolves valid non-expired payment instruments,
 *               routes transactions across preferred and fallback providers, and calculates
 *               gateway fees using Optional, flatMap(), map(), filter(), or(), orElseGet(),
 *               orElseThrow(), OptionalDouble, Stream API, and functional composition.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Scanner;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;

public class IntelligentPaymentRoutingAndRecoveryEngine {

    // Raised when neither preferred nor fallback instruments/providers can process a payment
    static class PaymentRoutingException extends RuntimeException {
        public PaymentRoutingException(String message) {
            super(message);
        }
    }

    // Represents an individual payment instrument such as a card, UPI handle, or wallet account
    static class PaymentInstrument {
        private final String instrumentId;
        private final String type; // CARD, UPI, WALLET
        private final double availableBalance;
        private final YearMonth expiryMonth; // Nullable for non-expiring instruments like UPI
        private final boolean preferred;
        private final boolean active;

        public PaymentInstrument(String instrumentId, String type, double availableBalance,
                                 YearMonth expiryMonth, boolean preferred, boolean active) {
            this.instrumentId = instrumentId;
            this.type = type;
            this.availableBalance = availableBalance;
            this.expiryMonth = expiryMonth;
            this.preferred = preferred;
            this.active = active;
        }

        public String getInstrumentId() {
            return instrumentId;
        }

        public String getType() {
            return type;
        }

        public double getAvailableBalance() {
            return availableBalance;
        }

        public Optional<YearMonth> getExpiryMonth() {
            return Optional.ofNullable(expiryMonth);
        }

        public boolean isPreferred() {
            return preferred;
        }

        public boolean isActive() {
            return active;
        }

        // Checks whether the instrument is unexpired relative to the current year-month
        public boolean isUnexpired() {
            return getExpiryMonth()
                    .map(exp -> !exp.isBefore(YearMonth.now()))
                    .orElse(true);
        }
    }

    // Aggregates all payment instruments owned by a customer
    static class DigitalWallet {
        private final List<PaymentInstrument> instruments = new ArrayList<>();

        public void addInstrument(PaymentInstrument instrument) {
            if (instrument != null) {
                instruments.add(instrument);
            }
        }

        public List<PaymentInstrument> getInstruments() {
            return instruments;
        }
    }

    // Represents a FinTech customer with a linked digital wallet and preferred provider code
    static class GatewayCustomer {
        private final String customerId;
        private final String fullName;
        private final String preferredProviderCode;
        private final DigitalWallet wallet;

        public GatewayCustomer(String customerId, String fullName,
                               String preferredProviderCode, DigitalWallet wallet) {
            this.customerId = customerId;
            this.fullName = fullName;
            this.preferredProviderCode = preferredProviderCode;
            this.wallet = wallet;
        }

        public String getCustomerId() {
            return customerId;
        }

        public String getFullName() {
            return fullName;
        }

        public Optional<String> getPreferredProviderCode() {
            return Optional.ofNullable(preferredProviderCode).filter(code -> !code.isBlank());
        }

        public Optional<DigitalWallet> getWallet() {
            return Optional.ofNullable(wallet);
        }
    }

    // Represents an external payment processor with health status, fee rate, and per-txn cap
    static class GatewayProvider {
        private final String providerCode;
        private final String providerName;
        private final boolean operational;
        private final double feePercent;
        private final double maxTransactionLimit;

        public GatewayProvider(String providerCode, String providerName,
                               boolean operational, double feePercent, double maxTransactionLimit) {
            this.providerCode = providerCode;
            this.providerName = providerName;
            this.operational = operational;
            this.feePercent = feePercent;
            this.maxTransactionLimit = maxTransactionLimit;
        }

        public String getProviderCode() {
            return providerCode;
        }

        public String getProviderName() {
            return providerName;
        }

        public boolean isOperational() {
            return operational;
        }

        public double getFeePercent() {
            return feePercent;
        }

        public double getMaxTransactionLimit() {
            return maxTransactionLimit;
        }

        // Calculates gateway processing fee for a transaction amount
        public double calculateFee(double amount) {
            return amount * (feePercent / 100.0);
        }
    }

    // Immutable confirmation generated upon successful payment routing
    static class TransactionReceipt {
        private final String transactionId;
        private final String customerName;
        private final String instrumentId;
        private final String instrumentType;
        private final String providerName;
        private final double baseAmount;
        private final double gatewayFee;
        private final boolean fallbackUsed;

        public TransactionReceipt(String transactionId, String customerName, String instrumentId,
                                  String instrumentType, String providerName, double baseAmount,
                                  double gatewayFee, boolean fallbackUsed) {
            this.transactionId = transactionId;
            this.customerName = customerName;
            this.instrumentId = instrumentId;
            this.instrumentType = instrumentType;
            this.providerName = providerName;
            this.baseAmount = baseAmount;
            this.gatewayFee = gatewayFee;
            this.fallbackUsed = fallbackUsed;
        }

        @Override
        public String toString() {
            return String.format(
                    "Txn ID      : %s%nCustomer    : %s%nInstrument  : %s (%s)%nProvider    : %s%n"
                            + "Amount      : Rs. %.2f%nGateway Fee : Rs. %.2f%nTotal Debit : Rs. %.2f%n"
                            + "Route Mode  : %s",
                    transactionId, customerName, instrumentId, instrumentType, providerName,
                    baseAmount, gatewayFee, baseAmount + gatewayFee,
                    fallbackUsed ? "FALLBACK RECOVERY ROUTE" : "PRIMARY PREFERRED ROUTE");
        }
    }

    // Resolves valid payment instruments using composed predicates
    static class InstrumentSelector {
        // Composes active, unexpired, and balance-sufficiency checks into a single predicate
        private Predicate<PaymentInstrument> buildEligibilityRule(double requiredAmount) {
            Predicate<PaymentInstrument> isActive = PaymentInstrument::isActive;
            Predicate<PaymentInstrument> isNotExpired = PaymentInstrument::isUnexpired;
            Predicate<PaymentInstrument> hasFunds = inst -> inst.getAvailableBalance() >= requiredAmount;
            return isActive.and(isNotExpired).and(hasFunds);
        }

        // Picks a valid preferred instrument first, otherwise falls back to highest-balance eligible instrument
        public Optional<PaymentInstrument> selectInstrument(GatewayCustomer customer, double requiredAmount) {
            Predicate<PaymentInstrument> eligible = buildEligibilityRule(requiredAmount);

            Optional<PaymentInstrument> preferred = customer.getWallet()
                    .flatMap(wallet -> wallet.getInstruments().stream()
                            .filter(PaymentInstrument::isPreferred)
                            .filter(eligible)
                            .findFirst());

            return preferred.or(() -> customer.getWallet()
                    .flatMap(wallet -> wallet.getInstruments().stream()
                            .filter(eligible)
                            .max(Comparator.comparingDouble(PaymentInstrument::getAvailableBalance))));
        }

        // Computes the highest available balance among valid instruments using OptionalDouble
        public OptionalDouble findMaxUsableBalance(GatewayCustomer customer) {
            return customer.getWallet()
                    .map(wallet -> wallet.getInstruments().stream()
                            .filter(PaymentInstrument::isActive)
                            .filter(PaymentInstrument::isUnexpired)
                            .mapToDouble(PaymentInstrument::getAvailableBalance)
                            .max())
                    .orElse(OptionalDouble.empty());
        }
    }

    // Coordinates provider selection, fee computation, and receipt generation
    private final Map<String, GatewayCustomer> customers = new HashMap<>();
    private final List<GatewayProvider> providers = new ArrayList<>();
    private final InstrumentSelector instrumentSelector = new InstrumentSelector();

    public void addCustomer(GatewayCustomer customer) {
        customers.put(customer.getCustomerId().toUpperCase(), customer);
    }

    public void addProvider(GatewayProvider provider) {
        providers.add(provider);
    }

    // Selects the preferred healthy provider or falls back to the lowest-fee healthy provider
    public Optional<GatewayProvider> selectProvider(GatewayCustomer customer, double amount) {
        Predicate<GatewayProvider> canProcess = p -> p.isOperational() && amount <= p.getMaxTransactionLimit();

        Optional<GatewayProvider> preferred = customer.getPreferredProviderCode()
                .flatMap(prefCode -> providers.stream()
                        .filter(p -> p.getProviderCode().equalsIgnoreCase(prefCode))
                        .filter(canProcess)
                        .findFirst());

        return preferred.or(() -> providers.stream()
                .filter(canProcess)
                .min(Comparator.comparingDouble(GatewayProvider::getFeePercent)));
    }

    // Executes end-to-end payment routing with composed validation and fallback recovery
    public TransactionReceipt processPayment(String customerId, double amount) {
        if (amount <= 0) {
            throw new PaymentRoutingException("Payment amount must be greater than zero.");
        }

        GatewayCustomer customer = Optional.ofNullable(customers.get(customerId.trim().toUpperCase()))
                .orElseThrow(() -> new PaymentRoutingException("Customer ID not registered: " + customerId));

        // Step 1: Resolve healthy payment provider (preferred or fallback)
        GatewayProvider provider = selectProvider(customer, amount)
                .orElseThrow(() -> new PaymentRoutingException(
                        "All payment providers are currently unavailable or below limit for Rs. " + amount));

        // Step 2: Compose amount-to-total-debit calculation function including gateway fee
        Function<Double, Double> feeCalculator = provider::calculateFee;
        double gatewayFee = feeCalculator.apply(amount);
        double totalDebit = amount + gatewayFee;

        // Step 3: Resolve valid instrument covering base amount + gateway fee
        PaymentInstrument instrument = instrumentSelector.selectInstrument(customer, totalDebit)
                .orElseThrow(() -> {
                    double maxBal = instrumentSelector.findMaxUsableBalance(customer).orElse(0.0);
                    return new PaymentRoutingException(String.format(
                            "No valid non-expired instrument covers Rs. %.2f (Max usable balance: Rs. %.2f).",
                            totalDebit, maxBal));
                });

        boolean usedPreferredProvider = customer.getPreferredProviderCode()
                .map(code -> code.equalsIgnoreCase(provider.getProviderCode()))
                .orElse(false);
        boolean fallbackUsed = !instrument.isPreferred() || !usedPreferredProvider;

        String txnId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return new TransactionReceipt(
                txnId, customer.getFullName(), instrument.getInstrumentId(),
                instrument.getType(), provider.getProviderName(), amount, gatewayFee, fallbackUsed);
    }

    // Seeds customers, instruments (including an expired card), and payment providers
    private static void seedGatewayData(IntelligentPaymentRoutingAndRecoveryEngine engine) {
        engine.addProvider(new GatewayProvider("RAZOR", "RazorPay Core", false, 1.5, 200000.0)); // Simulated outage
        engine.addProvider(new GatewayProvider("PAYU", "PayU India", true, 1.8, 150000.0));
        engine.addProvider(new GatewayProvider("CASHF", "Cashfree Express", true, 1.2, 100000.0));

        DigitalWallet ashishWallet = new DigitalWallet();
        ashishWallet.addInstrument(new PaymentInstrument("CARD-4242", "CARD", 50000.0, YearMonth.of(2024, 5), true, true)); // Expired
        ashishWallet.addInstrument(new PaymentInstrument("UPI-ASHISH", "UPI", 18000.0, null, false, true));
        ashishWallet.addInstrument(new PaymentInstrument("CARD-9811", "CARD", 75000.0, YearMonth.of(2029, 8), false, true));
        engine.addCustomer(new GatewayCustomer("CUST-01", "Ashish Srivastava", "RAZOR", ashishWallet));

        DigitalWallet priyaWallet = new DigitalWallet();
        priyaWallet.addInstrument(new PaymentInstrument("UPI-PRIYA", "UPI", 4500.0, null, true, true));
        priyaWallet.addInstrument(new PaymentInstrument("WLT-PRIYA", "WALLET", 2500.0, null, false, true));
        engine.addCustomer(new GatewayCustomer("CUST-02", "Priya Nair", "CASHF", priyaWallet));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IntelligentPaymentRoutingAndRecoveryEngine engine = new IntelligentPaymentRoutingAndRecoveryEngine();
        seedGatewayData(engine);

        System.out.println("=== Intelligent Payment Routing & Recovery Engine ===");
        System.out.print("Do you want to register a custom customer? (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            System.out.print("Customer ID            : ");
            String custId = scanner.nextLine().trim();
            System.out.print("Customer Name          : ");
            String name = scanner.nextLine().trim();
            System.out.print("Preferred Provider (RAZOR/PAYU/CASHF): ");
            String prefProv = scanner.nextLine().trim();

            DigitalWallet wallet = new DigitalWallet();
            System.out.print("How many payment instruments? ");
            int instCount = Integer.parseInt(scanner.nextLine().trim());
            for (int i = 1; i <= instCount; i++) {
                System.out.println("  -- Instrument #" + i + " --");
                System.out.print("  Instrument ID         : ");
                String id = scanner.nextLine().trim();
                System.out.print("  Type (CARD/UPI/WALLET): ");
                String type = scanner.nextLine().trim().toUpperCase();
                System.out.print("  Available Balance     : ");
                double bal = Double.parseDouble(scanner.nextLine().trim());
                System.out.print("  Expiry YYYY-MM (or NA): ");
                String expStr = scanner.nextLine().trim();
                YearMonth expiry = (expStr.isEmpty() || expStr.equalsIgnoreCase("NA")) ? null : YearMonth.parse(expStr);
                System.out.print("  Preferred? (true/false): ");
                boolean pref = Boolean.parseBoolean(scanner.nextLine().trim());
                System.out.print("  Active? (true/false)   : ");
                boolean active = Boolean.parseBoolean(scanner.nextLine().trim());

                wallet.addInstrument(new PaymentInstrument(id, type, bal, expiry, pref, active));
            }
            engine.addCustomer(new GatewayCustomer(custId, name, prefProv, wallet));
        }

        // Execute a payment routing request
        System.out.print("\nEnter Customer ID (e.g., CUST-01, CUST-02): ");
        String targetCustomer = scanner.nextLine().trim();
        System.out.print("Enter Payment Amount (Rs.): ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        System.out.println("\n--- Payment Routing Result ---");
        try {
            TransactionReceipt receipt = engine.processPayment(targetCustomer, amount);
            System.out.println("STATUS: SUCCESS");
            System.out.println(receipt);
        } catch (PaymentRoutingException ex) {
            System.out.println("STATUS: FAILED");
            System.out.println("Reason: " + ex.getMessage());
        }

        scanner.close();
    }
}
