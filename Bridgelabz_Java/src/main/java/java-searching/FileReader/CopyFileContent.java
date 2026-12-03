/*
 * Program     : Copy File Content Using FileReader and FileWriter
 * Description : Transfers text from a source file into a destination file in buffered
 *               character chunks using FileReader and FileWriter inside a try-with-resources
 *               statement for safe resource cleanup.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.filereader;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyFileContent {

    // Copies character data in 1024-char chunks from sourcePath to destPath
    public static void transferTextFile(String sourcePath, String destPath) {
        char[] chunkBuffer = new char[1024];
        int totalCopied = 0;

        // Manage both FileReader and FileWriter lifecycle automatically
        try (FileReader reader = new FileReader(sourcePath);
             FileWriter writer = new FileWriter(destPath)) {

            int charsRead;
            // Read each chunk until EOF (-1) and write only the valid slice
            while ((charsRead = reader.read(chunkBuffer)) != -1) {
                writer.write(chunkBuffer, 0, charsRead);
                totalCopied += charsRead;
            }

            System.out.println("Copied " + totalCopied + " characters from '" + sourcePath + "' to '" + destPath + "'.");
        } catch (IOException ex) {
            System.out.println("File copy failed: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Allow optional CLI arguments for source and destination file paths
        String inputPath = (args.length > 0) ? args[0] : "source_document.txt";
        String outputPath = (args.length > 1) ? args[1] : "copied_document.txt";

        transferTextFile(inputPath, outputPath);
    }
}
