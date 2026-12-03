/*
 * Program     : Count Down While
 * Description : Problem 8 - GCR Control Flow Level 1
 *               Write a program to count down the number from the user input value to 1 using a while loop for a rocket launch
 *               Hint =>
 *               Create a variable counter to take user inputted value for the countdown.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines CountDownWhile class logic and operations
class CountDownWhile {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter countdown number: ");
        int counter = scanner.nextInt();
        // Repeat processing while the loop condition holds true
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }
        // Release input/resource stream
        scanner.close();
    }
}
