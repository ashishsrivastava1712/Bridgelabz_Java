/*
 * Program     : Find Pair with Given Sum
 * Description : Checks whether any two distinct elements in an integer array add up to a
 *               specified target sum by storing previously visited values in a HashSet
 *               for O(n) average time lookup.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.challengeproblems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindPairSum {

    // Returns true if two elements in the array sum to targetSum
    public static boolean hasPairWithSum(int[] numbers, int targetSum) {
        Set<Integer> visited = new HashSet<>();

        // For each element, check if its complement has already been seen
        for (int current : numbers) {
            int complement = targetSum - current;
            if (visited.contains(complement)) {
                System.out.println("Matching pair found: (" + complement + ", " + current + ")");
                return true;
            }
            // Record current value for subsequent complement lookups
            visited.add(current);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] data = { 11, 4, 17, 8, 22, 6, 15 };
        int desiredSum = 23;

        // Run pair-sum lookup and report result
        System.out.println("Array      : " + Arrays.toString(data));
        System.out.println("Target Sum : " + desiredSum);
        boolean pairExists = hasPairWithSum(data, desiredSum);
        System.out.println("Pair Exists: " + pairExists);
    }
}
