/*
 * Program     : Power Of Number
 * Description : Problem 10 - GCR Control Flow Level 2
 *               Create a program to find the power of a number.
 *               Hint =>
 *               Get integer input for two variables named number and power.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines PowerOfNumber class logic and operations
class PowerOfNumber {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = scanner.nextInt();
        System.out.print("Enter power: ");
        int power = scanner.nextInt();
        long result = 1;
        // Iterate through elements to execute core computation
        for (int i = 1; i <= power; i++) {
            result = result * number;
        }
        System.out.println(number + " raised to the power " + power + " is " + result);
        // Release input/resource stream
        scanner.close();
    }
}
