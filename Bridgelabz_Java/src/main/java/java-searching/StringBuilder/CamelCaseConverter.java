/*
 * Program     : Convert a Phrase to camelCase Using StringBuilder
 * Description : Transforms phrases separated by spaces, underscores, or hyphens
 *               into standard camelCase identifiers in a single pass with StringBuilder.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuilder;

public class CamelCaseConverter {

    // Converts a delimiter-separated phrase into camelCase formatting
    public static String convertToCamelCase(String phrase) {
        // Guard against null or blank inputs
        if (phrase == null || phrase.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder(phrase.length());
        boolean nextUpper = false;

        // Walk through every character and handle separators cleanly
        for (int i = 0; i < phrase.length(); i++) {
            char ch = phrase.charAt(i);

            if (ch == ' ' || ch == '_' || ch == '-') {
                // Capitalize the upcoming word only after at least one character is written
                if (result.length() > 0) {
                    nextUpper = true;
                }
            } else {
                // Append uppercase if starting a subsequent word, otherwise lowercase
                if (nextUpper) {
                    result.append(Character.toUpperCase(ch));
                    nextUpper = false;
                } else {
                    result.append(Character.toLowerCase(ch));
                }
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        // Sample identifiers using spaces, underscores, hyphens, and extra delimiters
        String[] inputs = {
            "student_registration_number",
            "  convert-this-phrase  ",
            "USER PROFILE   SETTINGS"
        };

        // Display each original phrase alongside its camelCase output
        for (String item : inputs) {
            System.out.println("\"" + item + "\" -> \"" + convertToCamelCase(item) + "\"");
        }
    }
}
