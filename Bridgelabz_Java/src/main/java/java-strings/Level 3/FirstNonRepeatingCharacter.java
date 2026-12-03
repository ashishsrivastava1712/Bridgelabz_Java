/*
 * Program     : First Non Repeating Character
 * Description : Problem 3 - Java String LEVEL 3
 *               Write a program to find the first non-repeating character in a string and show the result
 *               Hint =>
 *               Non-repeating character is a character that occurs only once in the string
 * Author      : Ashish Srivastava
 * Date        : 30/09/2026
 */
import java.util.Scanner;

public class FirstNonRepeatingCharacter {
    // Method to find the length without using String.length()
    public static int findLength(String text) {
        int length = 0;
        try {
            while (true) {
                text.charAt(length);
                length++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // End of string reached
        }
        return length;
    }
    // Method to find the first non-repeating character
    public static char findFirstNonRepeating(String text) {
        int frequency[] = new int[256];
        int length = findLength(text);
        // Find frequency of each character
        for (int i = 0; i < length; i++) {
            char current = text.charAt(i);
            frequency[current]++;
        }
        // Find the first character with frequency 1
        for (int i = 0; i < length; i++) {
            char current = text.charAt(i);
            if (frequency[current] == 1) {
                return current;
            }
        }
        // Return '\0' if no non-repeating character exists
        return '\0';
    }
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the text: ");
        String text = scanner.nextLine();
        char result = findFirstNonRepeating(text);
        if (result == '\0') {
            System.out.println("There is no non-repeating character.");
        } else {
            System.out.println("First non-repeating character: " + result);
        }
        scanner.close();
    }
}
