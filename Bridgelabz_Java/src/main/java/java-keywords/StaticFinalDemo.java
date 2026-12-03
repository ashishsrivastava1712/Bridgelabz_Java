/*
 * Program     : Static and Final Keywords Demonstration
 * Description : Illustrates Java's static variables, static initializer blocks,
 *               static methods, final constants, final methods, and final
 *               classes within an interactive banking account workflow.
 * Author      : Ashish Srivastava
 * Date        : 07/10/2026
 */

import java.util.Scanner;

public class StaticFinalDemo {

    // Final class cannot be subclassed, guaranteeing immutable bank policy constants
    static final class BankPolicy {
        public static final String BANK_NAME = "Horizon National Bank";
        public static final double SAVINGS_INTEREST_RATE = 4.25;
        public static final double MIN_OPENING_BALANCE = 500.0;

        // Private constructor prevents instantiation of utility constant class
        private BankPolicy() {
        }

        // Static utility method to display universal banking regulations
        public static void printPolicyBanner() {
            System.out.println("==========================================");
            System.out.println("  " + BANK_NAME + " - Core Policy");
            System.out.printf("  Savings Interest : %.2f%% p.a.%n", SAVINGS_INTEREST_RATE);
            System.out.printf("  Minimum Balance  : Rs. %.2f%n", MIN_OPENING_BALANCE);
            System.out.println("==========================================");
        }
    }

    // Account class showing static counters, static blocks, final fields, and final methods
    static class BankAccount {
        // Static variable shared across every BankAccount instance
        private static int totalAccountsCreated;

        // Static initializer block runs once when BankAccount class is loaded into memory
        static {
            totalAccountsCreated = 0;
            System.out.println("[Static Block] BankAccount registry initialized (count = 0).");
        }

        // Final instance variable assigned once in constructor and immutable thereafter
        private final String accountNumber;
        private String holderName;
        private double balance;

        // Constructor registers each new account and increments the shared static counter
        public BankAccount(String holderName, double initialDeposit) {
            totalAccountsCreated++;
            this.accountNumber = String.format("HNB-%04d", totalAccountsCreated);
            this.holderName = holderName;
            this.balance = Math.max(BankPolicy.MIN_OPENING_BALANCE, initialDeposit);
        }

        // Static method reads class-level state without needing an object instance
        public static int getTotalAccountsCreated() {
            return totalAccountsCreated;
        }

        // Final method prevents subclasses from altering official annual interest calculation
        public final double calculateAnnualInterest() {
            return balance * (BankPolicy.SAVINGS_INTEREST_RATE / 100.0);
        }

        // Adds funds to the account if deposit amount is positive
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        // Displays account summary along with immutable account number and computed interest
        public void displayAccountSummary() {
            System.out.println("\n--- Account Summary ---");
            System.out.println("Bank Name      : " + BankPolicy.BANK_NAME);
            System.out.println("Account Number : " + accountNumber + " (final / immutable)");
            System.out.println("Account Holder : " + holderName);
            System.out.printf("Current Balance: Rs. %.2f%n", balance);
            System.out.printf("Annual Interest: Rs. %.2f%n", calculateAnnualInterest());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display bank-wide constants from the final BankPolicy class
        BankPolicy.printPolicyBanner();

        // Collect details for the first bank account
        System.out.print("\nEnter first account holder name: ");
        String firstHolder = scanner.nextLine().trim();
        System.out.print("Enter opening deposit (Rs., min 500): ");
        double firstDeposit = scanner.nextDouble();
        scanner.nextLine(); // Clear newline

        BankAccount firstAccount = new BankAccount(firstHolder, firstDeposit);

        // Collect details for the second bank account to demonstrate shared static counter
        System.out.print("\nEnter second account holder name: ");
        String secondHolder = scanner.nextLine().trim();
        System.out.print("Enter opening deposit (Rs., min 500): ");
        double secondDeposit = scanner.nextDouble();

        BankAccount secondAccount = new BankAccount(secondHolder, secondDeposit);

        // Optional top-up on the first account
        System.out.print("\nEnter additional deposit for " + firstHolder + " (Rs.): ");
        double topUp = scanner.nextDouble();
        firstAccount.deposit(topUp);

        // Print individual summaries and total shared static account count
        firstAccount.displayAccountSummary();
        secondAccount.displayAccountSummary();
        System.out.println("\nTotal Accounts Created (static counter): " + BankAccount.getTotalAccountsCreated());

        scanner.close();
    }
}
