/*
 * Program     : Remove Duplicates
 * Description : Extra Problems - Problem 4
 *               Remove Duplicate Characters from a String
 *               Write a Java program to remove all duplicate characters from a string, leaving only
 *               unique characters in their original order.
 * Author      : Ashish Srivastava
 * Date        : 02/10/2026
 */
import java.util.*;

// Defines RemoveDuplicates class logic and operations
public class RemoveDuplicates{
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Enter a string"); 
        String str = scanner.nextLine(); 
        RemoveDuplicates obj = new RemoveDuplicates();
        obj.removeDuplicates(str);
        // Release input/resource stream
        scanner.close();
    }
    // Performs remove duplicates logic
    public void removeDuplicates(String str) {
        String result = ""; 
        // Iterate through elements to execute core computation
        for (int i = 0; i < str.length(); i++) { 
            char ch = str.charAt(i); 
            if (result.indexOf(ch) == -1) { //checking if the character is already in the result string
                result += ch; //adding the character to the result string if it is not already present
            }
        }
        System.out.println("String with duplicates removed: " + result); //printing the result string
    }
}
