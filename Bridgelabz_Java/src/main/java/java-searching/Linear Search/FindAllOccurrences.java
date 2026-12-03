/*
 * Program     : Find All Occurrences Using Linear Search
 * Description : Scans an unsorted integer array sequentially and collects every
 *               index where a given target value appears into a dynamic list.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllOccurrences {

    // Linearly scans the dataset and records every index matching key
    public static List<Integer> locateAllIndices(int[] dataset, int key) {
        List<Integer> matchedPositions = new ArrayList<>();

        // Guard against null or empty input arrays
        if (dataset == null || dataset.length == 0) {
            return matchedPositions;
        }

        // Examine each slot from left to right
        for (int pos = 0; pos < dataset.length; pos++) {
            // Store the index whenever the current value equals the target key
            if (dataset[pos] == key) {
                matchedPositions.add(pos);
            }
        }

        // Return all discovered indices in ascending order
        return matchedPositions;
    }

    public static void main(String[] args) {
        // Sample inventory IDs with repeated entries
        int[] productCodes = {14, 29, 42, 14, 77, 14, 83, 29};
        int searchCode = 14;
        int missingCode = 95;

        // Find all matching positions for an existing code
        List<Integer> foundPositions = locateAllIndices(productCodes, searchCode);
        System.out.println("Input Array   : " + Arrays.toString(productCodes));
        System.out.println("Target Value  : " + searchCode);
        System.out.println("Found Indices : " + foundPositions);

        // Verify behavior when the requested value does not appear at all
        List<Integer> emptyResult = locateAllIndices(productCodes, missingCode);
        System.out.println("Target Value  : " + missingCode);
        System.out.println("Found Indices : " + (emptyResult.isEmpty() ? "Not present" : emptyResult));
    }
}
