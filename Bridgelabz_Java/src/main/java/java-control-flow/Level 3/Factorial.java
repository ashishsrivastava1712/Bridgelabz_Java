/*
 * Program     : Factorial Calculator
 * Description : Reads a non-negative integer from the user and calculates its
 *               factorial iteratively using a loop with input validation.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */

import java.util.Scanner;

public class Factorial {

    // Computes the factorial of a non-negative integer iteratively
    private static long computeFactorial(int limit) {
        long product = 1L;

        // Multiply successive integers from 2 up to limit
        for (int step = 2; step <= limit; step++) {
            product *= step;
        }
        return product;
    }

    public static void main(String[] args) {
        // Initialize scanner to read user input from standard input
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative integer (0 to 20): ");
        int inputNumber = scanner.nextInt();

        // Validate that the entered value is non-negative before computing
        if (inputNumber < 0) {
            System.out.println("Factorial is undefined for negative integers.");
        } else {
            // Calculate and print the resulting factorial value
            long result = computeFactorial(inputNumber);
            System.out.println("Factorial of " + inputNumber + " is: " + result);
        }

        // Release scanner resources
        scanner.close();
    }
}
