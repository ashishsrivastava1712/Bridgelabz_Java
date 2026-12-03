/*
 * Program     : UC8 Password Validation
 * Description : Implements UC8 Password Validation as part of Regex practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;
import java.util.Scanner;

// Defines UC8PasswordValidation class logic and operations
public class UC8PasswordValidation {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String regex =
                "^(?=.*[A-Z])(?=.*[0-9])(?=.{8,}$)"
                + "[A-Za-z0-9]*[^A-Za-z0-9]"
                + "[A-Za-z0-9]*$"; 

        System.out.println(Pattern.matches(regex, password)
                ? "Valid Password" : "Invalid Password");

        // Release input/resource stream
        scanner.close();
    }
}
