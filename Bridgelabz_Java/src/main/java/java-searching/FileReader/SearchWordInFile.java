/*
 * Program     : Search a Word in a File Using FileReader
 * Description : Scans a text file line by line with FileReader and BufferedReader to find
 *               case-insensitive whole-word matches for a target word, reporting every
 *               matching line number and the total number of occurrences.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.filereader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SearchWordInFile {

    // Searches for targetWord (case-insensitive) across all lines in filePath
    public static void findWordOccurrences(String filePath, String targetWord) {
        int lineNo = 0;
        int matchCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String lineContent;
            while ((lineContent = reader.readLine()) != null) {
                lineNo++;
                // Split line into alphanumeric tokens to avoid partial substring matches
                String[] tokens = lineContent.split("\\W+");
                for (String token : tokens) {
                    if (token.equalsIgnoreCase(targetWord)) {
                        matchCount++;
                        System.out.println("Found '" + targetWord + "' on line " + lineNo + ": " + lineContent.trim());
                        break;
                    }
                }
            }

            // Summarize total lines where the keyword was found
            System.out.println("Search completed. Matching lines found: " + matchCount);
        } catch (IOException ex) {
            System.out.println("Could not search file '" + filePath + "': " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Read file path and search term from CLI arguments or use defaults
        String path = (args.length > 0) ? args[0] : "notes.txt";
        String keyword = (args.length > 1) ? args[1] : "java";

        findWordOccurrences(path, keyword);
    }
}
