/*
 * Program     : Search Character in a String Using Linear Search
 * Description : Performs a sequential character-by-character scan over a string
 *               to locate the first index of a specified character, returning -1 if absent.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

public class SearchCharacterInString {

    // Scans the given text left to right and returns the first matching index
    public static int locateCharacter(String text, char queryChar) {
        // Handle null or empty text defensively
        if (text == null || text.isEmpty()) {
            return -1;
        }

        // Check every character position sequentially
        for (int index = 0; index < text.length(); index++) {
            // Return immediately once the desired character matches
            if (text.charAt(index) == queryChar) {
                return index;
            }
        }

        // Character was not found anywhere in the string
        return -1;
    }

    public static void main(String[] args) {
        // Sample phrase and target characters to test
        String phrase = "Algorithms and Data Structures";
        char presentChar = 'D';
        char absentChar = 'z';

        // Search for an existing character
        int firstMatch = locateCharacter(phrase, presentChar);
        System.out.println("Input String : \"" + phrase + "\"");
        System.out.println("Character '" + presentChar + "' found at index: " + firstMatch);

        // Search for a character that does not appear in the phrase
        int missingMatch = locateCharacter(phrase, absentChar);
        System.out.println("Character '" + absentChar + "' found at index: " + missingMatch);
    }
}
