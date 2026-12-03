/*
 * Program     : Second Largest Element Using Linear Search
 * Description : Finds the second largest distinct value in an unsorted array in
 *               a single O(n) pass without sorting, returning Integer.MIN_VALUE if absent.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.util.Arrays;

public class SecondLargestElement {

    // Tracks the highest and second-highest distinct elements in one scan
    public static int findRunnerUp(int[] numbers) {
        // At least two elements are needed for a second largest value to exist
        if (numbers == null || numbers.length < 2) {
            return Integer.MIN_VALUE;
        }

        // Initialize top two trackers to the smallest possible integer
        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        // Evaluate each element once
        for (int value : numbers) {
            if (value > highest) {
                // Demote previous highest before assigning the new peak
                secondHighest = highest;
                highest = value;
            } else if (value > secondHighest && value != highest) {
                // Update runner-up only when strictly smaller than highest
                secondHighest = value;
            }
        }

        // Return runner-up (remains Integer.MIN_VALUE if all elements are identical)
        return secondHighest;
    }

    public static void main(String[] args) {
        // Case 1: Array with distinct and repeated maximum values
        int[] sampleA = {41, 88, 19, 88, 73, 52, 64};
        int runnerUpA = findRunnerUp(sampleA);
        System.out.println("Array A        : " + Arrays.toString(sampleA));
        System.out.println("Second Largest : " + runnerUpA);

        // Case 2: Array where every entry is identical
        int[] sampleB = {15, 15, 15, 15};
        int runnerUpB = findRunnerUp(sampleB);
        System.out.println("Array B        : " + Arrays.toString(sampleB));
        System.out.println("Second Largest : " + (runnerUpB == Integer.MIN_VALUE ? "Does not exist" : runnerUpB));
    }
}
