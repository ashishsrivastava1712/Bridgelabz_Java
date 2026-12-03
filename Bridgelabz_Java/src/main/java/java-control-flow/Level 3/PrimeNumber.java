/*
 * Program     : Prime Number Checker
 * Description : Determines whether a user-supplied integer is prime by testing
 *               divisibility only up to its square root for efficiency.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */

import java.util.Scanner;

public class PrimeNumber {

    // Evaluates whether target is a prime number
    private static boolean evaluatePrime(int target) {
        // Integers less than 2 are not prime
        if (target <= 1) {
            return false;
        }

        // Handle 2 directly as the only even prime number
        if (target == 2) {
            return true;
        }

        // Eliminate all other even numbers immediately
        if (target % 2 == 0) {
            return false;
        }

        // Test odd divisors starting from 3 up to sqrt(target)
        for (int divisor = 3; divisor * divisor <= target; divisor += 2) {
            if (target % divisor == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Set up Scanner to read the number from the console
        Scanner reader = new Scanner(System.in);

        System.out.print("Enter an integer to check for primality: ");
        int number = reader.nextInt();

        // Report the primality check outcome to the user
        if (evaluatePrime(number)) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is NOT a Prime Number.");
        }

        // Close input stream
        reader.close();
    }
}
