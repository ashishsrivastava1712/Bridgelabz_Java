/*
 * Program     : Quotient And Remainder
 * Description : Problem 9 - GCR Array Method Level 1
 *               Write a program to take 2 numbers and print their quotient and reminder
 *               Hint =>
 *               Take user input as integer
 * Author      : Ashish Srivastava
 * Date        : 27/09/2026
 */
import java.util.Scanner;

// Defines QuotientAndRemainder class logic and operations
class QuotientAndRemainder {
    // Performs calculate quotient and remainder logic
    public int[] calculateQuotientAndRemainder(int dividend, int divisor) {
        int quotient = dividend / divisor; //calculating the quotient
        int remainder = dividend % divisor; //calculating the remainder
        return new int[]{quotient, remainder};
    }
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the dividend: ");
        int dividend = scanner.nextInt();
        System.out.print("Enter the divisor: ");
        int divisor = scanner.nextInt();
        QuotientAndRemainder obj = new QuotientAndRemainder();
        int result[] = obj.calculateQuotientAndRemainder(dividend, divisor); //calling the method to calculate the quotient and remainder
        System.out.println("Quotient: " + result[0]); 
        System.out.println("Remainder: " + result[1]);
        // Release input/resource stream
        scanner.close();
    }
}
