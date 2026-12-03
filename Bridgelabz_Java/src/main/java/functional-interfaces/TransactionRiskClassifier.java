/*
 * Program     : Smart Banking - Transaction Risk Classification
 * Description : Automatically screens incoming banking transactions for risk severity
 *               using Predicate, Function, Consumer, and lambda expressions based on
 *               user-supplied transaction amounts, channels, and geography.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class TransactionRiskClassifier {

    // Monetary threshold (INR) above which a transaction receives elevated scrutiny
    private static final double HIGH_VALUE_THRESHOLD = 100000.0;

    // Static nested model representing a banking transaction awaiting clearance
    static class Transaction {
        private final String txnId;
        private final String accountHolder;
        private final double amountInr;
        private final String channel;
        private final boolean international;
        private final boolean newBeneficiary;

        Transaction(
                String txnId,
                String accountHolder,
                double amountInr,
                String channel,
                boolean international,
                boolean newBeneficiary) {
            this.txnId = txnId;
            this.accountHolder = accountHolder;
            this.amountInr = amountInr;
            this.channel = channel;
            this.international = international;
            this.newBeneficiary = newBeneficiary;
        }

        String getTxnId() {
            return txnId;
        }

        String getAccountHolder() {
            return accountHolder;
        }

        double getAmountInr() {
            return amountInr;
        }

        String getChannel() {
            return channel;
        }

        boolean isInternational() {
            return international;
        }

        boolean isNewBeneficiary() {
            return newBeneficiary;
        }
    }

    // Reads one banking transaction interactively from console input
    private static Transaction readTransaction(Scanner scanner, int index) {
        System.out.println("\n--- Banking Transaction #" + index + " ---");
        System.out.print("Transaction ID (e.g., BNK-101): ");
        String id = scanner.nextLine().trim();

        System.out.print("Account Holder Name: ");
        String holder = scanner.nextLine().trim();

        System.out.print("Transaction Amount (INR): ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Channel (UPI / WIRE / CARD / NEFT): ");
        String channel = scanner.nextLine().trim().toUpperCase();

        System.out.print("Is International Transfer? (true/false): ");
        boolean international = Boolean.parseBoolean(scanner.nextLine().trim());

        System.out.print("Is Recipient a First-Time Beneficiary? (true/false): ");
        boolean newRecipient = Boolean.parseBoolean(scanner.nextLine().trim());

        return new Transaction(id, holder, amount, channel, international, newRecipient);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Smart Banking: Transaction Risk Classifier ===");
        System.out.print("Enter number of transactions to monitor: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<Transaction> transactions = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            transactions.add(readTransaction(scanner, i));
        }

        // Predicates defining individual banking risk signals via lambda expressions
        Predicate<Transaction> highAmount = t -> t.getAmountInr() >= HIGH_VALUE_THRESHOLD;
        Predicate<Transaction> internationalTransfer = Transaction::isInternational;
        Predicate<Transaction> firstTimeRecipient = Transaction::isNewBeneficiary;
        Predicate<Transaction> highRiskChannel = t -> t.getChannel().equalsIgnoreCase("WIRE");

        // Composed Predicates for severe vs moderate risk flags
        Predicate<Transaction> criticalRiskRule =
                highAmount.and(internationalTransfer.or(firstTimeRecipient));
        Predicate<Transaction> elevatedRiskRule =
                highAmount.or(internationalTransfer.and(firstTimeRecipient)).or(highRiskChannel);

        // Function classifying every transaction into LOW, MEDIUM, or HIGH risk tier
        Function<Transaction, String> riskTierMapper = txn -> {
            if (criticalRiskRule.test(txn)) {
                return "HIGH RISK (Hold & Trigger OTP + Compliance Verification)";
            } else if (elevatedRiskRule.test(txn)) {
                return "MEDIUM RISK (Process with Real-Time SMS Confirmation)";
            }
            return "LOW RISK (Auto-Approve Immediately)";
        };

        // Consumer printing formatted compliance audit entries for each transaction
        Consumer<Transaction> auditPrinter = txn -> {
            String classification = riskTierMapper.apply(txn);
            System.out.printf("[%s] %-15s | %-4s | INR %10.2f | Intl: %-5s | NewPayee: %-5s%n",
                    txn.getTxnId(),
                    txn.getAccountHolder(),
                    txn.getChannel(),
                    txn.getAmountInr(),
                    txn.isInternational(),
                    txn.isNewBeneficiary());
            System.out.println("   Classification: " + classification);
        };

        System.out.println("\n================ TRANSACTION RISK REPORT ================");
        int suspiciousCount = 0;
        for (Transaction txn : transactions) {
            if (criticalRiskRule.test(txn) || elevatedRiskRule.test(txn)) {
                suspiciousCount++;
            }
            auditPrinter.accept(txn);
        }

        System.out.println("---------------------------------------------------------");
        System.out.println("Total Screened: " + transactions.size()
                + " | Flagged (Medium/High Risk): " + suspiciousCount);
        System.out.println("=========================================================");

        scanner.close();
    }
}
