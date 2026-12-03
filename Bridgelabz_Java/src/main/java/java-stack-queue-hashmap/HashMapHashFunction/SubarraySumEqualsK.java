/*
 * Program     : Count Subarrays with Sum Equal to K
 * Description : Counts all contiguous subarrays summing to target k (supporting
 *               negative values) in O(n) time using running prefix sums and a HashMap.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {

    // Counts contiguous subarrays whose elements sum exactly to targetSum
    public static int countMatchingSubarrays(int[] values, int targetSum) {
        // Return 0 immediately for null or empty arrays
        if (values == null || values.length == 0) {
            return 0;
        }

        // Map stores prefixSum -> number of times that prefix sum has appeared
        Map<Integer, Integer> prefixCounts = new HashMap<>();
        // Seed prefix sum 0 once to count subarrays starting directly at index 0
        prefixCounts.put(0, 1);

        int runningSum = 0;
        int totalSubarrays = 0;

        // Sweep through the array updating running prefix sums
        for (int num : values) {
            runningSum += num;

            // Any earlier prefix equal to (runningSum - targetSum) forms a valid subarray ending here
            int neededPrefix = runningSum - targetSum;
            if (prefixCounts.containsKey(neededPrefix)) {
                totalSubarrays += prefixCounts.get(neededPrefix);
            }

            // Record the current prefix sum occurrence
            prefixCounts.put(runningSum, prefixCounts.getOrDefault(runningSum, 0) + 1);
        }

        return totalSubarrays;
    }

    public static void main(String[] args) {
        // Test Case 1: Array containing positive, negative, and zero entries
        int[] dataA = {3, 4, -7, 1, 3, 3, 1, -4};
        int targetA = 7;
        System.out.println("Array A : " + Arrays.toString(dataA) + ", k = " + targetA);
        System.out.println("Matching Subarrays : " + countMatchingSubarrays(dataA, targetA));

        // Test Case 2: Classic overlapping prefix example
        int[] dataB = {1, 2, 3, -2, 5};
        int targetB = 3;
        System.out.println("Array B : " + Arrays.toString(dataB) + ", k = " + targetB);
        System.out.println("Matching Subarrays : " + countMatchingSubarrays(dataB, targetB));
    }
}
