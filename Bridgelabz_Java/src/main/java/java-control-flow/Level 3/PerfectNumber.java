/*
 * Program     : Perfect Number Checker
 * Description : Checks whether a given positive integer is a perfect number by
 *               summing all of its proper positive divisors and comparing with itself.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */

import java.util.Scanner;

public class PerfectNumber {

    // Returns true if candidate equals the sum of its proper positive divisors
    private static boolean checkPerfect(int candidate) {
        // Perfect numbers must be greater than 1
        if (candidate <= 1) {
            return false;
        }

        int divisorSum = 1;

        // Check pairs of factors up to the square root of candidate
        for (int factor = 2; factor * factor <= candidate; factor++) {
            if (candidate % factor == 0) {
                divisorSum += factor;

                // Add the complementary divisor if it differs from factor
                int pairedFactor = candidate / factor;
                if (pairedFactor != factor) {
                    divisorSum += pairedFactor;
                }
            }
        }

        // A number is perfect when its proper divisors sum back to itself
        return divisorSum == candidate;
    }

    public static void main(String[] args) {
        // Read an integer from standard input
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer to test: ");
        int value = scanner.nextInt();

        // Display whether the input satisfies the perfect number condition
        if (checkPerfect(value)) {
            System.out.println(value + " is a Perfect Number.");
        } else {
            System.out.println(value + " is NOT a Perfect Number.");
        }

        // Close scanner after reading input
        scanner.close();
    }
}
