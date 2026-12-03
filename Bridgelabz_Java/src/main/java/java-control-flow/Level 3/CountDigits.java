/*
 * Program     : Count Digits
 * Description : Problem 2 - GCR Control Flow Level 3
 *               Create a program to count the number of digits in an integer.
 *               Hint =>
 *               Get an integer input for the number variable.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines CountDigits class logic and operations
class CountDigits {
    // Entry point of the program
    public static void main(String args[]) {

        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer:");
        int number = scanner.nextInt();
        int count = 0;
        // Validate condition and branch execution accordingly
        if (number == 0) {
            count = 1;
        } else {
            // Repeat processing while the loop condition holds true
            while (number != 0) {
                number = number / 10;
                count++;
            }
        }
        System.out.println("Number of digits: " + count);
        // Release input/resource stream
        scanner.close();
    }
}
