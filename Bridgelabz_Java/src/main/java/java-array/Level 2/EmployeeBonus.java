/*
 * Program     : Employee Bonus
 * Description : Problem 1 - GCR Java Arrays Level 2
 *               Create a program to find the bonus of 10 employees based on their years of service and the total bonus amount the company Zara has to pay, along with the old and new salary.
 *               Hint =>
 *               Zara decides to give a bonus of 5% to employees whose year of service is more than 5 years or 2% if less than 5 years
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

// Defines EmployeeBonus class logic and operations
public class EmployeeBonus {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        double salary[] = new double[10];
        double yearsOfService[] = new double[10];
        double bonus[] = new double[10];
        double newSalary[] = new double[10];
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;
        // Take input for 10 employees
        for (int i = 0; i < salary.length; i++) {
            System.out.println("Employee " + (i + 1));
            System.out.print("Enter salary: ");
            salary[i] = scanner.nextDouble();
            System.out.print("Enter years of service: ");
            yearsOfService[i] = scanner.nextDouble();
            // Validate condition and branch execution accordingly
            if (salary[i] <= 0 || yearsOfService[i] < 0) {
                System.out.println("Invalid input. Please enter again.");
                i--;
            }
        }
        // Calculate bonus and new salary
        for (int i = 0; i < salary.length; i++) {
            // Validate condition and branch execution accordingly
            if (yearsOfService[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }

            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }
        System.out.println("\nTotal Bonus = " + totalBonus);
        System.out.println("Total Old Salary = " + totalOldSalary);
        System.out.println("Total New Salary = " + totalNewSalary);
        // Release input/resource stream
        scanner.close();
    }
}
