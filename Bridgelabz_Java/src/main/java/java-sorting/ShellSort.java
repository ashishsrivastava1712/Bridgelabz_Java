/*
 * Program     : Shell Sort
 * Description : Generalizes insertion sort by comparing and shifting elements
 *               separated by a shrinking gap sequence until gap reaches 1.
 * Author      : Ashish Srivastava
 * Date        : 14/10/2026
 */
package main.java.sortingalogrithms;

import java.util.Arrays;

public class ShellSort {

    // Sorts the integer array in-place using halving gap intervals
    public static void sortWithGaps(int[] items) {
        // Guard against null or trivially sorted arrays
        if (items == null || items.length <= 1) {
            return;
        }

        int n = items.length;

        // Start with a wide gap and halve it each iteration until gap becomes 1
        for (int gap = n / 2; gap > 0; gap /= 2) {
            // Perform gapped insertion sort for elements starting at index gap
            for (int right = gap; right < n; right++) {
                int candidate = items[right];
                int slot = right;

                // Shift larger earlier gap-separated elements forward
                while (slot >= gap && items[slot - gap] > candidate) {
                    items[slot] = items[slot - gap];
                    slot -= gap;
                }

                // Place the candidate element into its correct gapped position
                items[slot] = candidate;
            }
        }
    }

    public static void main(String[] args) {
        // Unsorted sample integer values
        int[] measurements = {64, 19, 82, 7, 45, 33, 12, 91, 28};

        System.out.println("Before Shell Sort : " + Arrays.toString(measurements));
        sortWithGaps(measurements);
        System.out.println("After Shell Sort  : " + Arrays.toString(measurements));
    }
}
