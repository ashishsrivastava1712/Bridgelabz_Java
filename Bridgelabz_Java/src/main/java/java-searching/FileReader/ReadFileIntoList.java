/*
 * Program     : Read File Lines into a List Using FileReader
 * Description : Reads every line from a text file using FileReader wrapped in BufferedReader,
 *               stores all lines inside an ArrayList<String>, and displays the indexed list
 *               contents on the console.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.filereader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadFileIntoList {

    // Loads all lines from filePath into a newly created ArrayList
    public static List<String> loadLines(String filePath) {
        List<String> collectedLines = new ArrayList<>();

        // Wrap FileReader inside BufferedReader for line-by-line reads
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String entry;
            while ((entry = reader.readLine()) != null) {
                collectedLines.add(entry);
            }
        } catch (IOException ex) {
            System.out.println("Unable to load file '" + filePath + "': " + ex.getMessage());
        }
        return collectedLines;
    }

    public static void main(String[] args) {
        String sourcePath = (args.length > 0) ? args[0] : "tasks.txt";
        List<String> lines = loadLines(sourcePath);

        // Print each stored line with its 1-based line number
        System.out.println("Total Lines Loaded: " + lines.size());
        for (int idx = 0; idx < lines.size(); idx++) {
            System.out.println((idx + 1) + ": " + lines.get(idx));
        }
    }
}
