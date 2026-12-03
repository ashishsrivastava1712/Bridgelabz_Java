/*
 * Program     : String Compression (Run-Length Encoding) Using StringBuilder
 * Description : Compresses consecutive duplicate characters into <char><count>
 *               pairs using StringBuilder, returning the original string if not shortened.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuilder;

public class CompressStringBuilder {

    // Performs basic run-length encoding and returns whichever string is shorter
    public static String encodeRuns(String raw) {
        // Short strings of length 0 or 1 cannot become shorter after encoding
        if (raw == null || raw.length() <= 1) {
            return raw;
        }

        StringBuilder compressed = new StringBuilder();
        int runLength = 1;

        // Scan characters and count consecutive identical runs
        for (int i = 0; i < raw.length(); i++) {
            boolean matchesNext = (i + 1 < raw.length()) && (raw.charAt(i) == raw.charAt(i + 1));

            if (matchesNext) {
                // Extend current character run
                runLength++;
            } else {
                // Flush character and its count, then reset run counter
                compressed.append(raw.charAt(i)).append(runLength);
                runLength = 1;
            }
        }

        // Only return the compressed version if it strictly saves characters
        return compressed.length() < raw.length() ? compressed.toString() : raw;
    }

    public static void main(String[] args) {
        // Mix of highly repetitive and non-repetitive test strings
        String[] samples = {"aaabbccccd", "wwwwaaadexxxxxx", "abcdef", "aabb"};

        // Display original and encoded strings side by side
        for (String text : samples) {
            System.out.println("Input: \"" + text + "\" -> Result: \"" + encodeRuns(text) + "\"");
        }
    }
}
