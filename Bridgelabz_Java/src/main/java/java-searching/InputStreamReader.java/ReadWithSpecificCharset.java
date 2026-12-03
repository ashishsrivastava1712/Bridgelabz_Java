/*
 * Program     : Read File with Explicit Charset Using InputStreamReader
 * Description : Opens a file through FileInputStream wrapped in an InputStreamReader
 *               configured with StandardCharsets.UTF_8, prints the active stream encoding,
 *               and outputs all decoded lines via BufferedReader.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class ReadWithSpecificCharset {

    // Reads and prints a text file using the explicitly provided Charset
    public static void readUsingCharset(String filePath, Charset charset) {
        // Open FileInputStream -> InputStreamReader -> BufferedReader with explicit charset
        try (InputStreamReader streamReader = new InputStreamReader(new FileInputStream(filePath), charset);
             BufferedReader lineReader = new BufferedReader(streamReader)) {

            // Display the active character encoding reported by InputStreamReader
            System.out.println("Active Stream Encoding : " + streamReader.getEncoding());
            System.out.println("--- File Contents (" + filePath + ") ---");

            String line;
            while ((line = lineReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException ex) {
            System.out.println("Unable to read file '" + filePath + "': " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Read file path from CLI arguments or fall back to a default UTF-8 sample file
        String path = (args.length > 0) ? args[0] : "utf8_sample.txt";
        readUsingCharset(path, StandardCharsets.UTF_8);
    }
}
