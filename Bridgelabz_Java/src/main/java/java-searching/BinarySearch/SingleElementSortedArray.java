/*
 * Program     : Single Element in a Sorted Array
 * Description : Finds the unique non-duplicated integer in a sorted array where every other
 *               element appears exactly twice, leveraging even/odd index pairing parity in
 *               O(log n) time and O(1) space.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.binarysearch;

import java.util.Arrays;

public class SingleElementSortedArray {

    // Uses index-parity binary search to isolate the lone unpaired element
    public static int findUniqueValue(int[] pairedArray) {
        int low = 0;
        int high = pairedArray.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            // Align mid to an even index so each intact pair starts at mid and ends at mid + 1
            if (mid % 2 == 1) {
                mid--;
            }

            // If the pair starting at mid is intact, the single element lies strictly to the right
            if (pairedArray[mid] == pairedArray[mid + 1]) {
                low = mid + 2;
            } else {
                // Parity is broken at or before mid, so keep mid inside the search window
                high = mid;
            }
        }

        // Loop converges with low == high pointing to the single element
        return pairedArray[low];
    }

    public static void main(String[] args) {
        int[] sampleOne = { 1, 1, 3, 3, 5, 7, 7, 9, 9 };
        int[] sampleTwo = { 10, 12, 12, 15, 15, 18, 18 };

        // Print the unique element discovered for both test arrays
        System.out.println("Array 1: " + Arrays.toString(sampleOne) + " -> Single Element: " + findUniqueValue(sampleOne));
        System.out.println("Array 2: " + Arrays.toString(sampleTwo) + " -> Single Element: " + findUniqueValue(sampleTwo));
    }
}
