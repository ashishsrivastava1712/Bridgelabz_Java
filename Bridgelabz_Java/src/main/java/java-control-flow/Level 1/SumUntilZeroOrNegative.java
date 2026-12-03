/*
 * Program     : Sum Until Zero Or Negative
 * Description : Problem 11 - GCR Control Flow Level 1
 *               Rewrite the program 10 to find the sum until the user enters 0 or a negative number using while loop and break statement
 *               Hint =>
 *               Use infinite while loop as in while (true)
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines SumUntilZeroOrNegative class logic and operations
public class SumUntilZeroOrNegative {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        double total = 0.0;
        // Repeat processing while the loop condition holds true
        while (true) {
            double number = scanner.nextDouble();
            // Validate condition and branch execution accordingly
            if (number <= 0) {
                break;
            }
            total += number;
        }
        System.out.println("Total: " + total);
        // Release input/resource stream
        scanner.close();
    }
}
