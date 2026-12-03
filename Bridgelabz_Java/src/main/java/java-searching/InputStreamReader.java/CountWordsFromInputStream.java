/*
 * Program     : Count Words from File Stream Using InputStreamReader
 * Description : Reads a UTF-8 encoded text file by chaining FileInputStream,
 *               InputStreamReader, and BufferedReader, splitting each non-blank line
 *               on whitespace to compute the total word count.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class CountWordsFromInputStream {

    // Decodes bytes as UTF-8 characters and returns the total number of words in the file
    public static int countWordsInStream(String filePath) {
        int wordCount = 0;

        // Bridge byte stream to character stream with explicit UTF-8 encoding
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                // Count whitespace-separated tokens on every non-empty line
                if (!trimmed.isEmpty()) {
                    wordCount += trimmed.split("\\s+").length;
                }
            }
        } catch (IOException ex) {
            System.out.println("Error processing '" + filePath + "': " + ex.getMessage());
            return -1;
        }
        return wordCount;
    }

    public static void main(String[] args) {
        String sourceFile = (args.length > 0) ? args[0] : "report.txt";
        int totalWords = countWordsInStream(sourceFile);

        // Display word count only when the file was successfully opened
        if (totalWords >= 0) {
            System.out.println("File        : " + sourceFile);
            System.out.println("Total Words : " + totalWords);
        }
    }
}
