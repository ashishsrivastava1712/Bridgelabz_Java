/*
 * Program     : Factorial
 * Description : Factorial Using Recursion:
 *               ○ Write a program that calculates the factorial of a number using a recursive function.
 *               ○ Include modular code to separate input, calculation, and output processes
 * Author      : Ashish Srivastava
 * Date        : 02/10/2026
 */
import java.util.Scanner;

// Defines Factorial class logic and operations
public class Factorial {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        Factorial obj = new Factorial();
        int factorial = obj.calculateFactorial(num);
        System.out.println("Factorial of " + num + " is: " + factorial);
        // Release input/resource stream
        scanner.close();
    }
    // Performs calculate factorial logic
    public int calculateFactorial(int num) {
        if (num == 1) { //Base case
            return 1;
        } else { //Recursive step
            return num * calculateFactorial(num - 1);
        }
    }
}
