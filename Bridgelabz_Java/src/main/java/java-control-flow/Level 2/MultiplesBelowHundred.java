/*
 * Program     : Multiples Below Hundred
 * Description : Problem 12 - GCR Control Flow Level 2
 *               Create a program to find all the multiple of a number taken as user input below 100.
 *               Hint =>
 *               Get input value for a variable named number.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines MultiplesBelowHundred class logic and operations
class MultiplesBelowHundred {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = scanner.nextInt();
        // Iterate through elements to execute core computation
        for (int i = 100; i >= 1; i--) {
            // Validate condition and branch execution accordingly
            if (i % number == 0) {
                System.out.println(i);
            }
        }
        // Release input/resource stream
        scanner.close();
    }
}
