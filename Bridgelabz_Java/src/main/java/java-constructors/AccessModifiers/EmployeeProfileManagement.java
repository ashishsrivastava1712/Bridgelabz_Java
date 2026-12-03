/*
 * Program     : Employee Profile Management with Access Modifiers
 * Description : Illustrates Java access modifiers (public, protected, private) and
 *               constructors through an EmployeeAccount base class and ManagerProfile
 *               subclass, enforcing controlled salary access and role promotion updates.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.accessmodifiers;

import java.util.Scanner;

public class EmployeeProfileManagement {

    // Base class demonstrating public, protected, and private member encapsulation
    static class EmployeeAccount {
        public final String employeeCode;   // Public ID safe to display externally
        protected String departmentName;    // Protected department modifiable by subclasses
        protected String fullName;
        private double salary;              // Private compensation protected by validation

        // Parameterized constructor initializing employee account attributes
        public EmployeeAccount(String employeeCode, String fullName,
                               String departmentName, double salary) {
            this.employeeCode = employeeCode;
            this.fullName = fullName;
            this.departmentName = departmentName;
            updateSalary(salary);
        }

        // Public getter providing read-only access to private salary
        public double getSalary() {
            return salary;
        }

        // Public validated mutator enforcing non-negative salary policy
        public void updateSalary(double newSalary) {
            if (newSalary < 0.0) {
                System.out.println("Salary update rejected: amount cannot be negative.");
                return;
            }
            this.salary = newSalary;
        }

        // Protected helper allowing subclasses to transfer department cleanly
        protected void reassignDepartment(String newDepartment) {
            if (newDepartment != null && !newDepartment.isEmpty()) {
                this.departmentName = newDepartment;
            }
        }

        // Displays formatted employee profile summary
        public void printProfile() {
            System.out.println("\n========= EMPLOYEE PROFILE =========");
            System.out.println("Employee ID : " + employeeCode);
            System.out.println("Full Name   : " + fullName);
            System.out.println("Department  : " + departmentName);
            System.out.printf("Salary      : INR %.2f%n", salary);
            System.out.println("====================================");
        }
    }

    // Subclass demonstrating direct access to protected fields inherited from EmployeeAccount
    static class TeamLeadProfile extends EmployeeAccount {
        private final int teamSize;

        public TeamLeadProfile(String employeeCode, String fullName,
                               String departmentName, double salary, int teamSize) {
            super(employeeCode, fullName, departmentName, salary);
            this.teamSize = Math.max(teamSize, 0);
        }

        // Displays extended profile reading protected fields and private salary via getter
        @Override
        public void printProfile() {
            System.out.println("\n========= TEAM LEAD PROFILE =========");
            System.out.println("Employee ID : " + employeeCode);
            System.out.println("Full Name   : " + fullName);
            System.out.println("Department  : " + departmentName);
            System.out.println("Team Size   : " + teamSize);
            System.out.printf("Salary      : INR %.2f%n", getSalary());
            System.out.println("=====================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Employee Profile Setup (Access Modifiers) ===");
        // Collect employee profile details interactively
        System.out.print("Enter Employee ID (e.g., EMP-702): ");
        String empId = scanner.nextLine().trim();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Department: ");
        String dept = scanner.nextLine().trim();

        System.out.print("Enter Monthly Salary (INR): ");
        double salary = scanner.nextDouble();

        System.out.print("Enter Team Size Managed (0 if individual contributor): ");
        int teamSize = scanner.nextInt();
        scanner.nextLine();

        // Instantiate subclass or base class depending on whether employee manages a team
        EmployeeAccount profile = (teamSize > 0)
                ? new TeamLeadProfile(empId, name, dept, salary, teamSize)
                : new EmployeeAccount(empId, name, dept, salary);

        profile.printProfile();

        // Allow user to test validated salary update through public setter
        System.out.print("\nEnter revised salary to update (or -1 to keep current): ");
        double revised = scanner.nextDouble();
        if (revised != -1) {
            profile.updateSalary(revised);
            profile.printProfile();
        }

        scanner.close();
    }
}
