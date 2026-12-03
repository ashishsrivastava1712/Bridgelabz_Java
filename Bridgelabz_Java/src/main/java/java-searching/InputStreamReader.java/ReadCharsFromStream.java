/*
 * Program     : Count Letters and Digits from File Stream
 * Description : Reads a file character by character using FileInputStream wrapped in a
 *               UTF-8 InputStreamReader, classifying each character via Character.isLetter()
 *               and Character.isDigit() to tally alphabetic and numeric characters.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class ReadCharsFromStream {

    // Reads characters individually from filePath and displays letter and digit counts
    public static void tallyLettersAndDigits(String filePath) {
        int letterTotal = 0;
        int digitTotal = 0;
        int otherTotal = 0;

        // Open file stream with explicit UTF-8 character decoding
        try (InputStreamReader reader = new InputStreamReader(
                new FileInputStream(filePath), StandardCharsets.UTF_8)) {

            int charValue;
            while ((charValue = reader.read()) != -1) {
                char symbol = (char) charValue;
                // Classify each decoded character into letter, digit, or other
                if (Character.isLetter(symbol)) {
                    letterTotal++;
                } else if (Character.isDigit(symbol)) {
                    digitTotal++;
                } else {
                    otherTotal++;
                }
            }

            // Print classification breakdown
            System.out.println("File Analyzed : " + filePath);
            System.out.println("Letters       : " + letterTotal);
            System.out.println("Digits        : " + digitTotal);
            System.out.println("Other Chars   : " + otherTotal);
        } catch (IOException ex) {
            System.out.println("Failed to read '" + filePath + "': " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        String targetFile = (args.length > 0) ? args[0] : "records.txt";
        tallyLettersAndDigits(targetFile);
    }
}
