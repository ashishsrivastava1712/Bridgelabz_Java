/*
 * Program     : Check Palindrome Using StringBuffer
 * Description : Verifies whether a given string reads identically forward and
 *               backward (case-insensitive) by reversing a normalized StringBuffer copy.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuffer;

public class CheckPalindromeBuffer {

    // Normalizes the input to lowercase and checks equality against its reverse
    public static boolean isPalindromeWord(String candidate) {
        // Null strings are not considered valid palindromes
        if (candidate == null) {
            return false;
        }

        // Convert to lowercase so comparison ignores letter casing
        String normalized = candidate.toLowerCase();

        // Load normalized text into StringBuffer and reverse it in-place
        StringBuffer reverser = new StringBuffer(normalized);
        String reversedText = reverser.reverse().toString();

        // Compare original normalized text against the reversed output
        return normalized.equals(reversedText);
    }

    public static void main(String[] args) {
        // Test words covering mixed case, single letter, and non-palindromes
        String[] sampleWords = {"Malayalam", "Level", "Developer", "Radar", "Java"};

        // Evaluate and print result for each test word
        for (String word : sampleWords) {
            boolean result = isPalindromeWord(word);
            System.out.println("\"" + word + "\" -> Palindrome? " + result);
        }
    }
}
