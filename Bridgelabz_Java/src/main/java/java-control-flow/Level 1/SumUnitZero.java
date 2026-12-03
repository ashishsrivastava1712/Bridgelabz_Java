/*
 * Program     : Sum Unit Zero
 * Description : Problem 10 - GCR Control Flow Level 1
 *               Write a program to find the sum of numbers until the user enters 0
 *               Hint =>
 *               Create a variable total of type double initialize to 0.0. Also, create a variable to store the double value the user enters
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines SumUntilZero class logic and operations
class SumUntilZero {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        double total = 0.0;
        System.out.print("Enter a number: ");
        double number = scanner.nextDouble();
        // Repeat processing while the loop condition holds true
        while (number != 0) {
            total = total + number;
            System.out.print("Enter another number: ");
            number = scanner.nextDouble();
        }
        System.out.println("The total sum is " + total);
        // Release input/resource stream
        scanner.close();
    }
}
