/*
 * Program     : UC4 Mobile Number
 * Description : UC 4 - Validate Mobile Number
 *               As a User need to follow pre-defined
 *               Mobile Format - E.g. 91 9919819801 - Country code follow by space and 10
 *               digit number
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;
import java.util.Scanner;

// Defines UC4MobileNumber class logic and operations
public class UC4MobileNumber {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter mobile number: ");
        String mobile = scanner.nextLine();

        String regex = "^[0-9]{2} [0-9]{10}$"; //validating the mobile number

        System.out.println(Pattern.matches(regex, mobile)
                ? "Valid Mobile Number" : "Invalid Mobile Number"); //printing the result

        // Release input/resource stream
        scanner.close();
    }
}
