/*
 * Program     : Armstrong Number
 * Description : Create a program to check if a number is Armstrong or not. Use the hints to show the steps clearly in the code
 *               Hint =>
 *               Armstrong Number is a number whose Sum of cubes of each digit results in the original number e.g. 153 = 1^3 + 5^3 + 3^3
 *               Get an integer input and store it in the number variable define sum variable, initialize it to zero and originalNumber variable, and assign it to the input number variable
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines ArmstrongNumber class logic and operations
class ArmstrongNumber {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = scanner.nextInt();
        int originalNumber = number;
        int sum = 0;
        // Repeat processing while the loop condition holds true
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum = sum + (digit * digit * digit);
            originalNumber = originalNumber / 10;
        }
        // Validate condition and branch execution accordingly
        if (sum == number) {
            System.out.println(number + " is an Armstrong Number.");
        } else {
            System.out.println(number + " is not an Armstrong Number.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
