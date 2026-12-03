/*
 * Program     : Count Down For
 * Description : Problem 9 - GCR Control Flow Level 1
 *               Write a program to count down the number from the user input value to 1 using a for loop for a rocket launch
 *               Hint =>
 *               Create a variable counter to take user inputted value for the countdown.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines CountDownFor class logic and operations
class CountDownFor {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter countdown number:");
        int counter = scanner.nextInt();
        // Iterate through elements to execute core computation
        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }
        // Release input/resource stream
        scanner.close();
    }
}
