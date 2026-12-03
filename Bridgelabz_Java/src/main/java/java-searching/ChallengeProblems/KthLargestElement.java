/*
 * Program     : Kth Largest Element Using Min-Heap
 * Description : Finds the kth largest integer in an unsorted array by maintaining a bounded
 *               min-heap (PriorityQueue) of size k, achieving O(n log k) time complexity
 *               and O(k) auxiliary space.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.challengeproblems;

import java.util.Arrays;
import java.util.PriorityQueue;

public class KthLargestElement {

    // Maintains the k largest values seen so far in a min-heap whose root is the kth largest
    public static int findKthLargest(int[] values, int k) {
        if (values == null || k < 1 || k > values.length) {
            throw new IllegalArgumentException("Invalid value of k: " + k);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k + 1);

        // Stream elements through the heap while capping its size at k
        for (int val : values) {
            minHeap.offer(val);
            // Evict the smallest element whenever the heap grows past k entries
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // The minimum of the top k elements is the kth largest overall
        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] scores = { 18, 42, 7, 91, 35, 64, 29, 77 };
        int k = 3;

        int kthValue = findKthLargest(scores, k);
        System.out.println("Scores Array        : " + Arrays.toString(scores));
        System.out.println(k + "rd Largest Element : " + kthValue);
    }
}
