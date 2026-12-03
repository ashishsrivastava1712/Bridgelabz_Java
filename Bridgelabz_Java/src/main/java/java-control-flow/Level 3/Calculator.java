/*
 * Program     : Calculator
 * Description : Problem 6 - GCR Control Flow Level 3
 *               Write a program to create a calculator using switch...case.
 *               Hint =>
 *               Create two double variables named first and second and a String variable named op.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines Calculator class logic and operations
class Calculator {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number:");
        double first = scanner.nextDouble();
        System.out.print("Enter second number:");
        double second = scanner.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        String op = scanner.next();
        // Select execution path based on matching case
        switch (op) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;
            case "-":
                System.out.println("Result: " + (first - second));
                break;
            case "*":
                System.out.println("Result: " + (first * second));
                break;
            case "/":
                // Validate condition and branch execution accordingly
                if (second != 0) {
                    System.out.println("Result: " + (first / second));
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;
            default:
                System.out.println("Invalid Operator.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
