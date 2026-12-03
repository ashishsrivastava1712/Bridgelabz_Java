/*
 * Program     : Abundant Number
 * Description : Problem 4 - GCR Control Flow Level 3
 *               Create a program to check if a number is an Abundant Number.
 *               Hint =>
 *               An abundant number is an integer in which the sum of all the divisors of the number is greater than the number itself. For example,
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines AbundantNumber class logic and operations
class AbundantNumber {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = scanner.nextInt();
        int sum = 0;
        // Iterate through elements to execute core computation
        for (int i = 1; i < number; i++) {
            // Validate condition and branch execution accordingly
            if (number % i == 0) {
                sum = sum + i;
            }
        }
        // Validate condition and branch execution accordingly
        if (sum > number) {
            System.out.println(number + " is an Abundant Number.");
        } else {
            System.out.println(number + " is not an Abundant Number.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
