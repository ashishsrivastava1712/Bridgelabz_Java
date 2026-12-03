/*
 * Program     : Bank Transaction Management
 * Description : Tracks banking transactions with ID, account number, type, and
 *               amount using constructors and instance methods to compute
 *               applicable processing fees and display full transaction receipts.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.variablesandmethods;

import java.util.Scanner;

public class BankTransaction {

    // Instance variables representing core transaction attributes
    private String txnId;
    private String accountNo;
    private String txnType;
    private double amount;

    // Parameterized constructor to initialize a transaction record
    public BankTransaction(String txnId, String accountNo, String txnType, double amount) {
        this.txnId = txnId;
        this.accountNo = accountNo;
        this.txnType = txnType;
        this.amount = Math.max(0.0, amount);
    }

    // Calculates processing fee according to the transaction category
    public double computeProcessingFee() {
        String normalized = txnType.trim().toLowerCase();
        if (normalized.equals("withdrawal")) {
            // 1.0% fee on withdrawals exceeding Rs. 10,000, otherwise Rs. 15 flat
            return amount > 10_000 ? amount * 0.01 : 15.0;
        } else if (normalized.equals("transfer")) {
            // 0.5% handling fee for fund transfers
            return amount * 0.005;
        } else {
            // Deposits carry zero transaction fee
            return 0.0;
        }
    }

    // Computes total debit/credit impact including processing charges
    public double computeNetAmount() {
        return amount + computeProcessingFee();
    }

    // Prints a structured receipt for the transaction
    public void printReceipt() {
        double fee = computeProcessingFee();
        System.out.println("\n===== Transaction Receipt =====");
        System.out.println("Transaction ID : " + txnId);
        System.out.println("Account Number : " + accountNo);
        System.out.println("Type           : " + txnType);
        System.out.printf("Base Amount    : Rs. %.2f%n", amount);
        System.out.printf("Service Fee    : Rs. %.2f%n", fee);
        System.out.printf("Total Impact   : Rs. %.2f%n", computeNetAmount());
        System.out.println("===============================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read transaction inputs interactively from the console
        System.out.print("Enter Transaction ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine().trim();

        System.out.print("Enter Transaction Type (Deposit / Withdrawal / Transfer): ");
        String type = scanner.nextLine().trim();

        System.out.print("Enter Transaction Amount (Rs.): ");
        double amt = scanner.nextDouble();

        // Create transaction instance and display computed summary
        BankTransaction transaction = new BankTransaction(id, accNo, type, amt);
        transaction.printReceipt();

        scanner.close();
    }
}
