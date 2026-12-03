/*
 * Program     : Factorial Using While
 * Description : Problem 14 - GCR Control Flow Level 1
 *               Write a Program to find the factorial of an integer entered by the user.
 *               Hint =>
 *               For example, the factorial of 4 is 1 * 2 * 3 * 4 which is 24.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines FactorialUsingWhile class logic and operations
class FactorialUsingWhile {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number > 0) {
            long factorial = 1;
            int counter = 1;
            // Repeat processing while the loop condition holds true
            while (counter <= number) {
                factorial = factorial * counter;
                counter++;
            }
            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
        // Release input/resource stream
        scanner.close();
    }
}
