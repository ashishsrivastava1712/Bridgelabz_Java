/*
 * Program     : Convert File Encoding from ISO-8859-1 to UTF-8
 * Description : Reads characters from an ISO-8859-1 encoded source file using
 *               InputStreamReader and writes the decoded characters into a UTF-8 target
 *               file using OutputStreamWriter via a fixed character buffer.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class ConvertEncodingFile {

    // Re-encodes text content from ISO-8859-1 into UTF-8 using buffered char transfers
    public static void transcodeIsoToUtf8(String sourceFile, String targetFile) {
        char[] transferBuffer = new char[2048];
        int totalChars = 0;

        // Open both streams with explicit charsets inside try-with-resources
        try (InputStreamReader isoReader = new InputStreamReader(new FileInputStream(sourceFile), StandardCharsets.ISO_8859_1);
             OutputStreamWriter utf8Writer = new OutputStreamWriter(new FileOutputStream(targetFile), StandardCharsets.UTF_8)) {

            int count;
            // Stream decoded chunks from ISO-8859-1 directly into UTF-8 output
            while ((count = isoReader.read(transferBuffer)) != -1) {
                utf8Writer.write(transferBuffer, 0, count);
                totalChars += count;
            }

            System.out.println("Transcoded " + totalChars + " characters from ISO-8859-1 to UTF-8.");
            System.out.println("Output written to: " + targetFile);
        } catch (IOException ex) {
            System.out.println("Encoding conversion failed: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Use command-line paths when supplied, otherwise fall back to default filenames
        String inputPath = (args.length > 0) ? args[0] : "legacy_latin1.txt";
        String outputPath = (args.length > 1) ? args[1] : "converted_utf8.txt";

        transcodeIsoToUtf8(inputPath, outputPath);
    }
}
