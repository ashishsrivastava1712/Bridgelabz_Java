/*
 * Program     : Count Occurrences in a Sorted Array
 * Description : Finds how many times a given target integer appears in a sorted array by
 *               running two binary searches to locate the leftmost and rightmost positions
 *               of the target in O(log n) time.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.binarysearch;

import java.util.Arrays;

public class CountOccurrences {

    // Locates either the first (leftmost) or last (rightmost) index of key using binary search
    private static int findBoundaryIndex(int[] sortedNums, int key, boolean searchFirst) {
        int low = 0;
        int high = sortedNums.length - 1;
        int matchedIndex = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sortedNums[mid] == key) {
                matchedIndex = mid;
                // Narrow search toward the requested boundary
                if (searchFirst) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else if (sortedNums[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return matchedIndex;
    }

    // Computes total frequency of target using first and last boundary indices
    public static int countTargetFrequency(int[] sortedNums, int key) {
        int firstPos = findBoundaryIndex(sortedNums, key, true);
        // If the target never appears, frequency is immediately zero
        if (firstPos == -1) {
            return 0;
        }
        int lastPos = findBoundaryIndex(sortedNums, key, false);
        return (lastPos - firstPos) + 1;
    }

    public static void main(String[] args) {
        int[] readings = { 2, 4, 4, 4, 7, 9, 9, 12, 15 };
        int targetValue = 4;

        // Calculate occurrence count for an existing value and a missing value
        int countFound = countTargetFrequency(readings, targetValue);
        int countMissing = countTargetFrequency(readings, 10);

        System.out.println("Sorted Array : " + Arrays.toString(readings));
        System.out.println("Occurrences of " + targetValue + " : " + countFound);
        System.out.println("Occurrences of 10 : " + countMissing);
    }
}
