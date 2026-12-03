/*
 * Program     : Library Member Management
 * Description : Manages library patron accounts with ID, name, membership type,
 *               books borrowed, and overdue days, using instance methods to
 *               calculate late fines and print patron account summaries.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.variablesandmethods;

import java.util.Scanner;

public class LibraryMember {

    // Instance variables storing patron membership and borrowing state
    private String memberId;
    private String patronName;
    private String membershipTier;
    private int borrowedCount;
    private int overdueDays;

    // Parameterized constructor initializing library patron details
    public LibraryMember(String memberId, String patronName, String membershipTier,
                         int borrowedCount, int overdueDays) {
        this.memberId = memberId;
        this.patronName = patronName;
        this.membershipTier = membershipTier;
        this.borrowedCount = Math.max(0, borrowedCount);
        this.overdueDays = Math.max(0, overdueDays);
    }

    // Determines daily late fee rate depending on membership tier
    public double getDailyFineRate() {
        String tier = membershipTier.trim().toLowerCase();
        if (tier.equals("student")) {
            return 2.0; // Concessional rate for students
        } else if (tier.equals("faculty") || tier.equals("premium")) {
            return 3.0;
        } else {
            return 5.0; // Standard public member rate
        }
    }

    // Computes total late fee across all borrowed books and overdue days
    public double calculateLateFee() {
        return borrowedCount * overdueDays * getDailyFineRate();
    }

    // Displays formatted patron summary on console
    public void displayPatronSummary() {
        System.out.println("\n===== Library Member Summary =====");
        System.out.println("Member ID       : " + memberId);
        System.out.println("Patron Name     : " + patronName);
        System.out.println("Membership Type : " + membershipTier);
        System.out.println("Books Borrowed  : " + borrowedCount);
        System.out.println("Overdue Days    : " + overdueDays);
        System.out.printf("Fine Rate/Day   : Rs. %.2f per book%n", getDailyFineRate());
        System.out.printf("Total Late Fee  : Rs. %.2f%n", calculateLateFee());
        System.out.println("==================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read library member inputs from console
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Patron Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Membership Type (Student / Standard / Faculty): ");
        String tier = scanner.nextLine().trim();

        System.out.print("Enter Number of Books Borrowed: ");
        int books = scanner.nextInt();

        System.out.print("Enter Number of Overdue Days (0 if on time): ");
        int overdue = scanner.nextInt();

        // Create LibraryMember object and show computed late fee
        LibraryMember member = new LibraryMember(id, name, tier, books, overdue);
        member.displayPatronSummary();

        scanner.close();
    }
}
