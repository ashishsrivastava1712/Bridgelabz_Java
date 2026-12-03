/*
 * Program     : Reverse Number
 * Description : Problem 5 - GCR Java Arrays Level 2
 *               Create a program to take a number as input and reverse the number. To do this, store the digits of the number in an array and display the array in reverse order
 *               Hint =>
 *               Take user input for a number.
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

// Defines ReverseNumber class logic and operations
public class ReverseNumber {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number < 0) {
            System.out.println("Invalid number.");
            return;
        }
        // Find count of digits
        int count = 0;
        int temp = number;
        // Validate condition and branch execution accordingly
        if (number == 0) {
            count = 1;
        } else {
            // Repeat processing while the loop condition holds true
            while (temp > 0) {
                count++;
                temp /= 10;
            }
        }
        int digits[] = new int[count];
        // Store digits
        temp = number;
        // Iterate through elements to execute core computation
        for (int i = 0; i < digits.length; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        int reverse[] = new int[count];
        // Store digits in reverse order
        for (int i = 0; i < digits.length; i++) {
            reverse[i] = digits[digits.length - 1 - i];
        }
        System.out.print("Reversed number = ");
        // Iterate through elements to execute core computation
        for (int i = reverse.length - 1; i >= 0; i--) {
            System.out.print(reverse[i]);
        }
        // Release input/resource stream
        scanner.close();
    }
}
