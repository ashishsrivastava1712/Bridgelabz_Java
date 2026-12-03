/*
 * Program     : Last Occurrence Using Linear Search
 * Description : Finds the rightmost index of a target integer in an array by
 *               traversing backwards from the final element toward index zero.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.util.Arrays;

public class LastOccurrenceLinearSearch {

    // Traverses from the end of the array to immediately catch the last match
    public static int findRightmostIndex(int[] values, int target) {
        // Return -1 early if the array is null or has no elements
        if (values == null || values.length == 0) {
            return -1;
        }

        // Start from the final valid index and move backward
        for (int idx = values.length - 1; idx >= 0; idx--) {
            // The first match encountered from the right is the last occurrence
            if (values[idx] == target) {
                return idx;
            }
        }

        // Signal absence of the target element
        return -1;
    }

    public static void main(String[] args) {
        // Sample test data containing duplicate numbers
        int[] scores = {55, 72, 68, 72, 91, 72, 84};
        int targetScore = 72;
        int absentScore = 100;

        // Run search for a value occurring multiple times
        int lastPos = findRightmostIndex(scores, targetScore);
        System.out.println("Scores Array : " + Arrays.toString(scores));
        System.out.println("Last index of " + targetScore + " : " + lastPos);

        // Run search for a value missing from the array
        int missingPos = findRightmostIndex(scores, absentScore);
        System.out.println("Last index of " + absentScore + " : " + missingPos);
    }
}
