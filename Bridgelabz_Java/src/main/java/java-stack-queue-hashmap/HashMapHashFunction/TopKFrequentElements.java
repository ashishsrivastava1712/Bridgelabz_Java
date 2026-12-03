/*
 * Program     : Top K Frequent Elements
 * Description : Finds the k most frequently occurring integers in an array using
 *               a frequency HashMap paired with a size-bounded Min-Heap in O(n log k) time.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequentElements {

    // Returns the k elements with the highest occurrence counts in numbers
    public static int[] findTopKFrequent(int[] numbers, int k) {
        // Guard against invalid inputs or non-positive k
        if (numbers == null || numbers.length == 0 || k <= 0) {
            return new int[0];
        }

        // Step 1: Tally occurrences of every distinct integer
        Map<Integer, Integer> freqTable = new HashMap<>();
        for (int num : numbers) {
            freqTable.put(num, freqTable.getOrDefault(num, 0) + 1);
        }

        // Step 2: Maintain a Min-Heap ordered by ascending frequency
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>((a, b) -> Integer.compare(a.getValue(), b.getValue()));

        // Keep heap size capped at k so the least frequent items get evicted
        for (Map.Entry<Integer, Integer> entry : freqTable.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Step 3: Extract remaining top-k keys from highest to lowest frequency
        int resultSize = minHeap.size();
        int[] topK = new int[resultSize];
        for (int i = resultSize - 1; i >= 0; i--) {
            topK[i] = minHeap.poll().getKey();
        }

        return topK;
    }

    public static void main(String[] args) {
        // Sample clickstream IDs with varying repetition counts
        int[] itemIds = {4, 1, 2, 4, 2, 4, 3, 2, 5, 4, 1};
        int k = 2;

        // Compute and display the top k most frequent elements
        int[] leaders = findTopKFrequent(itemIds, k);
        System.out.println("Input Array : " + Arrays.toString(itemIds));
        System.out.println("Top " + k + " Frequent Elements : " + Arrays.toString(leaders));
    }
}
