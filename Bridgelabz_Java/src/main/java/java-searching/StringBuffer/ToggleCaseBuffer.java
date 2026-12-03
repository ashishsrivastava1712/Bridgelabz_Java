/*
 * Program     : Toggle Case of Characters Using StringBuffer
 * Description : Swaps every uppercase letter to lowercase and every lowercase
 *               letter to uppercase in-place using StringBuffer.setCharAt(), keeping symbols intact.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuffer;

public class ToggleCaseBuffer {

    // Flips the letter casing of every alphabetic character in-place
    public static String invertCase(String input) {
        // Return null safely if no string is provided
        if (input == null) {
            return null;
        }

        // Load text into a mutable StringBuffer
        StringBuffer buffer = new StringBuffer(input);

        // Traverse every character index and swap case when alphabetic
        for (int idx = 0; idx < buffer.length(); idx++) {
            char current = buffer.charAt(idx);

            if (Character.isUpperCase(current)) {
                // Convert uppercase letter to lowercase
                buffer.setCharAt(idx, Character.toLowerCase(current));
            } else if (Character.isLowerCase(current)) {
                // Convert lowercase letter to uppercase
                buffer.setCharAt(idx, Character.toUpperCase(current));
            }
            // Digits, spaces, and punctuation remain unchanged
        }

        return buffer.toString();
    }

    public static void main(String[] args) {
        // Sample mixed-case strings including numbers and punctuation
        String message = "Java 25 - StringBuffer Demo!";
        String toggled = invertCase(message);

        // Print original, toggled, and double-toggled verification
        System.out.println("Original       : " + message);
        System.out.println("Toggled Case   : " + toggled);
        System.out.println("Restored Again : " + invertCase(toggled));
    }
}
