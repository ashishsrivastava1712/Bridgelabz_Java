/*
 * Program     : Employee Record Management
 * Description : Stores corporate employee details using constructors and
 *               instance variables, with instance methods to calculate annual
 *               performance bonuses and total compensation packages.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.variablesandmethods;

import java.util.Scanner;

public class EmployeeRecord {

    // Instance variables holding employee profile and compensation data
    private String empCode;
    private String fullName;
    private String department;
    private double annualSalary;
    private int serviceYears;

    // Parameterized constructor to populate employee details
    public EmployeeRecord(String empCode, String fullName, String department,
                          double annualSalary, int serviceYears) {
        this.empCode = empCode;
        this.fullName = fullName;
        this.department = department;
        this.annualSalary = Math.max(0.0, annualSalary);
        this.serviceYears = Math.max(0, serviceYears);
    }

    // Determines bonus percentage based on tenure in the company
    public double calculateBonus() {
        double bonusRate;
        if (serviceYears >= 10) {
            bonusRate = 0.20;
        } else if (serviceYears >= 5) {
            bonusRate = 0.12;
        } else if (serviceYears >= 2) {
            bonusRate = 0.08;
        } else {
            bonusRate = 0.05;
        }
        return annualSalary * bonusRate;
    }

    // Computes total annual payout combining base salary and bonus
    public double calculateTotalCompensation() {
        return annualSalary + calculateBonus();
    }

    // Displays formatted employee record and compensation breakdown
    public void printEmployeeProfile() {
        double bonus = calculateBonus();
        System.out.println("\n===== Employee Compensation Record =====");
        System.out.println("Employee ID    : " + empCode);
        System.out.println("Name           : " + fullName);
        System.out.println("Department     : " + department);
        System.out.println("Experience     : " + serviceYears + " year(s)");
        System.out.printf("Base Salary    : Rs. %.2f%n", annualSalary);
        System.out.printf("Annual Bonus   : Rs. %.2f%n", bonus);
        System.out.printf("Total Package  : Rs. %.2f%n", calculateTotalCompensation());
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read employee details via Scanner
        System.out.print("Enter Employee Code: ");
        String code = scanner.nextLine().trim();

        System.out.print("Enter Employee Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Department: ");
        String dept = scanner.nextLine().trim();

        System.out.print("Enter Annual Base Salary (Rs.): ");
        double salary = scanner.nextDouble();

        System.out.print("Enter Years of Service: ");
        int years = scanner.nextInt();

        // Instantiate record and display computed compensation
        EmployeeRecord record = new EmployeeRecord(code, name, dept, salary, years);
        record.printEmployeeProfile();

        scanner.close();
    }
}
