/*
 * Program     : UC6 Uppercase
 * Description : UC 6 - Validate Password
 *               As a User need to follow pre-defined
 *               Password Rules - Rule1 – minimum 8
 *               Characters
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;
import java.util.Scanner;

// Defines UC6Uppercase class logic and operations
public class UC6Uppercase {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String regex = ".*[A-Z].*"; //validating the uppercase letter

        System.out.println(Pattern.matches(regex, password)
                ? "Uppercase Present" : "Uppercase Missing"); //printing the result

        // Release input/resource stream
        scanner.close();
    }
}
