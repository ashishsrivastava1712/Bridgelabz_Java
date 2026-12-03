/*
 * Program     : Decode Byte Array Stream Using InputStreamReader
 * Description : Converts a raw UTF-8 byte array into readable text by wrapping it inside a
 *               ByteArrayInputStream, decoding bytes through InputStreamReader, and
 *               accumulating lines with BufferedReader.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class ReadByteArrayStream {

    // Decodes UTF-8 bytes from a byte array into a complete String via InputStreamReader
    public static String decodeUtf8Bytes(byte[] rawBytes) throws IOException {
        StringBuilder decodedText = new StringBuilder();

        // Chain ByteArrayInputStream -> InputStreamReader -> BufferedReader
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new ByteArrayInputStream(rawBytes), StandardCharsets.UTF_8))) {

            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                // Preserve line breaks between multiple lines in the payload
                if (!firstLine) {
                    decodedText.append(System.lineSeparator());
                }
                decodedText.append(line);
                firstLine = false;
            }
        }
        return decodedText.toString();
    }

    public static void main(String[] args) {
        String sampleMessage = "Hello from Ashish!\nJava InputStreamReader bridges bytes to characters.";
        byte[] encodedBytes = sampleMessage.getBytes(StandardCharsets.UTF_8);

        try {
            // Decode the raw byte payload back to text and print diagnostics
            String output = decodeUtf8Bytes(encodedBytes);
            System.out.println("Raw Byte Length : " + encodedBytes.length);
            System.out.println("Decoded Content :");
            System.out.println(output);
        } catch (IOException ex) {
            System.out.println("Decoding error: " + ex.getMessage());
        }
    }
}
