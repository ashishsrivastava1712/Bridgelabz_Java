/*
 * Program     : Harshad Number
 * Description : Problem 3 - GCR Control Flow Level 3
 *               Create a program to check if a number taken from the user is a Harshad Number.
 *               Hint =>
 *               A Harshad number is an integer which is divisible by the sum of its digits.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines HarshadNumber class logic and operations
class HarshadNumber {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int originalNumber = number;
        int sum = 0;
        // Repeat processing while the loop condition holds true
        while (number != 0) {
            int digit = number % 10;
            sum = sum + digit;
            number = number / 10;
        }
        // Validate condition and branch execution accordingly
        if (sum != 0 && originalNumber % sum == 0) {
            System.out.println(originalNumber + " is a Harshad Number.");
        } else {
            System.out.println(originalNumber + " is not a Harshad Number.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
