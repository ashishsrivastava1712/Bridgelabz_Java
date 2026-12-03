/*
 * Program     : UC1 First Name
 * Description : UC 1 - Validate First Name
 *               User First Name Starts With Cap and
 *               has minimum 3 characters
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;
import java.util.Scanner;

// Defines UC1FirstName class logic and operations
public class UC1FirstName {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String name = scanner.nextLine();

        String regex = "^[A-Z][a-zA-Z]{2,}$"; //validating the first name

        if (Pattern.matches(regex, name)) { //checking if the first name is valid
            System.out.println("Valid First Name");
        } else { //printing the result
            System.out.println("Invalid First Name");
        }

        // Release input/resource stream
        scanner.close();
    }
}
