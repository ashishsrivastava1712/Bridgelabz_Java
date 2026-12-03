/*
 * Program     : Caesar Cipher Encryption Using StringBuilder
 * Description : Shifts alphabetic characters forward by a normalized key (modulo 26)
 *               while preserving letter case and leaving non-alphabetic symbols intact.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuilder;

public class CaesarCipherBuilder {

    // Shifts each English letter in plainText by offset positions around the alphabet
    public static String applyShift(String plainText, int offset) {
        // Return safely for null inputs
        if (plainText == null) {
            return null;
        }

        // Normalize offset into [0, 25] to support negative or large keys cleanly
        int normalizedShift = ((offset % 26) + 26) % 26;
        StringBuilder encoded = new StringBuilder(plainText.length());

        // Inspect each character and apply modular rotation if alphabetic
        for (int i = 0; i < plainText.length(); i++) {
            char ch = plainText.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                // Rotate uppercase character relative to 'A'
                char shiftedUpper = (char) ('A' + (ch - 'A' + normalizedShift) % 26);
                encoded.append(shiftedUpper);
            } else if (ch >= 'a' && ch <= 'z') {
                // Rotate lowercase character relative to 'a'
                char shiftedLower = (char) ('a' + (ch - 'a' + normalizedShift) % 26);
                encoded.append(shiftedLower);
            } else {
                // Keep digits, spaces, and punctuation unchanged
                encoded.append(ch);
            }
        }

        return encoded.toString();
    }

    public static void main(String[] args) {
        // Sample message and encryption key
        String secretMessage = "Meet Rohan at Gate 4 - XYZ!";
        int shiftKey = 5;

        // Encrypt with +shiftKey and verify decryption with -shiftKey
        String cipherText = applyShift(secretMessage, shiftKey);
        String decryptedText = applyShift(cipherText, -shiftKey);

        System.out.println("Plaintext  : " + secretMessage);
        System.out.println("Shift Key  : " + shiftKey);
        System.out.println("Encrypted  : " + cipherText);
        System.out.println("Decrypted  : " + decryptedText);
    }
}
