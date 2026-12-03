/*
 * Program     : Search Insert Position in Sorted Array
 * Description : Finds the index of a target integer in a sorted array of unique elements,
 *               or returns the exact index where the target should be inserted to maintain
 *               sorted order, running in O(log n) time.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.binarysearch;

import java.util.Arrays;

public class SearchInsertPosition {

    // Uses lower-bound binary search to find the target or its sorted insertion index
    public static int locateInsertIndex(int[] sortedArr, int target) {
        int low = 0;
        int high = sortedArr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sortedArr[mid] == target) {
                // Exact match found at midpoint
                return mid;
            } else if (sortedArr[mid] < target) {
                // Target must be placed strictly to the right of mid
                low = mid + 1;
            } else {
                // Target belongs at or to the left of mid
                high = mid - 1;
            }
        }

        // When the loop ends, low holds the first index where target can be inserted
        return low;
    }

    public static void main(String[] args) {
        int[] orderedList = { 3, 8, 14, 21, 29, 40 };
        int[] testTargets = { 14, 10, 1, 55 };

        System.out.println("Sorted Array: " + Arrays.toString(orderedList));

        // Verify exact match, interior insertion, start insertion, and end insertion
        for (int val : testTargets) {
            int insertIdx = locateInsertIndex(orderedList, val);
            System.out.println("Target " + val + " -> Index / Insert Position: " + insertIdx);
        }
    }
}
