/*
 * Program     : Array vs LinkedList Random Access Benchmark
 * Description : Compares the random-access performance of an ArrayList against a LinkedList
 *               by retrieving elements at multiple indices and measuring elapsed time in
 *               nanoseconds to demonstrate O(1) vs O(n) access complexity.
 * Author      : Ashish Srivastava
 * Date        : 16/10/2026
 */
package main.java.runtimeanalysisandbigonotation;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayVsLinkedListAccess {

    // Populates both list implementations with identical sequential integers
    private static void populateLists(List<Integer> dynamicArray, List<Integer> doublyLinked, int totalItems) {
        for (int idx = 0; idx < totalItems; idx++) {
            dynamicArray.add(idx * 2);
            doublyLinked.add(idx * 2);
        }
    }

    // Measures cumulative time taken to fetch a fixed set of positions from any List
    private static long measureRandomAccessTime(List<Integer> targetList, int[] queryPositions) {
        long startStamp = System.nanoTime();
        long checksum = 0;

        // Access each requested index and accumulate to avoid dead-code elimination
        for (int pos : queryPositions) {
            checksum += targetList.get(pos);
        }

        long elapsedNanos = System.nanoTime() - startStamp;
        // Print checksum quietly only when needed for verification
        if (checksum < 0) {
            System.out.println("Unexpected checksum: " + checksum);
        }
        return elapsedNanos;
    }

    public static void main(String[] args) {
        int datasetSize = 100_000;
        List<Integer> arrayBackedList = new ArrayList<>(datasetSize);
        List<Integer> nodeBackedList = new LinkedList<>();

        // Fill both data structures with the same dataset
        populateLists(arrayBackedList, nodeBackedList, datasetSize);

        // Prepare indices spanning beginning, middle, and near the end
        int[] probeIndices = { 10, 25_000, 50_000, 75_000, 99_990, 49_999, 60_000 };

        // Benchmark ArrayList O(1) direct index lookup
        long arrayDuration = measureRandomAccessTime(arrayBackedList, probeIndices);

        // Benchmark LinkedList O(n) sequential node traversal
        long linkedDuration = measureRandomAccessTime(nodeBackedList, probeIndices);

        // Display benchmark comparison summary
        System.out.println("=== Random Access Performance (Dataset Size: " + datasetSize + ") ===");
        System.out.println("ArrayList  Access Time (ns) : " + arrayDuration);
        System.out.println("LinkedList Access Time (ns) : " + linkedDuration);
        System.out.println("Conclusion: ArrayList supports O(1) index lookup, whereas LinkedList traverses nodes in O(n).");
    }
}
