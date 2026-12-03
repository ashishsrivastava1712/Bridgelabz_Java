/*
 * Program     : Reverse String
 * Description : Extra Problems - Problem 2
 *               Reverse a String
 *               Write a Java program to reverse a given string without using any built-in reverse
 *               functions.
 * Author      : Ashish Srivastava
 * Date        : 02/10/2026
 */
import java.util.*;

// Defines ReverseString class logic and operations
public class ReverseString {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();
        ReverseString obj = new ReverseString();
        obj.reverseString(str);
        // Release input/resource stream
        scanner.close();
    }
    // Performs reverse string logic
    public void reverseString(String str) {
        String reversedStr = "";
        for (int i = str.length() - 1; i >= 0; i--) { //looping through the string from backwards
            reversedStr += str.charAt(i); //adding all the elements to the new string
        }
        System.out.println("Reversed string: " + reversedStr);
    }
}
