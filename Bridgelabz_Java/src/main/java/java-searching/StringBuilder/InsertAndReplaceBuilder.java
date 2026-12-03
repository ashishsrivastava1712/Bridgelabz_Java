/*
 * Program     : Insert, Replace, and Delete Operations Using StringBuilder
 * Description : Showcases mutable character sequence operations in StringBuilder
 *               including insert(), replace(), and deleteCharAt() on a sample phrase.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuilder;

public class InsertAndReplaceBuilder {

    // Applies insert, replace, and single-character deletion step by step
    public static String runEditSequence(String initialText) {
        // Initialize mutable StringBuilder from starting text
        StringBuilder editor = new StringBuilder(initialText);
        System.out.println("Start        : " + editor);

        // Insert a descriptive adjective at index 6
        editor.insert(6, "Modern ");
        System.out.println("After insert : " + editor);

        // Locate and replace "Basics" with "Collections"
        int targetPos = editor.indexOf("Basics");
        if (targetPos != -1) {
            editor.replace(targetPos, targetPos + "Basics".length(), "Collections");
        }
        System.out.println("After replace: " + editor);

        // Remove the trailing exclamation mark using deleteCharAt()
        if (editor.length() > 0 && editor.charAt(editor.length() - 1) == '!') {
            editor.deleteCharAt(editor.length() - 1);
        }
        System.out.println("After delete : " + editor);

        return editor.toString();
    }

    public static void main(String[] args) {
        // Base sentence for step-by-step StringBuilder transformations
        String starter = "Learn Java Basics!";
        String finalText = runEditSequence(starter);

        // Display the final resulting string
        System.out.println("Final Output : " + finalText);
    }
}
