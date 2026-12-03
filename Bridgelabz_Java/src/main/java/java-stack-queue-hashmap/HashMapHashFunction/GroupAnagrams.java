/*
 * Program     : Group Anagrams Using HashMap
 * Description : Clusters words that share identical letter compositions by mapping
 *               each word's alphabetically sorted character signature to a bucket list.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    // Groups input words into lists of mutual anagrams using canonical sorted keys
    public static List<List<String>> clusterAnagrams(String[] words) {
        // Handle null or empty word arrays gracefully
        if (words == null || words.length == 0) {
            return new ArrayList<>();
        }

        // Map canonical sorted signature -> list of original words matching it
        Map<String, List<String>> buckets = new HashMap<>();

        for (String word : words) {
            // Build canonical signature by sorting the characters of the word
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String signature = new String(letters);

            // Create a new bucket if this signature has not been seen yet
            buckets.computeIfAbsent(signature, k -> new ArrayList<>()).add(word);
        }

        // Return all grouped anagram buckets as a list of lists
        return new ArrayList<>(buckets.values());
    }

    public static void main(String[] args) {
        // Sample vocabulary containing several anagram families
        String[] wordList = {"listen", "silent", "enlist", "earth", "heart", "hater", "java", "avaj", "code"};

        // Compute anagram groups
        List<List<String>> groups = clusterAnagrams(wordList);

        // Display input words and resulting clusters
        System.out.println("Input Words : " + Arrays.toString(wordList));
        System.out.println("Anagram Groups:");
        for (List<String> group : groups) {
            System.out.println("  " + group);
        }
    }
}
