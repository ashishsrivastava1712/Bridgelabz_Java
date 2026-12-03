/*
 * Program     : UC3 Email
 * Description : UC 3 - Validate Email ID
 *               - Email ID: abc.xyz@bl.co.in -
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;
import java.util.Scanner;

// Defines UC3Email class logic and operations
public class UC3Email {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        String regex =
                "^[A-Za-z0-9]+(\\.[A-Za-z0-9]+)?@"
                + "[A-Za-z0-9]+\\.[A-Za-z]{2,}"
                + "(\\.[A-Za-z]{2,})?$"; //validating the email

        System.out.println(Pattern.matches(regex, email)
                ? "Valid Email" : "Invalid Email"); //printing the result

        // Release input/resource stream
        scanner.close();
    }
}
