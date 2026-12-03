/*
 * Program     : UC7 Digit
 * Description : Rule3
 *               – Should have at least 1
 *               Number - NOTE – All rules must be passed
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;
import java.util.Scanner;

// Defines UC7Digit class logic and operations
public class UC7Digit {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String regex = ".*[0-9].*";

        System.out.println(Pattern.matches(regex, password)
                ? "Digit Present" : "Digit Missing");

        // Release input/resource stream
        scanner.close();
    }
}
