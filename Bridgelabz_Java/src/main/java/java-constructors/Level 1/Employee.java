/*
 * Program     : Employee Management using Default and Parameterized Constructors
 * Description : Models a corporate Employee with employee ID, full name, designation, and
 *               salary, demonstrating both default constructor and parameterized
 *               constructor creation driven by interactive user input.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */

import java.util.Scanner;

public class Employee {
    private String empCode;
    private String fullName;
    private String designation;
    private double monthlySalary;

    // Default constructor setting baseline onboarding values
    public Employee() {
        this.empCode = "EMP-000";
        this.fullName = "New Hire";
        this.designation = "Associate Trainee";
        this.monthlySalary = 25000.0;
    }

    // Parameterized constructor initializing an employee with validated salary
    public Employee(String empCode, String fullName, String designation, double monthlySalary) {
        this.empCode = empCode;
        this.fullName = fullName;
        this.designation = designation;
        this.monthlySalary = Math.max(monthlySalary, 0.0);
    }

    // Displays formatted employee onboarding card
    public void printEmployeeCard(String banner) {
        System.out.println("\n========= " + banner + " =========");
        System.out.println("Employee ID    : " + empCode);
        System.out.println("Full Name      : " + fullName);
        System.out.println("Designation    : " + designation);
        System.out.printf("Monthly Salary : INR %.2f%n", monthlySalary);
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Instantiate using default constructor to inspect fallback values
        Employee defaultHire = new Employee();
        defaultHire.printEmployeeCard("DEFAULT EMPLOYEE PROFILE");

        System.out.println("\n=== Onboard New Employee ===");
        // Collect employee details interactively from console
        System.out.print("Enter Employee ID (e.g., EMP-309): ");
        String code = scanner.nextLine().trim();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Designation: ");
        String role = scanner.nextLine().trim();

        System.out.print("Enter Monthly Salary (INR): ");
        double salary = scanner.nextDouble();

        // Instantiate using parameterized constructor with entered data
        Employee onboardedStaff = new Employee(code, name, role, salary);
        onboardedStaff.printEmployeeCard("ONBOARDED EMPLOYEE PROFILE");

        scanner.close();
    }
}
