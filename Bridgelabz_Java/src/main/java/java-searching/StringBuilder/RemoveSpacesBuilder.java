/*
 * Program     : Normalize Extra Spaces Using StringBuilder
 * Description : Eliminates leading and trailing whitespace and collapses runs of
 *               multiple spaces between words into a single space using StringBuilder.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuilder;

public class RemoveSpacesBuilder {

    // Collapses all redundant spaces in rawText in a single O(n) scan
    public static String collapseWhitespace(String rawText) {
        // Guard against null or empty strings
        if (rawText == null || rawText.isEmpty()) {
            return "";
        }

        StringBuilder cleaned = new StringBuilder(rawText.length());
        boolean previousWasSpace = false;

        // Scan character by character, skipping leading and duplicate spaces
        for (int i = 0; i < rawText.length(); i++) {
            char ch = rawText.charAt(i);

            if (ch == ' ') {
                // Append a single space only if we already have text and last char wasn't a space
                if (cleaned.length() > 0 && !previousWasSpace) {
                    cleaned.append(' ');
                    previousWasSpace = true;
                }
            } else {
                // Append regular non-space character and clear the space flag
                cleaned.append(ch);
                previousWasSpace = false;
            }
        }

        // Remove any single trailing space left at the end of the buffer
        if (cleaned.length() > 0 && cleaned.charAt(cleaned.length() - 1) == ' ') {
            cleaned.deleteCharAt(cleaned.length() - 1);
        }

        return cleaned.toString();
    }

    public static void main(String[] args) {
        // Test strings with irregular spacing
        String messySentence = "    Clean    code   reads   like   well-written    prose.   ";
        String onlySpaces = "      ";

        // Display normalized outputs wrapped in quotes to reveal boundaries
        System.out.println("Original   : \"" + messySentence + "\"");
        System.out.println("Normalized : \"" + collapseWhitespace(messySentence) + "\"");
        System.out.println("Blank Test : \"" + collapseWhitespace(onlySpaces) + "\"");
    }
}
