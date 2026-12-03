/*
 * Program     : Fizz Buzz
 * Description : Problem 5 - GCR Control Flow Level 2
 *               Write a program FizzBuzz, take a number as user input, and if it is a positive integer loop from 0 to the number and print the number, but for multiples of 3 print "Fizz" instead of the number, for multiples of 5 print "Buzz", and for multiples of both print "FizzBuzz".
 *               Hint =>
 *               Write the program and use for loop
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines FizzBuzz class logic and operations
class FizzBuzz {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number > 0) {
            // Iterate through elements to execute core computation
            for (int i = 0; i <= number; i++) {
                // Validate condition and branch execution accordingly
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");
                }
                else if (i % 3 == 0) {
                    System.out.println("Fizz");
                }
                else if (i % 5 == 0) {
                    System.out.println("Buzz");
                }
                else {
                    System.out.println(i);
                }
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
