/*
 * Program     : Binary Search vs Linear Search Runtime Analysis
 * Description : Benchmarks Linear Search O(n) against Binary Search O(log n) on a large
 *               sorted integer array and prints elapsed execution times in nanoseconds
 *               along with the discovered target index.
 * Author      : Ashish Srivastava
 * Date        : 16/10/2026
 */
package main.java.runtimeanalysisandbigonotation;

public class BinarySearchVsLinearSearch {

    // Scans the array sequentially from index 0 until the key is located
    private static int runLinearScan(int[] sortedData, int key) {
        for (int pos = 0; pos < sortedData.length; pos++) {
            if (sortedData[pos] == key) {
                return pos;
            }
        }
        // Return -1 if the key does not exist in the array
        return -1;
    }

    // Halves the search interval repeatedly to locate the key in logarithmic time
    private static int runBinaryLookup(int[] sortedData, int key) {
        int low = 0;
        int high = sortedData.length - 1;

        while (low <= high) {
            // Avoid overflow while computing the midpoint
            int mid = low + (high - low) / 2;
            if (sortedData[mid] == key) {
                return mid;
            } else if (sortedData[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int totalElements = 1_000_000;
        int[] catalog = new int[totalElements];

        // Build a strictly ascending dataset
        for (int i = 0; i < totalElements; i++) {
            catalog[i] = i + 1;
        }

        // Choose a target near the end to highlight worst-case linear scan behavior
        int searchTarget = 987_654;

        // Measure linear search duration
        long linearStart = System.nanoTime();
        int linearIndex = runLinearScan(catalog, searchTarget);
        long linearElapsed = System.nanoTime() - linearStart;

        // Measure binary search duration
        long binaryStart = System.nanoTime();
        int binaryIndex = runBinaryLookup(catalog, searchTarget);
        long binaryElapsed = System.nanoTime() - binaryStart;

        // Display benchmark comparison results
        System.out.println("=== Search Algorithm Runtime Comparison ===");
        System.out.println("Array Size          : " + totalElements);
        System.out.println("Target Value        : " + searchTarget);
        System.out.println("Linear Search Index : " + linearIndex + " | Time: " + linearElapsed + " ns");
        System.out.println("Binary Search Index : " + binaryIndex + " | Time: " + binaryElapsed + " ns");
    }
}
