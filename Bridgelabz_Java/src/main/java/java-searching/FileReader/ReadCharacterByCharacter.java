/*
 * Program     : Read a File Character by Character Using FileReader
 * Description : Opens a text file via FileReader and reads one character code at a time
 *               until EOF (-1), printing every character directly to standard output.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.filereader;

import java.io.FileReader;
import java.io.IOException;

public class ReadCharacterByCharacter {

    // Streams individual characters from the file and prints them to the console
    public static void displayCharacters(String filePath) {
        int charCount = 0;

        // Open FileReader inside try-with-resources to guarantee closure
        try (FileReader charStream = new FileReader(filePath)) {
            int rawCode;
            // Loop until read() signals end of stream with -1
            while ((rawCode = charStream.read()) != -1) {
                System.out.print((char) rawCode);
                charCount++;
            }
            System.out.println("\n--- Total characters read: " + charCount + " ---");
        } catch (IOException ex) {
            System.out.println("Error reading '" + filePath + "': " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Use CLI argument when supplied; otherwise use a default sample filename
        String fileName = (args.length > 0) ? args[0] : "greeting.txt";
        displayCharacters(fileName);
    }
}
