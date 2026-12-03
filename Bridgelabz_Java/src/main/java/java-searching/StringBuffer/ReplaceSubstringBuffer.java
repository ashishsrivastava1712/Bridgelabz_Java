/*
 * Program     : Replace Substring Using StringBuffer
 * Description : Finds every occurrence of a target substring inside a text and
 *               substitutes it with a replacement string using StringBuffer.replace().
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuffer;

public class ReplaceSubstringBuffer {

    // Replaces all occurrences of oldTerm with newTerm inside sourceText
    public static String replaceAllOccurrences(String sourceText, String oldTerm, String newTerm) {
        // Guard against null text or empty search patterns
        if (sourceText == null || oldTerm == null || oldTerm.isEmpty() || newTerm == null) {
            return sourceText;
        }

        StringBuffer mutableText = new StringBuffer(sourceText);
        int cursor = 0;

        // Repeatedly locate the next match starting from cursor
        while (true) {
            int matchPos = mutableText.indexOf(oldTerm, cursor);

            // Stop once no further occurrence exists
            if (matchPos == -1) {
                break;
            }

            // Substitute the matched segment with the replacement string
            mutableText.replace(matchPos, matchPos + oldTerm.length(), newTerm);

            // Advance cursor past the newly inserted text to prevent infinite loops
            cursor = matchPos + newTerm.length();
        }

        return mutableText.toString();
    }

    public static void main(String[] args) {
        // Sample paragraph containing repeated target words
        String note = "Java is fast. Learning Java helps build reliable Java services.";
        String target = "Java";
        String replacement = "Modern Java";

        // Perform full replacement and display before/after output
        String updated = replaceAllOccurrences(note, target, replacement);
        System.out.println("Original : " + note);
        System.out.println("Updated  : " + updated);
    }
}
