/*
 * Program     : Odd Even
 * Description : Problem 16 - GCR Control Flow Level 1
 *               Create a program to print odd and even numbers between 1 to the number entered by the user.
 *               Hint =>
 *               Get an integer input from the user, assign to a variable number and check for Natural Number
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines OddEven class logic and operations
class OddEven {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number > 0) {
            // Iterate through elements to execute core computation
            for (int counter = 1; counter <= number; counter++) {
                // Validate condition and branch execution accordingly
                if (counter % 2 == 0) {
                    System.out.println(counter + " is an even number");
                } else {
                    System.out.println(counter + " is an odd number");
                }
            }
        } else {
            System.out.println("The number " + number
                    + " is not a natural number");
        }
        // Release input/resource stream
        scanner.close();
    }
}
