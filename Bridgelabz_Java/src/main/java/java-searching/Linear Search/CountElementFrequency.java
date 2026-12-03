/*
 * Program     : Count Element Frequency Using Linear Search
 * Description : Scans an integer array sequentially from start to end using Linear Search
 *               to count how many times a given target value appears, running in O(n)
 *               time and O(1) extra space.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.util.Arrays;

public class CountElementFrequency {

    // Performs a linear scan across the array and returns the frequency of target
    public static int countMatches(int[] items, int target) {
        int frequency = 0;

        // Inspect each element in sequence and increment counter on match
        for (int idx = 0; idx < items.length; idx++) {
            if (items[idx] == target) {
                frequency++;
            }
        }
        return frequency;
    }

    public static void main(String[] args) {
        int[] measurements = { 14, 7, 23, 7, 9, 14, 7, 31, 7 };
        int searchKey = 7;

        // Compute frequency for both an existing element and an absent element
        int hits = countMatches(measurements, searchKey);
        int absentHits = countMatches(measurements, 99);

        System.out.println("Array               : " + Arrays.toString(measurements));
        System.out.println("Frequency of " + searchKey + "      : " + hits);
        System.out.println("Frequency of 99     : " + absentHits);
    }
}
