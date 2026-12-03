/*
 * Program     : Character Frequency Nested Loops
 * Description : Problem 6 - Java Strings Level 3
 *               Write a program to find the frequency of characters in a string using nested loops and display the result
 *               Hint =>
 *               Create a method to find the frequency of characters in a string and return the characters and their frequencies in a 1D array. The logic used here is as follows:
 * Author      : Ashish Srivastava
 * Date        : 30/09/2026
 */
import java.util.Scanner;

public class CharacterFrequencyNestedLoops {
    // Method to find frequency of characters
    public static String[] findFrequency(String text) {
        // Convert string into character array
        char characters[] = text.toCharArray();
        // Array to store frequency of each character
        int frequency[] = new int[characters.length];
        // Outer loop
        for (int i = 0; i < characters.length; i++) {
            // Skip duplicate characters
            if (characters[i] == '0') {
                continue;
            }
            // Initialize frequency to 1
            frequency[i] = 1;
            // Inner loop to find duplicates
            for (int j = i + 1; j < characters.length; j++) {
                if (characters[i] == characters[j]) {
                    frequency[i]++;
                    // Mark duplicate character as '0'
                    characters[j] = '0';
                }
            }
        }
        // Count unique characters
        int uniqueCount = 0;
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') {
                uniqueCount++;
            }
        }
        // 1D String array to store character and frequency
        String result[] = new String[uniqueCount * 2];
        int index = 0;
        // Store characters and their frequencies
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') {
                result[index] = String.valueOf(characters[i]);
                result[index + 1] = String.valueOf(frequency[i]);
                index += 2;
            }
        }
        return result;
    }
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the text: ");
        String text = scanner.nextLine();
        String result[] = findFrequency(text);
        System.out.println("\nCharacter Frequencies:");
        for (int i = 0; i < result.length; i += 2) {
            System.out.println(result[i] + " : " + result[i + 1]);
        }
        scanner.close();
    }
}
