/*
 * Program     : Count Blank and Non-Empty Lines Using FileReader
 * Description : Reads a text file line by line with FileReader wrapped in BufferedReader
 *               and tallies how many lines are empty or whitespace-only versus lines that
 *               contain visible text.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.filereader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CheckEmptyLinesInFile {

    // Inspects each line of the given file and prints counts of blank and non-empty lines
    public static void analyzeLineStatus(String filePath) {
        int blankCount = 0;
        int filledCount = 0;

        // Open FileReader wrapped in BufferedReader using try-with-resources for auto-closing
        try (BufferedReader lineReader = new BufferedReader(new FileReader(filePath))) {
            String currentLine;
            while ((currentLine = lineReader.readLine()) != null) {
                // Treat empty or whitespace-only lines as blank
                if (currentLine.trim().isEmpty()) {
                    blankCount++;
                } else {
                    filledCount++;
                }
            }

            // Print final line breakdown summary
            System.out.println("File Analyzed   : " + filePath);
            System.out.println("Blank Lines     : " + blankCount);
            System.out.println("Non-Empty Lines : " + filledCount);
            System.out.println("Total Lines     : " + (blankCount + filledCount));
        } catch (IOException ex) {
            System.out.println("Unable to read file '" + filePath + "': " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Use command-line path when provided, otherwise fall back to a default sample file
        String targetFile = (args.length > 0) ? args[0] : "sample_notes.txt";
        analyzeLineStatus(targetFile);
    }
}
