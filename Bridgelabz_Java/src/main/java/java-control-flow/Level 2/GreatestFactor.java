/*
 * Program     : Greatest Factor
 * Description : Problem 9 - GCR Control Flow Level 2
 *               Create a program to print the greatest factor of a number beside itself using a loop.
 *               Hint =>
 *               Get an integer input and assign it to the number variable. As well as define a greatestFactor variable and assign it to 1
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines GreatestFactor class logic and operations
class GreatestFactor {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = scanner.nextInt();
        int greatestFactor = 1;
        // Iterate through elements to execute core computation
        for (int i = number - 1; i >= 1; i--) {
            // Validate condition and branch execution accordingly
            if (number % i == 0) {
                greatestFactor = i;
                break;
            }
        }
        System.out.println("The greatest factor of " + number
                + " beside itself is " + greatestFactor);
        // Release input/resource stream
        scanner.close();
    }
}
