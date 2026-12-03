/*
 * Program     : Palindrome
 * Description : Problem 7 - Java Strings Level 3
 *               Write a program to to check if a text is palindrome and display the result
 *               Hint =>
 *               A palindrome is a word, phrase, number, or other sequence of characters that reads the same forward and backward
 * Author      : Ashish Srivastava
 * Date        : 30/09/2026
 */
import java.util.Scanner;

public class Palindrome {
    public static boolean checkUsingReverse(String text) { // Method to reverse a string
        String reverse = ""; 
        for (int i = text.length() - 1; i >= 0; i--) { // Loop through the string from end to start
            reverse += text.charAt(i); // Add characters to reverse string
        }
        return text.equals(reverse); // Compare original string with reverse string
    }
    public static boolean checkUsingTwoPointers(String text) { // Method to check if a string is a palindrome using two pointers
        int start = 0;
        int end = text.length() - 1;
        while (start < end) { // Loop through the string from both ends
            if (text.charAt(start) != text.charAt(end)) { // Compare characters from both ends
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    public static boolean checkUsingRecursion(String text, int start, int end) { // Method to check if a string is a palindrome using recursion
        if (start >= end) { // Base case: If start index is greater than or equal to end index
            return true;
        }
        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }
        return checkUsingRecursion(text, start + 1, end - 1);
    }
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = scanner.nextLine();
        System.out.println("Using reverse: " + checkUsingReverse(text));
        System.out.println("Using two pointers: " + checkUsingTwoPointers(text));
        System.out.println("Using recursion: " + checkUsingRecursion(text, 0, text.length() - 1));
        scanner.close();
    }
}
