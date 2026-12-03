/*
 * Program     : Find Keys by Value in a Map
 * Description : Reads key-value entries into a HashMap<String, Integer> and finds every
 *               key whose mapped value equals a user-specified target integer.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.mapinterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class KeyByValue {

    // Iterates through map entries and collects all keys matching the target value
    public static List<String> lookupKeysForValue(Map<String, Integer> dataMap, int desiredValue) {
        List<String> matchingKeys = new ArrayList<>();

        // Inspect each key-value pair via entrySet for optimal map traversal
        for (Map.Entry<String, Integer> pair : dataMap.entrySet()) {
            if (pair.getValue() != null && pair.getValue() == desiredValue) {
                matchingKeys.add(pair.getKey());
            }
        }
        return matchingKeys;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read number of entries to store in the map
        System.out.print("Enter number of key-value pairs: ");
        int pairCount = scanner.nextInt();

        // Populate HashMap with string keys and integer values
        Map<String, Integer> scoreMap = new HashMap<>();
        System.out.println("Enter each key (single word) followed by its integer value:");
        for (int i = 0; i < pairCount; i++) {
            String key = scanner.next();
            int value = scanner.nextInt();
            scoreMap.put(key, value);
        }

        // Read the target value to reverse-lookup
        System.out.print("Enter target value to search keys for: ");
        int targetValue = scanner.nextInt();

        // Retrieve all matching keys
        List<String> foundKeys = lookupKeysForValue(scoreMap, targetValue);

        // Print map contents and reverse-lookup result
        System.out.println("Map Entries: " + scoreMap);
        if (foundKeys.isEmpty()) {
            System.out.println("No keys found with value " + targetValue + ".");
        } else {
            System.out.println("Keys with value " + targetValue + ": " + foundKeys);
        }

        scanner.close();
    }
}
