/*
 * Program     : Savings Account Management with Access Modifiers
 * Description : Demonstrates public, protected, and private access modifiers in a banking
 *               hierarchy (BaseBankAccount and InterestSavingsAccount), supporting secure
 *               deposits, guarded withdrawals, and annual interest computation.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.accessmodifiers;

import java.util.Scanner;

public class SavingsAccountManagement {

    // Base bank account illustrating public, protected, and private access boundaries
    static class BaseBankAccount {
        public final String accountNumber;     // Public reference number
        protected String holderName;           // Protected holder name inherited by subclasses
        private double balance;                // Private balance modified strictly via transactions

        // Parameterized constructor initializing bank account state
        public BaseBankAccount(String accountNumber, String holderName, double openingBalance) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = Math.max(openingBalance, 0.0);
        }

        // Public read-only getter for private balance
        public double getBalance() {
            return balance;
        }

        // Credits a positive deposit amount into the account
        public void depositFunds(double amount) {
            if (amount <= 0.0) {
                System.out.println("Deposit rejected: amount must be greater than zero.");
                return;
            }
            balance += amount;
            System.out.printf("Deposited INR %.2f. Updated Balance: INR %.2f%n", amount, balance);
        }

        // Debits funds only when sufficient balance exists
        public void withdrawFunds(double amount) {
            if (amount <= 0.0) {
                System.out.println("Withdrawal rejected: amount must be positive.");
                return;
            }
            if (amount > balance) {
                System.out.printf("Insufficient balance! Available: INR %.2f%n", balance);
                return;
            }
            balance -= amount;
            System.out.printf("Withdrew INR %.2f. Remaining Balance: INR %.2f%n", amount, balance);
        }
    }

    // Specialized savings account subclass accessing inherited protected and public members
    static class InterestSavingsAccount extends BaseBankAccount {
        private final double annualInterestRate;

        public InterestSavingsAccount(String accountNumber, String holderName,
                                      double openingBalance, double annualInterestRate) {
            super(accountNumber, holderName, openingBalance);
            this.annualInterestRate = Math.max(annualInterestRate, 0.0);
        }

        // Calculates one year's simple interest based on current encapsulated balance
        public double computeAnnualInterest() {
            return getBalance() * (annualInterestRate / 100.0);
        }

        // Credits calculated annual interest into account balance via public deposit method
        public void applyAnnualInterest() {
            double earned = computeAnnualInterest();
            System.out.printf("Crediting annual interest at %.2f%%...%n", annualInterestRate);
            if (earned > 0.0) {
                depositFunds(earned);
            }
        }

        // Prints formatted account passbook summary
        public void printPassbookSummary() {
            System.out.println("\n========= SAVINGS ACCOUNT PASSBOOK =========");
            System.out.println("Account Number : " + accountNumber);
            System.out.println("Account Holder : " + holderName);
            System.out.printf("Interest Rate  : %.2f%% p.a.%n", annualInterestRate);
            System.out.printf("Current Balance: INR %.2f%n", getBalance());
            System.out.printf("Est. 1Y Int.   : INR %.2f%n", computeAnnualInterest());
            System.out.println("============================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Savings Account Management Portal ===");
        // Gather account opening details from user
        System.out.print("Enter Account Number (e.g., SB-100948): ");
        String accNum = scanner.nextLine().trim();

        System.out.print("Enter Account Holder Name: ");
        String holder = scanner.nextLine().trim();

        System.out.print("Enter Opening Balance (INR): ");
        double opening = scanner.nextDouble();

        System.out.print("Enter Annual Interest Rate (%): ");
        double rate = scanner.nextDouble();

        InterestSavingsAccount account = new InterestSavingsAccount(accNum, holder, opening, rate);
        account.printPassbookSummary();

        // Perform interactive deposit and withdrawal transactions
        System.out.print("\nEnter amount to deposit (0 to skip): ");
        double depositAmt = scanner.nextDouble();
        if (depositAmt > 0.0) {
            account.depositFunds(depositAmt);
        }

        System.out.print("Enter amount to withdraw (0 to skip): ");
        double withdrawAmt = scanner.nextDouble();
        if (withdrawAmt > 0.0) {
            account.withdrawFunds(withdrawAmt);
        }

        // Credit annual interest and display final passbook statement
        account.applyAnnualInterest();
        account.printPassbookSummary();

        scanner.close();
    }
}
