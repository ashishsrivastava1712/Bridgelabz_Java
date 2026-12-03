/*
 * Program     : Join Strings with Custom Delimiter Using StringBuilder
 * Description : Concatenates an array of strings separated by a custom delimiter
 *               using StringBuilder without appending an extra trailing delimiter.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuilder;

public class JoinStringsWithDelimiter {

    // Joins all elements in tokens using the given separator between adjacent items
    public static String combineWithSeparator(String[] tokens, String separator) {
        // Handle null or empty arrays cleanly
        if (tokens == null || tokens.length == 0) {
            return "";
        }

        // Default null separator to empty string
        String safeSeparator = (separator == null) ? "" : separator;
        StringBuilder joined = new StringBuilder();

        // Append each element and place the delimiter only between consecutive items
        for (int idx = 0; idx < tokens.length; idx++) {
            joined.append(tokens[idx]);
            if (idx < tokens.length - 1) {
                joined.append(safeSeparator);
            }
        }

        return joined.toString();
    }

    public static void main(String[] args) {
        // Sample city names and course topics
        String[] cities = {"Lucknow", "Bengaluru", "Pune", "Hyderabad", "Jaipur"};
        String[] modules = {"Arrays", "Strings", "LinkedList", "Trees"};

        // Demonstrate joining with different delimiters
        System.out.println("Comma-separated : " + combineWithSeparator(cities, ", "));
        System.out.println("Arrow-separated : " + combineWithSeparator(modules, " -> "));
    }
}
