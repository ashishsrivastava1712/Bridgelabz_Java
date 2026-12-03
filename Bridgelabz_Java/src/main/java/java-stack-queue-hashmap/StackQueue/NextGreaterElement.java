/*
 * Program     : Next Greater Element Using Monotonic Stack
 * Description : Finds the first strictly larger element to the right of every
 *               entry in an integer array in O(n) time using a decreasing monotonic stack.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NextGreaterElement {

    // Computes the next greater element to the right for each index, or -1 if none exists
    public static int[] computeNextGreater(int[] nums) {
        // Guard against null or empty arrays
        if (nums == null || nums.length == 0) {
            return new int[0];
        }

        int n = nums.length;
        int[] nextGreater = new int[n];
        // Monotonic decreasing stack holding candidate greater values seen to the right
        Deque<Integer> candidates = new ArrayDeque<>();

        // Traverse from rightmost element back to index 0
        for (int i = n - 1; i >= 0; i--) {
            int current = nums[i];

            // Discard candidates that are less than or equal to the current element
            while (!candidates.isEmpty() && candidates.peek() <= current) {
                candidates.pop();
            }

            // Stack top (if present) is the closest strictly greater element on the right
            nextGreater[i] = candidates.isEmpty() ? -1 : candidates.peek();

            // Push current element as a candidate for elements further to the left
            candidates.push(current);
        }

        return nextGreater;
    }

    public static void main(String[] args) {
        // Sample array with peaks, drops, and duplicates
        int[] readings = {6, 8, 0, 1, 3, 2, 9, 4};
        int[] nge = computeNextGreater(readings);

        // Display each element alongside its next greater neighbor
        System.out.println("Input Array          : " + Arrays.toString(readings));
        System.out.println("Next Greater Element : " + Arrays.toString(nge));
    }
}
