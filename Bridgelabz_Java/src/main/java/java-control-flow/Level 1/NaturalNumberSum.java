/*
 * Program     : Natural Number Sum
 * Description : Problem 4- GCR Control Flow Level 1
 *               Write a program to check for the natural number and write the sum of n natural numbers
 *               Hint =>
 *               A Natural Number is a positive integer (1,2,3, etc) sometimes with the inclusion of 0
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines NaturalNumberSum class logic and operations
class NaturalNumberSum {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number > 0) {
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        // Release input/resource stream
        scanner.close();
    }
}
