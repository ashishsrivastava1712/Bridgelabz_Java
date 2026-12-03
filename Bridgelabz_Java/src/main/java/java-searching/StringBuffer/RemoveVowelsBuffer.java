/*
 * Program     : Remove Vowels Using StringBuffer
 * Description : Filters out all uppercase and lowercase English vowels from an
 *               input string and assembles the remaining characters in a StringBuffer.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuffer;

public class RemoveVowelsBuffer {

    // Checks whether a given character is an English vowel (case-insensitive)
    private static boolean checkVowel(char ch) {
        char lower = Character.toLowerCase(ch);
        return lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u';
    }

    // Builds a new string excluding all vowel characters using StringBuffer
    public static String stripVowels(String sentence) {
        // Return null safely if input is null
        if (sentence == null) {
            return null;
        }

        // Pre-allocate buffer capacity based on input length
        StringBuffer filtered = new StringBuffer(sentence.length());

        // Inspect each character and append only non-vowels
        for (int pos = 0; pos < sentence.length(); pos++) {
            char current = sentence.charAt(pos);
            if (!checkVowel(current)) {
                filtered.append(current);
            }
        }

        // Convert accumulated characters back into a String
        return filtered.toString();
    }

    public static void main(String[] args) {
        // Sample inputs with mixed uppercase and lowercase vowels
        String quote = "Computer Science and Engineering";
        String name = "Ashish Srivastava";

        // Display original and vowel-stripped results
        System.out.println("Original : " + quote);
        System.out.println("Filtered : " + stripVowels(quote));
        System.out.println("Original : " + name);
        System.out.println("Filtered : " + stripVowels(name));
    }
}
