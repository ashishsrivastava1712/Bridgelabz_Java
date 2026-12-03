/*
 * Program     : Sum Of Natural Numbers
 * Description : Problem 12 - GCR Control Flow Level 1
 *               Write a program to find the sum of n natural numbers using while loop compare the result with the formulae n*(n+1)/2 and show the result from both computations was correct.
 *               Hint =>
 *               Take the user input number and check whether it's a Natural number
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines SumOfNaturalNumbers class logic and operations
class SumOfNaturalNumbers{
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
            int counter = 1;
            // Repeat processing while the loop condition holds true
            while (counter <= number) {
                sum = sum + counter;
                counter++;
            }
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + sum);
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
