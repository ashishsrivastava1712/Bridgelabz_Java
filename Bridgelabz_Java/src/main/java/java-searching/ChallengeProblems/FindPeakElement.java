/*
 * Program     : Find Peak Element Using Binary Search
 * Description : Locates the index of any peak element (strictly greater than its immediate
 *               neighbors) in an integer array by following the ascending slope with Binary
 *               Search in O(log n) time.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.challengeproblems;

import java.util.Arrays;

public class FindPeakElement {

    // Finds any peak element index by binary searching along the rising slope
    public static int locatePeakIndex(int[] heights) {
        int left = 0;
        int right = heights.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // If the right neighbor is taller, a peak must exist strictly to the right
            if (heights[mid] < heights[mid + 1]) {
                left = mid + 1;
            } else {
                // Otherwise a peak exists at mid or somewhere on the left side
                right = mid;
            }
        }
        // When left == right, the converged index is guaranteed to be a local peak
        return left;
    }

    public static void main(String[] args) {
        int[] terrain = { 1, 4, 7, 12, 9, 5, 8, 3 };
        int peakIdx = locatePeakIndex(terrain);

        // Print the discovered peak index and its corresponding elevation
        System.out.println("Array      : " + Arrays.toString(terrain));
        System.out.println("Peak Index : " + peakIdx + " (Value: " + terrain[peakIdx] + ")");
    }
}
