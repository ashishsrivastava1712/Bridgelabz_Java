/*
 * Program     : Frequency Of Unique Characters
 * Description : Problem 5 - Java String LEVEL 3
 *               Write a program to find the frequency of characters in a string using unique characters and display the result
 *               Hint =>
 *               Create a method to Find unique characters in a string using the charAt() method and return them as a 1D array.  Use Nested Loops to find the unique characters in the text
 * Author      : Ashish Srivastava
 * Date        : 30/09/2026
 */
import java.util.Scanner;

public class FrequencyOfUniqueCharacters {
    // Method to find unique characters using nested loops
    public static char[] uniqueCharacters(String text) {
        int length = text.length();
        // Array to store unique characters (max size = text length)
        char unique[] = new char[length];
        int uniqueCount = 0;
        // Check each character for uniqueness
        for (int i = 0; i < length; i++) {
            char current = text.charAt(i);
            boolean isUnique = true;
            // Compare with previous characters
            for (int j = 0; j < i; j++) {
                if (current == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }
            // If unique, add to array
            if (isUnique) {
                unique[uniqueCount] = current;
                uniqueCount++;
            }
        }
        // Trim array to exact size
        char result[] = new char[uniqueCount];
        System.arraycopy(unique, 0, result, 0, uniqueCount);
        return result;
    }
    // Method to find frequency of each character
    public static int[][] findFrequency(String text, char[] uniqueChars) {
        int uniqueCount = uniqueChars.length;
        // 2D array: [character][frequency]
        int result[][] = new int[uniqueCount][2];
        // Calculate frequency for each unique character
        for (int i = 0; i < uniqueCount; i++) {
            char currentChar = uniqueChars[i];
            int frequency = 0;
            // Count occurrences in original text
            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(j) == currentChar) {
                    frequency++;
                }
            }
            // Store character and frequency
            result[i][0] = currentChar;
            result[i][1] = frequency;
        }
        return result;
    }
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the text: ");
        String text = scanner.nextLine();
        // Step 1: Find unique characters
        char unique[] = uniqueCharacters(text);
        // Step 2: Calculate frequency
        int frequencyArray[][] = findFrequency(text, unique);
        System.out.println("\nCharacter Frequencies:");
        // Step 3: Display results
        for (int i = 0; i < frequencyArray.length; i++) {
            char character = (char) frequencyArray[i][0];
            int frequency = frequencyArray[i][1];
            System.out.println(character + " : " + frequency);
        }
        scanner.close();
    }
}
