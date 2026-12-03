/*
 * Program     : Search in a Rotated Sorted Array
 * Description : Searches for a target value in an ascending array of distinct integers that
 *               has been rotated at an unknown pivot by determining which half is sorted
 *               at every step of Binary Search in O(log n) time.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.binarysearch;

import java.util.Arrays;

public class SearchRotatedSortedArray {

    // Returns the index of target inside a rotated sorted array, or -1 if absent
    public static int searchRotated(int[] rotatedNums, int target) {
        int left = 0;
        int right = rotatedNums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Check if the midpoint directly matches the target
            if (rotatedNums[mid] == target) {
                return mid;
            }

            // Identify whether the left half [left..mid] is strictly ordered
            if (rotatedNums[left] <= rotatedNums[mid]) {
                // Check if target falls inside the sorted left portion
                if (target >= rotatedNums[left] && target < rotatedNums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // Otherwise the right half [mid..right] is strictly ordered
                if (target > rotatedNums[mid] && target <= rotatedNums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] shiftedArray = { 45, 58, 72, 90, 6, 14, 23, 31 };
        int[] lookupKeys = { 23, 72, 50 };

        System.out.println("Rotated Array: " + Arrays.toString(shiftedArray));

        // Run searches across both halves and for an absent element
        for (int key : lookupKeys) {
            int pos = searchRotated(shiftedArray, key);
            System.out.println("Key " + key + " -> Found at index: " + pos);
        }
    }
}
