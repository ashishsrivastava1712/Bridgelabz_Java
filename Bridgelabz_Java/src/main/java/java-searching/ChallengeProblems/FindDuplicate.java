/*
 * Program     : Find Duplicate Number in Range 1..n
 * Description : Detects the repeated integer in an array of n + 1 numbers drawn from 1..n
 *               using Floyd's Tortoise and Hare cycle detection algorithm in O(n) time and
 *               O(1) auxiliary space without modifying the input array.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.challengeproblems;

import java.util.Arrays;

public class FindDuplicate {

    // Applies Floyd's cycle detection treating array values as next-index pointers
    public static int detectDuplicate(int[] numbers) {
        // Phase 1: Advance slow by 1 step and fast by 2 steps until they meet inside the cycle
        int slow = numbers[0];
        int fast = numbers[0];

        do {
            slow = numbers[slow];
            fast = numbers[numbers[fast]];
        } while (slow != fast);

        // Phase 2: Reset one pointer to index 0 and move both at equal speed to locate cycle entry
        slow = numbers[0];
        while (slow != fast) {
            slow = numbers[slow];
            fast = numbers[fast];
        }

        // The cycle entry point corresponds to the duplicate value
        return slow;
    }

    public static void main(String[] args) {
        int[] values = { 3, 1, 4, 2, 5, 4 };

        // Display input array and detected duplicate integer
        System.out.println("Input Array      : " + Arrays.toString(values));
        System.out.println("Duplicate Number : " + detectDuplicate(values));
    }
}
