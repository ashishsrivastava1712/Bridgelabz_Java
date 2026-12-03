/*
 * Program     : UC2 Last Name
 * Description : UC 2 - Validate Last Name
 *               User Last Name Starts With Cap and has minimum 3 characters
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;
import java.util.Scanner;

// Defines UC2LastName class logic and operations
public class UC2LastName {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter last name: ");
        String name = scanner.nextLine();

        String regex = "^[A-Z][a-zA-Z]{2,}$"; //validating the last name

        System.out.println(Pattern.matches(regex, name)
                ? "Valid Last Name" : "Invalid Last Name"); //validating the last name

        // Release input/resource stream
        scanner.close();
    }
}
