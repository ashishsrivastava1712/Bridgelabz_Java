/*
 * Program     : Fibonacci Series Generator
 * Description : Prompts the user for the number of terms and prints the Fibonacci
 *               sequence starting from 0 and 1 using an iterative approach.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */

import java.util.Scanner;

public class FibonacciSeries {

    // Prints the first termCount numbers in the Fibonacci sequence
    private static void printFibonacci(int termCount) {
        long prev = 0L;
        long curr = 1L;

        System.out.print("Fibonacci sequence (" + termCount + " terms): ");

        // Iterate for each term and advance the pair of consecutive values
        for (int index = 1; index <= termCount; index++) {
            System.out.print(prev);

            // Add a comma separator between consecutive terms
            if (index < termCount) {
                System.out.print(", ");
            }

            // Compute next term by summing the previous two terms
            long nextVal = prev + curr;
            prev = curr;
            curr = nextVal;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create Scanner to capture how many terms the user wants
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of Fibonacci terms to display: ");
        int totalTerms = input.nextInt();

        // Check that at least one term is requested
        if (totalTerms <= 0) {
            System.out.println("Please enter a positive integer greater than zero.");
        } else {
            // Generate and print the requested Fibonacci series
            printFibonacci(totalTerms);
        }

        // Close the Scanner cleanly
        input.close();
    }
}
