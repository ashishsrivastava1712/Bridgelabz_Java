/*
 * Program     : Leap Year
 * Description : Problem 1 - GCR Control Flow Level 2
 *               Write a LeapYear program that takes a year as input and outputs the Year is a Leap Year or not a Leap Year.
 *               Hint =>
 *               The LeapYear program only works for year >= 1582, corresponding to a year in the Gregorian calendar. So ensure to check for the same.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines LeapYear class logic and operations
class LeapYear {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter year:");
        int year = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (year >= 1582) {
            // Validate condition and branch execution accordingly
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year.");
            }
            else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year.");
            }
            else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year.");
            }
            else {
                System.out.println(year + " is not a Leap Year.");
            }
        } else {
            System.out.println("The year must be 1582 or later.");
        }
        // Release input/resource stream
        scanner.close();
    }
}
