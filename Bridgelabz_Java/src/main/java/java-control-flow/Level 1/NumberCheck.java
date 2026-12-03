/*
 * Program     : Number Check
 * Description : Problem 6 - GCR Control Flow Level 1
 *               Write a program to check whether a number is positive, negative, or zero.
 *               Hint =>
 *               Get integer input from the user and store it in the number variable.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines NumberCheck class logic and operations
public class NumberCheck {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number > 0) {
            System.out.println("The number " + number + " is positive.");
        } else if (number < 0) {
            System.out.println("The number " + number + " is negative.");
        } else {
            System.out.println("The number " + number + " is zero.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
