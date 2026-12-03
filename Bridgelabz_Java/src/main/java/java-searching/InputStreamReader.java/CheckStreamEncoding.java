/*
 * Program     : Inspect Character Encoding of InputStreamReader
 * Description : Demonstrates how InputStreamReader reports its configured character
 *               encoding via getEncoding() when instantiated with the platform default
 *               charset, UTF-8, and UTF-16 byte streams.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class CheckStreamEncoding {

    // Creates an InputStreamReader for the given charset (or default if null) and returns its encoding name
    public static String inspectEncoding(byte[] rawPayload, Charset requestedCharset) throws IOException {
        // Wrap the byte array inside a ByteArrayInputStream
        try (ByteArrayInputStream byteStream = new ByteArrayInputStream(rawPayload);
             InputStreamReader streamReader = (requestedCharset == null)
                     ? new InputStreamReader(byteStream)
                     : new InputStreamReader(byteStream, requestedCharset)) {

            // Query the canonical encoding identifier used by this reader
            return streamReader.getEncoding();
        }
    }

    public static void main(String[] args) {
        byte[] sampleBytes = "Character encoding check".getBytes(StandardCharsets.UTF_8);

        try {
            // Inspect default platform encoding alongside explicit UTF-8 and UTF-16 charsets
            String defaultEnc = inspectEncoding(sampleBytes, null);
            String utf8Enc = inspectEncoding(sampleBytes, StandardCharsets.UTF_8);
            String utf16Enc = inspectEncoding(sampleBytes, StandardCharsets.UTF_16);

            // Display reported canonical encoding labels
            System.out.println("=== InputStreamReader Encoding Report ===");
            System.out.println("Default Platform Encoding : " + defaultEnc);
            System.out.println("Explicit UTF-8 Encoding   : " + utf8Enc);
            System.out.println("Explicit UTF-16 Encoding  : " + utf16Enc);
        } catch (IOException ex) {
            System.out.println("Error inspecting stream encoding: " + ex.getMessage());
        }
    }
}
