/*
 * Program     : Word Search
 * Description : You are given an array of sentences (strings). Write a program that performs Linear Search to find the first sentence containing a specific word. If the word is found, return the sentence. If no sentence contains the word, return "Not Found".
 *               Approach:
 *               Iterate through the list of sentences.
 *               For each sentence, check if it contains the specific word.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
// Defines WordSearch class logic and operations
public class WordSearch {
    // Function to find the first sentence containing a specific word
    public static String findFirstSentence(String[] sentences, String word) {
        // Iterate through elements to execute core computation
        for (String sentence : sentences) {
            // Validate condition and branch execution accordingly
            if (sentence.contains(word)) {
                return sentence;
            }
        }
        return "Not Found";
    }
    // Entry point of the program
    public static void main(String[] args) {
        String[] sentences = {"Hello world", "This is a test", "Another sentence", "Java programming is fun"};
        String word = "test";
        String result = findFirstSentence(sentences, word);
        System.out.println(result);
    }
}
