/*
 * Program     : Palindrome Check
 * Description : Extra Problems - Problem 3
 *               Palindrome String Check
 *               Write a Java program to check if a given string is a palindrome (a string that reads the
 *               same forward and backward).
 * Author      : Ashish Srivastava
 * Date        : 02/10/2026
 */
import java.util.*;

// Defines PalindromeCheck class logic and operations
public class PalindromeCheck{
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter a string"); //taking input from the user
        String str = scanner.nextLine();
        PalindromeCheck obj = new PalindromeCheck();
        obj.isPalindrome(str);
        // Release input/resource stream
        scanner.close();
    }
    // Performs is palindrome logic
    public void isPalindrome(String str) {
        String reversedStr = "";
        for (int i = str.length() - 1; i >= 0; i--) { //looping through the string from the last index to the first index
            reversedStr += str.charAt(i); //adding the character at the current index to the reversed string
        }
        // Validate condition and branch execution accordingly
        if (str.equals(reversedStr)) {
            System.out.println("The string is a palindrome");
        } else {
            System.out.println("The string is not a palindrome");
        }
    }
}
