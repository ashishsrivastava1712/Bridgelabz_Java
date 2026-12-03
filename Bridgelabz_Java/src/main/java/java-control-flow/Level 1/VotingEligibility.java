/*
 * Program     : Voting Eligibility
 * Description : Problem 5 - GCR Control Flow Level 1
 *               Write a program to check whether a person can vote, depending on whether his/her age is greater than or equal to 18.
 *               Hint =>
 *               Get integer input from the user and store it in the age variable.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines VotingEligibility class logic and operations
class VotingEligibility {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter age:");
        int age = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
