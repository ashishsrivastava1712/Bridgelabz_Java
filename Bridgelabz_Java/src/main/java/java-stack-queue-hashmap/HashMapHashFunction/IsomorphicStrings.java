/*
 * Program     : Isomorphic Strings Checker
 * Description : Determines whether two strings have a consistent one-to-one
 *               bijective character mapping using two HashMaps in O(n) linear time.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.HashMap;
import java.util.Map;

public class IsomorphicStrings {

    // Verifies that characters in first and second form a strict bijection
    public static boolean areIsomorphic(String first, String second) {
        // Strings must be non-null and identical in length to be isomorphic
        if (first == null || second == null || first.length() != second.length()) {
            return false;
        }

        // Maintain forward and reverse maps to prevent many-to-one collisions
        Map<Character, Character> forwardMap = new HashMap<>();
        Map<Character, Character> reverseMap = new HashMap<>();

        // Validate mapping consistency at every index
        for (int i = 0; i < first.length(); i++) {
            char chA = first.charAt(i);
            char chB = second.charAt(i);

            // Check existing forward mapping first[i] -> second[i]
            if (forwardMap.containsKey(chA)) {
                if (forwardMap.get(chA) != chB) {
                    return false;
                }
            } else {
                forwardMap.put(chA, chB);
            }

            // Check existing reverse mapping second[i] -> first[i]
            if (reverseMap.containsKey(chB)) {
                if (reverseMap.get(chB) != chA) {
                    return false;
                }
            } else {
                reverseMap.put(chB, chA);
            }
        }

        // All character positions satisfy bijective mapping rules
        return true;
    }

    public static void main(String[] args) {
        // Pairs testing valid bijections and mapping conflicts
        String[][] pairs = {
            {"paper", "title"},
            {"egg", "add"},
            {"foo", "bar"},
            {"ab", "aa"}
        };

        // Evaluate and print results for each pair
        for (String[] pair : pairs) {
            boolean result = areIsomorphic(pair[0], pair[1]);
            System.out.println("\"" + pair[0] + "\" & \"" + pair[1] + "\" -> Isomorphic? " + result);
        }
    }
}
