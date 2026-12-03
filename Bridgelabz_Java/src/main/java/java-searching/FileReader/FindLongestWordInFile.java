/*
 * Program     : Find Longest Word in a File Using FileReader
 * Description : Reads a text file line by line with FileReader and BufferedReader, splits
 *               each line on non-word delimiters, and identifies the longest word along
 *               with its character length.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.filereader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FindLongestWordInFile {

    // Scans all words in the specified file and returns the longest one discovered
    public static String locateLongestWord(String filePath) {
        String longestWord = "";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                // Split by non-word characters so punctuation is excluded from word length
                String[] words = currentLine.split("\\W+");
                for (String token : words) {
                    if (token.length() > longestWord.length()) {
                        longestWord = token;
                    }
                }
            }
        } catch (IOException ex) {
            System.out.println("Failed to process file '" + filePath + "': " + ex.getMessage());
            return null;
        }
        return longestWord;
    }

    public static void main(String[] args) {
        String inputPath = (args.length > 0) ? args[0] : "story.txt";
        String result = locateLongestWord(inputPath);

        // Display result if the file was successfully processed
        if (result != null) {
            if (result.isEmpty()) {
                System.out.println("No words were found in '" + inputPath + "'.");
            } else {
                System.out.println("Longest Word : " + result + " (Length: " + result.length() + ")");
            }
        }
    }
}
