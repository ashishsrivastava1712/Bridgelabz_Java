/*
 * Program     : Count Lines, Words, and Characters in a File
 * Description : Reads a text file through FileReader wrapped in BufferedReader and
 *               computes the total count of lines, whitespace-separated words, and
 *               characters present in the file.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.filereader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountLinesWordsChars {

    // Reads the file line by line and tallies lines, words, and characters
    public static void summarizeFileMetrics(String filePath) {
        int lineTotal = 0;
        int wordTotal = 0;
        int charTotal = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String lineText;
            while ((lineText = reader.readLine()) != null) {
                lineTotal++;
                charTotal += lineText.length();

                // Split non-blank lines on one or more whitespace characters to count words
                String cleaned = lineText.trim();
                if (!cleaned.isEmpty()) {
                    String[] tokens = cleaned.split("\\s+");
                    wordTotal += tokens.length;
                }
            }

            // Display computed file statistics
            System.out.println("=== File Summary for " + filePath + " ===");
            System.out.println("Total Lines      : " + lineTotal);
            System.out.println("Total Words      : " + wordTotal);
            System.out.println("Total Characters : " + charTotal);
        } catch (IOException ex) {
            System.out.println("Error reading file '" + filePath + "': " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Accept file path from arguments or default to a sample text file
        String path = (args.length > 0) ? args[0] : "article.txt";
        summarizeFileMetrics(path);
    }
}
