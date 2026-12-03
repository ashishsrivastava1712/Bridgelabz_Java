/*
 * Program     : Sum Of Natural Numbers For Loop
 * Description : Problem 13 - GCR Control Flow Level 1
 *               Rewrite the program number 12 with the for loop instead of a while loop to find the sum of n Natural Numbers.
 *               Hint =>
 *               Take the user input number and check whether it's a Natural number
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines NaturalNumberSumFor class logic and operations
class NaturalNumberSumFor {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number > 0) {
            int formulaSum = number * (number + 1) / 2;
            int sum = 0;
            // Iterate through elements to execute core computation
            for (int counter = 1; counter <= number; counter++) {
                sum = sum + counter;
            }
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + sum);
            // Validate condition and branch execution accordingly
            if (formulaSum == sum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        // Release input/resource stream
        scanner.close();
    }
}
