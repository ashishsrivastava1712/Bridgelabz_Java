/*
 * Program     : Gym Membership Management System
 * Description : Tracks fitness center members via an encapsulated FitnessMember class
 *               storing member ID, name, plan tier, enrollment date, and monthly dues,
 *               with annual fee calculation and formatted membership cards.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class GymMembershipManagement {

    // Encapsulated class representing an enrolled fitness club member
    static class FitnessMember {
        private final String memberCode;
        private final String memberName;
        private String planTier;
        private final String joinDate;
        private double monthlyDues;

        // Initializes member profile with validated monthly fee
        public FitnessMember(String memberCode, String memberName, String planTier,
                             String joinDate, double monthlyDues) {
            this.memberCode = memberCode;
            this.memberName = memberName;
            this.planTier = planTier;
            this.joinDate = joinDate;
            this.monthlyDues = Math.max(monthlyDues, 0.0);
        }

        public String getMemberCode() {
            return memberCode;
        }

        public String getMemberName() {
            return memberName;
        }

        public String getPlanTier() {
            return planTier;
        }

        public String getJoinDate() {
            return joinDate;
        }

        public double getMonthlyDues() {
            return monthlyDues;
        }

        // Updates membership plan tier and corresponding monthly subscription fee
        public void updatePlan(String newTier, double newMonthlyDues) {
            if (newMonthlyDues >= 0) {
                this.planTier = newTier;
                this.monthlyDues = newMonthlyDues;
            }
        }

        // Computes full annual fee across twelve billing cycles
        public double calculateYearlyDues() {
            return monthlyDues * 12.0;
        }

        // Prints formatted membership overview card
        public void printMembershipCard() {
            System.out.println("\n========= GYM MEMBERSHIP CARD =========");
            System.out.println("Member ID       : " + memberCode);
            System.out.println("Member Name     : " + memberName);
            System.out.println("Membership Plan : " + planTier);
            System.out.println("Join Date       : " + joinDate);
            System.out.printf("Monthly Fee     : INR %.2f%n", monthlyDues);
            System.out.printf("Annual Fee      : INR %.2f%n", calculateYearlyDues());
            System.out.println("=======================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Fitness Club Enrollment Desk ===");
        // Gather gym member inputs from console
        System.out.print("Enter Member ID (e.g., GYM-509): ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Member Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Membership Tier (Basic / Gold / Platinum): ");
        String tier = scanner.nextLine().trim();

        System.out.print("Enter Join Date (DD/MM/YYYY): ");
        String date = scanner.nextLine().trim();

        System.out.print("Enter Monthly Fee (INR): ");
        double monthlyFee = scanner.nextDouble();

        // Build FitnessMember object and display annual fee summary
        FitnessMember member = new FitnessMember(id, name, tier, date, monthlyFee);
        member.printMembershipCard();

        scanner.close();
    }
}
