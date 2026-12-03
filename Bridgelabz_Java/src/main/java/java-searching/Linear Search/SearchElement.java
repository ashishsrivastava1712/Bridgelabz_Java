/*
 * Program     : Basic Linear Search in an Array
 * Description : Searches an unsorted integer array from index 0 onward to find
 *               the first position of a target element, returning -1 when not found.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.util.Arrays;

public class SearchElement {

    // Performs standard sequential search over an integer array
    public static int linearLookup(int[] items, int target) {
        // Guard against null input references
        if (items == null) {
            return -1;
        }

        // Inspect each element in order until a match is discovered
        for (int idx = 0; idx < items.length; idx++) {
            // Stop immediately upon locating the target value
            if (items[idx] == target) {
                return idx;
            }
        }

        // Indicate that the target is not present in the array
        return -1;
    }

    public static void main(String[] args) {
        // Unsorted sample roll numbers
        int[] rollNumbers = {108, 45, 219, 63, 154, 89, 302};
        int searchKey = 154;
        int unknownKey = 500;

        // Perform lookup for a valid entry
        int foundIndex = linearLookup(rollNumbers, searchKey);
        System.out.println("Roll Numbers : " + Arrays.toString(rollNumbers));
        if (foundIndex != -1) {
            System.out.println("Element " + searchKey + " located at index " + foundIndex);
        } else {
            System.out.println("Element " + searchKey + " not found.");
        }

        // Perform lookup for a non-existent entry
        int missingIndex = linearLookup(rollNumbers, unknownKey);
        System.out.println("Lookup result for " + unknownKey + ": " + missingIndex);
    }
}
