/*
 * Program     : UC5 Password Length
 * Description : UC 5 - Validate Password Length
 *               As a User need to follow pre-defined
 *               Password Rules - Rule1 – minimum 8 characters
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;
import java.util.Scanner;

// Defines UC5PasswordLength class logic and operations
public class UC5PasswordLength {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String regex = "^.{8,}$"; //validating the password length

        System.out.println(Pattern.matches(regex, password)
                ? "Valid Length" : "Password must have 8 characters"); //printing the result

        // Release input/resource stream
        scanner.close();
    }
}
