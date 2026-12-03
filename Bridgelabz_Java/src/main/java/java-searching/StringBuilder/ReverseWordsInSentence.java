/*
 * Program     : Reverse Words in a Sentence Using StringBuilder
 * Description : Reverses the ordering of words in a sentence while keeping each
 *               word's internal letters intact and normalizing extra spaces via StringBuilder.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuilder;

public class ReverseWordsInSentence {

    // Splits the trimmed sentence into words and rebuilds them in reverse order
    public static String flipWordOrder(String sentence) {
        // Return empty string for null or blank inputs
        if (sentence == null || sentence.trim().isEmpty()) {
            return "";
        }

        // Split on one or more whitespace characters after trimming edges
        String[] words = sentence.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder();

        // Traverse the word array from last word back to first word
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            // Insert a single space between adjacent words
            if (i > 0) {
                reversed.append(' ');
            }
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        // Sample sentences including extra whitespace
        String sentenceOne = "  Data structures make algorithms efficient  ";
        String sentenceTwo = "Java   is   portable   and   robust";

        // Print original and word-reversed outputs
        System.out.println("Original 1 : \"" + sentenceOne + "\"");
        System.out.println("Reversed 1 : \"" + flipWordOrder(sentenceOne) + "\"");
        System.out.println("Original 2 : \"" + sentenceTwo + "\"");
        System.out.println("Reversed 2 : \"" + flipWordOrder(sentenceTwo) + "\"");
    }
}
