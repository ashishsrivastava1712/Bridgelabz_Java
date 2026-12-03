/*
 * Program     : First Non-Repeating Element in an Array
 * Description : Identifies the earliest integer in an array whose total frequency is 1 by
 *               tallying occurrences in a LinkedHashMap to preserve insertion order in
 *               O(n) time and O(n) space.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.challengeproblems;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeating {

    // Returns the first element appearing exactly once, or null if every element repeats
    public static Integer findFirstUnique(int[] items) {
        // LinkedHashMap keeps keys in the order they were first encountered
        Map<Integer, Integer> frequencyMap = new LinkedHashMap<>();

        // Pass 1: Build frequency counts for all elements
        for (int num : items) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Pass 2: Return the first key with count equal to 1
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static void main(String[] args) {
        int[] sequence = { 9, 4, 9, 6, 7, 4, 5, 6 };
        Integer uniqueVal = findFirstUnique(sequence);

        // Report the discovered first non-repeating integer
        System.out.println("Input Array                 : " + Arrays.toString(sequence));
        System.out.println("First Non-Repeating Element : " + (uniqueVal != null ? uniqueVal : "None"));
    }
}
