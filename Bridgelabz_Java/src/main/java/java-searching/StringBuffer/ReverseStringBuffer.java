/*
 * Program     : Reverse a String Using StringBuffer
 * Description : Reverses an input string in-place using StringBuffer.reverse()
 *               and returns the mirrored character sequence.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuffer;

public class ReverseStringBuffer {

    // Uses StringBuffer's built-in in-place reverse method
    public static String mirrorText(String input) {
        // Handle null or single-character inputs immediately
        if (input == null || input.length() <= 1) {
            return input;
        }

        // Copy characters into StringBuffer and flip them in-place
        StringBuffer buffer = new StringBuffer(input);
        buffer.reverse();

        // Convert the reversed buffer back to a String
        return buffer.toString();
    }

    public static void main(String[] args) {
        // Sample strings to reverse
        String first = "DataStructures";
        String second = "Practice Makes Progress";

        // Display original and reversed strings
        System.out.println("Original 1 : " + first);
        System.out.println("Reversed 1 : " + mirrorText(first));
        System.out.println("Original 2 : " + second);
        System.out.println("Reversed 2 : " + mirrorText(second));
    }
}
