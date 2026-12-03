/*
 * Program     : Unique Characters
 * Description : Problem 2 - Java Strings LEVEL 3
 *               Find unique characters in a string using the charAt() method and display the result
 *               Hint =>
 *               Create a Method to find the length of the text without using the String method length()
 * Author      : Ashish Srivastava
 * Date        : 30/09/2026
 */
import java.util.Scanner;

public class UniqueCharacters {
    // Method to find length without using String.length()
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
    // Method to find unique characters
    public static char[] findUniqueCharacters(String text) {
        int length = findLength(text);
        // Array to store unique characters
        char unique[] = new char[length];
        int uniqueCount = 0;
        // Outer loop checks each character
        for (int i = 0; i < length; i++) {
            char current = text.charAt(i);
            boolean isUnique = true;
            // Inner loop checks previous characters
            for (int j = 0; j < i; j++) {
                if (current == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                unique[uniqueCount] = current;
                uniqueCount++;
            }
        }
        // Create a new array of exact size
        char result[] = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            result[i] = unique[i];
        }
        return result;
    }
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the text: ");
        String text = scanner.nextLine();
        char result[] = findUniqueCharacters(text);
        System.out.print("Unique characters: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
        scanner.close();
    }
}
