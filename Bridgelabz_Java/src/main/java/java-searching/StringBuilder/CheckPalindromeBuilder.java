/*
 * Program     : Check Palindrome Ignoring Spaces and Punctuation
 * Description : Strips non-alphanumeric characters and normalizes case using
 *               StringBuilder, then compares the cleaned text with its reversed copy.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuilder;

public class CheckPalindromeBuilder {

    // Filters alphanumeric characters and verifies palindrome symmetry
    public static boolean isAlphanumericPalindrome(String sentence) {
        // Treat null input as non-palindrome
        if (sentence == null) {
            return false;
        }

        // Build a cleaned lowercase buffer containing only letters and digits
        StringBuilder sanitized = new StringBuilder();
        for (int idx = 0; idx < sentence.length(); idx++) {
            char ch = sentence.charAt(idx);
            if (Character.isLetterOrDigit(ch)) {
                sanitized.append(Character.toLowerCase(ch));
            }
        }

        // Create a reversed copy without mutating the sanitized forward text
        String forward = sanitized.toString();
        String backward = new StringBuilder(sanitized).reverse().toString();

        // Check whether forward and backward readings match identically
        return forward.equals(backward);
    }

    public static void main(String[] args) {
        // Sample phrases containing spaces, commas, and mixed casing
        String[] testCases = {
            "A man, a plan, a canal: Panama",
            "No lemon, no melon!",
            "Was it a car or a cat I saw?",
            "Java Data Structures 2026"
        };

        // Test each phrase and print the verdict
        for (String phrase : testCases) {
            System.out.println("\"" + phrase + "\" -> Palindrome? " + isAlphanumericPalindrome(phrase));
        }
    }
}
