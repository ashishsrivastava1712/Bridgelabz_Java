/*
 * Program     : Minimum and Maximum Element Using Linear Search
 * Description : Determines both the smallest and largest integers in an unsorted
 *               array during a single sequential pass with O(1) extra space.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.util.Arrays;

public class MinMaxLinearSearch {

    // Returns a two-element array [smallest, largest] in one linear scan
    public static int[] computeBounds(int[] readings) {
        // Reject null or empty inputs cleanly
        if (readings == null || readings.length == 0) {
            throw new IllegalArgumentException("Input array must contain at least one element.");
        }

        // Seed both minimum and maximum trackers with the first element
        int smallest = readings[0];
        int largest = readings[0];

        // Inspect the remaining entries to tighten both bounds
        for (int i = 1; i < readings.length; i++) {
            int current = readings[i];

            // Update smallest if a lower value is observed
            if (current < smallest) {
                smallest = current;
            }

            // Update largest if a higher value is observed
            if (current > largest) {
                largest = current;
            }
        }

        // Pack the discovered bounds into a result pair
        return new int[]{smallest, largest};
    }

    public static void main(String[] args) {
        // Daily temperature readings (in Celsius) with negative and positive values
        int[] temperatures = {18, -4, 31, 12, 42, -9, 25, 7};

        // Compute the minimum and maximum values in O(n) time
        int[] extremes = computeBounds(temperatures);

        // Display the input dataset and computed extremes
        System.out.println("Temperatures : " + Arrays.toString(temperatures));
        System.out.println("Minimum Value: " + extremes[0]);
        System.out.println("Maximum Value: " + extremes[1]);
    }
}
