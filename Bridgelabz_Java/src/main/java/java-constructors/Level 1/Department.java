/*
 * Program     : Department Management using Default and Parameterized Constructors
 * Description : Represents an organizational Department entity storing department ID,
 *               name, and office location, illustrating constructor overloading via both
 *               default and parameterized constructors with Scanner input.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */

import java.util.Scanner;

public class Department {
    private String departmentId;
    private String departmentName;
    private String officeLocation;

    // Default constructor assigning baseline organizational defaults
    public Department() {
        this.departmentId = "DEPT-000";
        this.departmentName = "General Administration";
        this.officeLocation = "Headquarters - Floor 1";
    }

    // Parameterized constructor assigning user-provided department attributes
    public Department(String departmentId, String departmentName, String officeLocation) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.officeLocation = officeLocation;
    }

    // Prints neatly formatted department directory entry
    public void displayDepartmentDetails(String heading) {
        System.out.println("\n========= " + heading + " =========");
        System.out.println("Department ID   : " + departmentId);
        System.out.println("Department Name : " + departmentName);
        System.out.println("Office Location : " + officeLocation);
        System.out.println("==========================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create and display a default Department instance
        Department defaultDept = new Department();
        defaultDept.displayDepartmentDetails("DEFAULT DEPARTMENT");

        System.out.println("\n=== Create Custom Department Record ===");
        // Capture department information from user
        System.out.print("Enter Department ID (e.g., DEPT-104): ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Department Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Office Location (e.g., Bengaluru Wing B): ");
        String location = scanner.nextLine().trim();

        // Create and display parameterized Department instance
        Department customDept = new Department(id, name, location);
        customDept.displayDepartmentDetails("CUSTOM DEPARTMENT");

        scanner.close();
    }
}
