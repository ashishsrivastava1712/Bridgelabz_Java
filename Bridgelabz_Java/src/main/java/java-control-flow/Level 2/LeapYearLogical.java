/*
 * Program     : Leap Year Logical
 * Description : Problem 2 - GCR Control Flow Level 2
 *               Rewrite program 1 to determine Leap Year with single if condition using logical and && and or || operators
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines LeapYearLogical class logic and operations
class LeapYearLogical {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter year:");
        int year = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " is a Leap Year.");
        } else if (year < 1582) {
            System.out.println("The year must be 1582 or later.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
