/*
 * Program     : Finally
 * Description : finally Block Execution
 *               Problem Statement:
 *               Write a program that performs integer division and demonstrates the finally block execution.
 *               The program should:
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */
package main.java.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Finally {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter numerator: ");
            int num = scanner.nextInt(); //takes the numerator

            System.out.print("Enter denominator: ");
            int den = scanner.nextInt(); //takes the denominator

            int result = num / den; //performing the division
            System.out.println("Result: " + result); //printing the result

        } catch (InputMismatchException e) {
            System.out.println("Please enter valid integers"); //printing the error message
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero"); //printing the error message
        } finally {
            scanner.close(); //closing the scanner
            System.out.println("Operation completed"); //printing the completion message
        }
    }
}
