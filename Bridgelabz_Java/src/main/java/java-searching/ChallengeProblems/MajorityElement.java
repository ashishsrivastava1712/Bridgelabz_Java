/*
 * Program     : Majority Element (Boyer-Moore Voting Algorithm)
 * Description : Identifies the element that appears strictly more than n / 2 times in an
 *               array using Boyer-Moore candidate selection followed by a verification
 *               pass in O(n) time and O(1) space.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.challengeproblems;

import java.util.Arrays;

public class MajorityElement {

    // Finds the majority element (> n/2 occurrences), or returns -1 if none exists
    public static int locateMajority(int[] ballots) {
        if (ballots == null || ballots.length == 0) {
            return -1;
        }

        // Step 1: Select a majority candidate via Boyer-Moore vote cancellation
        int candidate = ballots[0];
        int voteBalance = 0;

        for (int entry : ballots) {
            if (voteBalance == 0) {
                candidate = entry;
                voteBalance = 1;
            } else if (entry == candidate) {
                voteBalance++;
            } else {
                voteBalance--;
            }
        }

        // Step 2: Confirm that the chosen candidate genuinely occurs more than n / 2 times
        int actualCount = 0;
        for (int entry : ballots) {
            if (entry == candidate) {
                actualCount++;
            }
        }
        return (actualCount > ballots.length / 2) ? candidate : -1;
    }

    public static void main(String[] args) {
        int[] votesWithMajority = { 7, 3, 7, 7, 2, 7, 5, 7, 7 };
        int[] votesWithoutMajority = { 4, 8, 4, 2, 8, 9 };

        // Test both a valid majority case and a no-majority case
        System.out.println("Array 1: " + Arrays.toString(votesWithMajority) + " -> Majority: " + locateMajority(votesWithMajority));
        System.out.println("Array 2: " + Arrays.toString(votesWithoutMajority) + " -> Majority: " + locateMajority(votesWithoutMajority));
    }
}
