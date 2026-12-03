/*
 * Program     : Prime Number
 * Description : Problem 4 - GCR Control Flow Level 2
 *               Write a Program to check if the given number is a prime number or not
 *               Hint =>
 *               A number that can be divided exactly only by itself and 1 are Prime Numbers,
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines PrimeNumber class logic and operations
class PrimeNumber {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = scanner.nextInt();
        boolean isPrime = true;
        // Validate condition and branch execution accordingly
        if (number <= 1) {
            isPrime = false;
        } else {
            // Iterate through elements to execute core computation
            for (int i = 2; i < number; i++) {
                // Validate condition and branch execution accordingly
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        // Validate condition and branch execution accordingly
        if (isPrime) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is not a Prime Number.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
