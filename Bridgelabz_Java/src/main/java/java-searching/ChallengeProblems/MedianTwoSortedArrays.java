/*
 * Program     : Median of Two Sorted Arrays
 * Description : Calculates the median of two sorted integer arrays in O(log(min(m, n)))
 *               time by binary searching for a valid left/right partition across the
 *               shorter array so all left-half elements are <= all right-half elements.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.challengeproblems;

import java.util.Arrays;

public class MedianTwoSortedArrays {

    // Computes the exact median of two sorted arrays using partition-based binary search
    public static double computeMedian(int[] first, int[] second) {
        // Ensure binary search always runs over the shorter array
        if (first.length > second.length) {
            return computeMedian(second, first);
        }

        int lenA = first.length;
        int lenB = second.length;
        int leftHalfSize = (lenA + lenB + 1) / 2;

        int low = 0;
        int high = lenA;

        while (low <= high) {
            int splitA = low + (high - low) / 2;
            int splitB = leftHalfSize - splitA;

            // Use sentinel bounds when a split sits at an array edge
            int leftMaxA = (splitA == 0) ? Integer.MIN_VALUE : first[splitA - 1];
            int rightMinA = (splitA == lenA) ? Integer.MAX_VALUE : first[splitA];

            int leftMaxB = (splitB == 0) ? Integer.MIN_VALUE : second[splitB - 1];
            int rightMinB = (splitB == lenB) ? Integer.MAX_VALUE : second[splitB];

            // Valid partition found when both left maxima are <= opposite right minima
            if (leftMaxA <= rightMinB && leftMaxB <= rightMinA) {
                if ((lenA + lenB) % 2 == 0) {
                    int maxLeft = Math.max(leftMaxA, leftMaxB);
                    int minRight = Math.min(rightMinA, rightMinB);
                    return (maxLeft + minRight) / 2.0;
                } else {
                    return Math.max(leftMaxA, leftMaxB);
                }
            } else if (leftMaxA > rightMinB) {
                // Move partition left in the first array
                high = splitA - 1;
            } else {
                // Move partition right in the first array
                low = splitA + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays must be sorted in non-decreasing order.");
    }

    public static void main(String[] args) {
        int[] partOne = { 2, 6, 11, 18 };
        int[] partTwo = { 4, 9, 13, 20, 25 };

        double median = computeMedian(partOne, partTwo);
        System.out.println("First Array  : " + Arrays.toString(partOne));
        System.out.println("Second Array : " + Arrays.toString(partTwo));
        System.out.println("Combined Median: " + median);
    }
}
