/*
 * Program     : Count Vowels and Consonants in a File
 * Description : Scans a text file one character at a time using FileReader, normalizes
 *               alphabetic letters to lowercase, and tallies the total number of vowels
 *               and consonants found.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.filereader;

import java.io.FileReader;
import java.io.IOException;

public class CountVowelsInFile {

    // Reads characters sequentially from filePath and reports vowel and consonant totals
    public static void countLetters(String filePath) {
        int vowelTotal = 0;
        int consonantTotal = 0;

        // Open character stream using try-with-resources
        try (FileReader reader = new FileReader(filePath)) {
            int codePoint;
            while ((codePoint = reader.read()) != -1) {
                char lower = Character.toLowerCase((char) codePoint);

                // Classify only ASCII alphabetic characters into vowels or consonants
                if (lower >= 'a' && lower <= 'z') {
                    if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                        vowelTotal++;
                    } else {
                        consonantTotal++;
                    }
                }
            }

            // Print classification counts
            System.out.println("File Scanned : " + filePath);
            System.out.println("Vowels       : " + vowelTotal);
            System.out.println("Consonants   : " + consonantTotal);
        } catch (IOException ex) {
            System.out.println("Could not read file '" + filePath + "': " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        String sourceFile = (args.length > 0) ? args[0] : "paragraph.txt";
        countLetters(sourceFile);
    }
}
