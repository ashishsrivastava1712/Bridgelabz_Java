/*
 * Program     : Factors Of Number
 * Description : Problem 11 - GCR Co ntrol Flow Level 2
 *               Create a program to find the factors of a number taken as user input.
 *               Hint =>
 *               Get the input value for a variable named number.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines FactorsOfNumber class logic and operations
class FactorsOfNumber {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = scanner.nextInt();
        // Iterate through elements to execute core computation
        for (int i = 1; i < number; i++) {
            // Validate condition and branch execution accordingly
            if (number % i == 0) {
                System.out.println(i);
            }
        }
        // Release input/resource stream
        scanner.close();
    }
}
