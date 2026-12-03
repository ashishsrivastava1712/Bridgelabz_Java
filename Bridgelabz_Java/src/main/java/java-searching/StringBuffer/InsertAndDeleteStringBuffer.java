/*
 * Program     : Insert and Delete Substrings Using StringBuffer
 * Description : Demonstrates in-place text editing with StringBuffer by inserting
 *               a substring at a chosen offset and deleting a specified index range.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuffer;

public class InsertAndDeleteStringBuffer {

    // Applies an insertion followed by a deletion on a copy of the base sentence
    public static String transformSentence(String original, int insertOffset,
                                           String addition, int delStart, int delEnd) {
        // Initialize StringBuffer with the starting text
        StringBuffer editor = new StringBuffer(original);

        // Insert the requested text at the specified character offset
        if (insertOffset >= 0 && insertOffset <= editor.length()) {
            editor.insert(insertOffset, addition);
        }

        // Delete characters in the half-open interval [delStart, delEnd)
        if (delStart >= 0 && delEnd <= editor.length() && delStart < delEnd) {
            editor.delete(delStart, delEnd);
        }

        // Return the edited result as an immutable String
        return editor.toString();
    }

    public static void main(String[] args) {
        // Base message before modification
        String baseMessage = "Learning Java is enjoyable";
        System.out.println("Original String : " + baseMessage);

        // Step 1: Insert "Core " right before "Java" (index 9)
        StringBuffer buffer = new StringBuffer(baseMessage);
        buffer.insert(9, "Core ");
        System.out.println("After Insert    : " + buffer);

        // Step 2: Delete "Core " back out using indices [9, 14)
        buffer.delete(9, 14);
        System.out.println("After Delete    : " + buffer);

        // Step 3: Run combined helper to insert "Modern " and trim trailing word
        String combined = transformSentence("Java makes backend work smooth", 0, "Modern ", 25, 30);
        System.out.println("Combined Result : " + combined);
    }
}
