/*
 * Program     : Employee Management System with Abstraction and Polymorphism
 * Description : Demonstrates abstraction and runtime polymorphism using an abstract StaffMember
 *               hierarchy for Full-Time, Part-Time, and Contract employees with distinct
 *               compensation formulas and interactive user input.
 * Author      : Ashish Srivastava
 * Date        : 09/10/2026
 */
package main.java.encapsulationpolymorphismabstractioninterfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeManagementWithAbstraction {

    // Abstract base class capturing shared attributes and polymorphic payroll contract
    static abstract class StaffMember {
        private final String staffCode;
        private final String fullName;
        private final String division;

        // Initializes common employee identity fields
        protected StaffMember(String staffCode, String fullName, String division) {
            this.staffCode = staffCode;
            this.fullName = fullName;
            this.division = division;
        }

        public String getStaffCode() {
            return staffCode;
        }

        public String getFullName() {
            return fullName;
        }

        public String getDivision() {
            return division;
        }

        // Abstract method implemented differently by each employment category
        public abstract double computeMonthlyPayout();

        // Abstract method describing the employment category label
        public abstract String getEmploymentCategory();

        // Displays formatted profile and dynamically resolved compensation
        public void printPayrollSlip() {
            System.out.println("----------------------------------------");
            System.out.println("Employee ID : " + staffCode);
            System.out.println("Name        : " + fullName);
            System.out.println("Department  : " + division);
            System.out.println("Category    : " + getEmploymentCategory());
            System.out.printf("Monthly Pay : INR %.2f%n", computeMonthlyPayout());
        }
    }

    // Represents salaried permanent staff with base pay and allowance bonus
    static class SalariedFullTime extends StaffMember {
        private final double basePay;
        private final double allowanceBonus;

        public SalariedFullTime(String staffCode, String fullName, String division,
                                double basePay, double allowanceBonus) {
            super(staffCode, fullName, division);
            this.basePay = basePay;
            this.allowanceBonus = allowanceBonus;
        }

        @Override
        public double computeMonthlyPayout() {
            // Total monthly salary combines fixed base pay and performance allowance
            return basePay + allowanceBonus;
        }

        @Override
        public String getEmploymentCategory() {
            return "Full-Time";
        }
    }

    // Represents hourly part-time contributors compensated by logged hours
    static class HourlyPartTime extends StaffMember {
        private final int loggedHours;
        private final double ratePerHour;

        public HourlyPartTime(String staffCode, String fullName, String division,
                              int loggedHours, double ratePerHour) {
            super(staffCode, fullName, division);
            this.loggedHours = loggedHours;
            this.ratePerHour = ratePerHour;
        }

        @Override
        public double computeMonthlyPayout() {
            // Compensation equals total hours worked multiplied by hourly rate
            return loggedHours * ratePerHour;
        }

        @Override
        public String getEmploymentCategory() {
            return "Part-Time";
        }
    }

    // Represents fixed-term contractors paid by project fee spread across tenure months
    static class ProjectContractor extends StaffMember {
        private final double contractValue;
        private final int tenureMonths;

        public ProjectContractor(String staffCode, String fullName, String division,
                                 double contractValue, int tenureMonths) {
            super(staffCode, fullName, division);
            this.contractValue = contractValue;
            this.tenureMonths = Math.max(tenureMonths, 1);
        }

        @Override
        public double computeMonthlyPayout() {
            // Monthly disbursement divides total contract fee evenly across active months
            return contractValue / tenureMonths;
        }

        @Override
        public String getEmploymentCategory() {
            return "Contract";
        }
    }

    // Helper method to read an employee record from user input based on selected type
    private static StaffMember captureStaffRecord(Scanner input, int serialNumber) {
        System.out.println("\nEntering details for Employee #" + serialNumber);
        System.out.print("Select Type (1 = Full-Time, 2 = Part-Time, 3 = Contract): ");
        int typeChoice = input.nextInt();
        input.nextLine(); // Clear trailing newline

        System.out.print("Enter Employee ID: ");
        String code = input.nextLine().trim();

        System.out.print("Enter Full Name: ");
        String name = input.nextLine().trim();

        System.out.print("Enter Department: ");
        String dept = input.nextLine().trim();

        // Instantiate concrete subclass according to user selection
        if (typeChoice == 1) {
            System.out.print("Enter Monthly Base Salary: ");
            double base = input.nextDouble();
            System.out.print("Enter Monthly Allowance/Bonus: ");
            double bonus = input.nextDouble();
            input.nextLine();
            return new SalariedFullTime(code, name, dept, base, bonus);
        } else if (typeChoice == 2) {
            System.out.print("Enter Hours Worked in Month: ");
            int hours = input.nextInt();
            System.out.print("Enter Hourly Rate: ");
            double hourlyRate = input.nextDouble();
            input.nextLine();
            return new HourlyPartTime(code, name, dept, hours, hourlyRate);
        } else {
            System.out.print("Enter Total Contract Fee: ");
            double fee = input.nextDouble();
            System.out.print("Enter Contract Duration (in months): ");
            int months = input.nextInt();
            input.nextLine();
            return new ProjectContractor(code, name, dept, fee, months);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<StaffMember> roster = new ArrayList<>();

        System.out.println("=== Corporate Payroll Management (Abstraction & Polymorphism) ===");
        System.out.print("How many employees do you want to register? ");
        int totalCount = scanner.nextInt();
        scanner.nextLine();

        // Collect all staff entries into a polymorphic list
        for (int idx = 1; idx <= totalCount; idx++) {
            roster.add(captureStaffRecord(scanner, idx));
        }

        double combinedPayroll = 0.0;
        System.out.println("\n=========== MONTHLY PAYROLL SUMMARY ===========");

        // Iterate polymorphically to print each slip and accumulate total outlay
        for (StaffMember member : roster) {
            member.printPayrollSlip();
            combinedPayroll += member.computeMonthlyPayout();
        }

        System.out.println("===============================================");
        System.out.printf("Total Organization Monthly Payroll: INR %.2f%n", combinedPayroll);
        scanner.close();
    }
}
