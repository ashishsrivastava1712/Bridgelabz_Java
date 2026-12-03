/*
 * Program     : Multiplication Table
 * Description : Problem 18 - GCR Control Flow Level 1
 *               Create a program to find the multiplication table of a number entered by the user from 6 to 9.
 *               Hint =>
 *               Take integer input and store it in the variable number
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines MultiplicationTable class logic and operations
class MultiplicationTable {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        // Iterate through elements to execute core computation
        for (int i = 6; i <= 9; i++) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }
        // Release input/resource stream
        scanner.close();
    }
}
