/*
 * Program     : Customer Account Recovery System
 * Description : Banking utility that resolves customer accounts by registered mobile number
 *               using Optional.ofNullable(), filter(), map(), orElse(), orElseGet(), and ifPresent()
 *               to handle inactive or missing accounts safely without NullPointerException.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.UUID;

public class CustomerAccountRecoverySystem {

    // Represents an individual bank account tied to a mobile number
    static class BankAccount {
        private final String accountNumber;
        private final String holderName;
        private final String mobileNumber;
        private final double balance;
        private final boolean active;

        public BankAccount(String accountNumber, String holderName, String mobileNumber, double balance, boolean active) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.mobileNumber = mobileNumber;
            this.balance = balance;
            this.active = active;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public String getHolderName() {
            return holderName;
        }

        public String getMobileNumber() {
            return mobileNumber;
        }

        public double getBalance() {
            return balance;
        }

        public boolean isActive() {
            return active;
        }

        // Returns a masked account string for safe customer display
        public String toMaskedSummary() {
            String suffix = accountNumber.length() > 4
                    ? accountNumber.substring(accountNumber.length() - 4)
                    : accountNumber;
            return String.format("Holder: %s | A/C: XXXX-%s | Balance: Rs. %.2f | Status: %s",
                    holderName, suffix, balance, active ? "ACTIVE" : "INACTIVE");
        }
    }

    // Stores and retrieves customer accounts keyed by registered mobile number
    static class AccountDirectory {
        private final Map<String, BankAccount> accountsByMobile = new HashMap<>();

        // Registers a customer account against a normalized mobile number
        public void registerAccount(BankAccount account) {
            if (account != null && account.getMobileNumber() != null) {
                accountsByMobile.put(account.getMobileNumber().trim(), account);
            }
        }

        // Safely wraps a nullable map lookup inside an Optional
        public Optional<BankAccount> lookupByMobile(String mobileNumber) {
            if (mobileNumber == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(accountsByMobile.get(mobileNumber.trim()));
        }

        // Retrieves only an active account for the given mobile number
        public Optional<BankAccount> findActiveAccount(String mobileNumber) {
            return lookupByMobile(mobileNumber)
                    .filter(BankAccount::isActive);
        }

        // Returns the account holder name or a default placeholder if unavailable
        public String resolveHolderName(String mobileNumber) {
            return findActiveAccount(mobileNumber)
                    .map(BankAccount::getHolderName)
                    .orElse("Unregistered / Inactive Customer");
        }

        // Returns an existing account number or lazily generates a temporary recovery ticket
        public String resolveAccountOrRecoveryTicket(String mobileNumber) {
            return findActiveAccount(mobileNumber)
                    .map(BankAccount::getAccountNumber)
                    .orElseGet(() -> generateRecoveryTicket(mobileNumber));
        }

        // Lazily creates a one-time reference code when no active account exists
        private String generateRecoveryTicket(String mobileNumber) {
            String shortToken = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            return "REC-" + shortToken + " (for " + (mobileNumber == null ? "UNKNOWN" : mobileNumber.trim()) + ")";
        }
    }

    // Seeds a few initial sample accounts so the user can test immediately or add more
    private static void seedInitialAccounts(AccountDirectory directory) {
        directory.registerAccount(new BankAccount("SBIN0048291", "Ashish Srivastava", "9876543210", 48500.75, true));
        directory.registerAccount(new BankAccount("SBIN0091422", "Priya Nair", "9123456780", 125000.00, true));
        directory.registerAccount(new BankAccount("SBIN0033719", "Rohan Kulkarni", "9988776655", 2400.50, false));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccountDirectory directory = new AccountDirectory();
        seedInitialAccounts(directory);

        System.out.println("=== Customer Account Recovery System ===");
        System.out.print("How many additional accounts do you want to register? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        // Collect additional customer accounts from user input
        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Account Entry #" + i + " ---");
            System.out.print("Account Number : ");
            String accNo = scanner.nextLine().trim();
            System.out.print("Holder Name    : ");
            String holder = scanner.nextLine().trim();
            System.out.print("Mobile Number  : ");
            String mobile = scanner.nextLine().trim();
            System.out.print("Balance (Rs.)  : ");
            double balance = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Is Active? (true/false): ");
            boolean active = Boolean.parseBoolean(scanner.nextLine().trim());

            directory.registerAccount(new BankAccount(accNo, holder, mobile, balance, active));
        }

        // Interactive account recovery lookup loop
        System.out.print("\nEnter registered mobile number to recover account: ");
        String queryMobile = scanner.nextLine().trim();

        Optional<BankAccount> rawMatch = directory.lookupByMobile(queryMobile);
        Optional<BankAccount> activeMatch = directory.findActiveAccount(queryMobile);

        System.out.println("\n--- Recovery Result ---");
        // Notify customer directly when an active account is present
        activeMatch.ifPresent(account ->
                System.out.println("Verified Active Account -> " + account.toMaskedSummary()));

        // Distinguish between an inactive account and a completely unknown mobile number
        if (activeMatch.isEmpty()) {
            String reason = rawMatch
                    .map(acc -> "Account found for " + acc.getHolderName() + ", but it is currently INACTIVE.")
                    .orElse("No bank account is linked to mobile number: " + queryMobile);
            System.out.println("Notice: " + reason);
        }

        // Demonstrate orElse() for constant fallback and orElseGet() for lazy recovery ticket generation
        System.out.println("Resolved Holder Name   : " + directory.resolveHolderName(queryMobile));
        System.out.println("Account / Ticket Ref   : " + directory.resolveAccountOrRecoveryTicket(queryMobile));

        scanner.close();
    }
}
