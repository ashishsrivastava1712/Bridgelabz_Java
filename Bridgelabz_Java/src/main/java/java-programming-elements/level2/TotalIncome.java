/*
 * Program     : Total Income
 * Description : Implements Total Income as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines TotalIncome class logic and operations
class TotalIncome {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = scanner.nextDouble();
        double totalIncome = salary + bonus;
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR " + totalIncome);
        // Release input/resource stream
        scanner.close();
    }
}
