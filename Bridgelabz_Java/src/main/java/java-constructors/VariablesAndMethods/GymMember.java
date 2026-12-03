/*
 * Program     : Gym Membership Management
 * Description : Maintains fitness center member profiles with member ID, name,
 *               plan tier, join date, and monthly dues, providing methods to
 *               compute discounted annual fees and display membership cards.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.variablesandmethods;

import java.util.Scanner;

public class GymMember {

    // Instance variables for gym membership state
    private String memberId;
    private String memberName;
    private String planTier;
    private String joinDate;
    private double monthlyDues;

    // Constructor initializing a gym member record
    public GymMember(String memberId, String memberName, String planTier,
                     String joinDate, double monthlyDues) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.planTier = planTier;
        this.joinDate = joinDate;
        this.monthlyDues = Math.max(0.0, monthlyDues);
    }

    // Computes annual subscription total with a 1-month free discount for Premium plans
    public double calculateAnnualFee() {
        double standardAnnual = monthlyDues * 12;
        if (planTier.equalsIgnoreCase("Premium")) {
            // Premium members receive one month complimentary on annual billing
            return standardAnnual - monthlyDues;
        }
        return standardAnnual;
    }

    // Prints complete membership details to standard output
    public void displayMembershipCard() {
        System.out.println("\n===== Gym Membership Summary =====");
        System.out.println("Member ID    : " + memberId);
        System.out.println("Member Name  : " + memberName);
        System.out.println("Plan Tier    : " + planTier);
        System.out.println("Join Date    : " + joinDate);
        System.out.printf("Monthly Dues : Rs. %.2f%n", monthlyDues);
        System.out.printf("Annual Fee   : Rs. %.2f%n", calculateAnnualFee());
        System.out.println("==================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for member registration inputs
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Member Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Membership Type (Basic / Standard / Premium): ");
        String tier = scanner.nextLine().trim();

        System.out.print("Enter Join Date (DD/MM/YYYY): ");
        String date = scanner.nextLine().trim();

        System.out.print("Enter Monthly Fee (Rs.): ");
        double fee = scanner.nextDouble();

        // Create GymMember instance and print summary
        GymMember member = new GymMember(id, name, tier, date, fee);
        member.displayMembershipCard();

        scanner.close();
    }
}
