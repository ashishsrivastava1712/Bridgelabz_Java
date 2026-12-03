/*
 * Program     : First Number Smallest Check
 * Description : Problem 2- GCR Control Flow Level 1
 *               Write a program to check if the first is the smallest of the 3 numbers.
 *               I/P => number1, number2, number3
 *               O/P => Is the first number the smallest? ____
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.*;

// Defines FirstNumberSmallestCheck class logic and operations
public class FirstNumberSmallestCheck{
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number:");
        int number1 = scanner.nextInt();
        System.out.print("Enter second number:");
        int number2 = scanner.nextInt();
        System.out.print("Enter third number:");
        int number3 = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if(number1 <= number2 && number1 <= number3){
            System.out.println("The first number " + number1 + " is the smallest");
        }else{
            System.out.println("The first number " + number1 + " is not the smallest");
        }
        // Release input/resource stream
        scanner.close();
    }
}
