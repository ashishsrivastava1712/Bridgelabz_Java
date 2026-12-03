/*
 * Program     : Employee Record Management System
 * Description : Implements an encapsulated EmployeeProfile class holding employee ID, name,
 *               department, and monthly salary, along with methods to compute annual
 *               compensation and display formatted staff records.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class EmployeeRecordManagement {

    // Encapsulated model class representing an individual employee record
    static class EmployeeProfile {
        private String empId;
        private String fullName;
        private String department;
        private double monthlySalary;

        // Parameterized constructor to initialize all employee attributes
        public EmployeeProfile(String empId, String fullName, String department, double monthlySalary) {
            this.empId = empId;
            this.fullName = fullName;
            this.department = department;
            setMonthlySalary(monthlySalary);
        }

        public String getEmpId() {
            return empId;
        }

        public String getFullName() {
            return fullName;
        }

        public String getDepartment() {
            return department;
        }

        public double getMonthlySalary() {
            return monthlySalary;
        }

        // Guarded setter ensuring monthly salary cannot be stored as a negative value
        public void setMonthlySalary(double monthlySalary) {
            if (monthlySalary >= 0) {
                this.monthlySalary = monthlySalary;
            } else {
                System.out.println("Warning: Negative salary ignored; defaulting to 0.0");
                this.monthlySalary = 0.0;
            }
        }

        // Calculates gross yearly salary across twelve calendar months
        public double computeAnnualCompensation() {
            return monthlySalary * 12.0;
        }

        // Prints a neatly aligned summary of the employee record
        public void displayRecord() {
            System.out.println("\n========= EMPLOYEE RECORD =========");
            System.out.println("Employee ID    : " + empId);
            System.out.println("Full Name      : " + fullName);
            System.out.println("Department     : " + department);
            System.out.printf("Monthly Salary : INR %.2f%n", monthlySalary);
            System.out.printf("Annual Salary  : INR %.2f%n", computeAnnualCompensation());
            System.out.println("===================================");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Employee Record Entry ===");
        // Read staff fields interactively from console
        System.out.print("Enter Employee ID (e.g., EMP-104): ");
        String id = input.nextLine().trim();

        System.out.print("Enter Employee Name: ");
        String name = input.nextLine().trim();

        System.out.print("Enter Department: ");
        String dept = input.nextLine().trim();

        System.out.print("Enter Monthly Salary (INR): ");
        double salary = input.nextDouble();

        // Create EmployeeProfile instance and show complete summary
        EmployeeProfile staff = new EmployeeProfile(id, name, dept, salary);
        staff.displayRecord();

        // Optional salary revision workflow
        System.out.print("\nApply a monthly salary hike percentage? (Enter 0 for none): ");
        double hikePercent = input.nextDouble();
        if (hikePercent > 0) {
            double revisedSalary = staff.getMonthlySalary() * (1.0 + hikePercent / 100.0);
            staff.setMonthlySalary(revisedSalary);
            System.out.println("\nUpdated record after " + hikePercent + "% revision:");
            staff.displayRecord();
        }

        input.close();
    }
}
