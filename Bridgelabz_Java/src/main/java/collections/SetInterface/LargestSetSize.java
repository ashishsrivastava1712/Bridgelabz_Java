/*
 * Program     : Largest Set Size Among Multiple Sets
 * Description : Accepts multiple sets of integers from the user, stores them in a List
 *               of Sets, and computes the maximum cardinality among all entered sets.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.setinterface;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class LargestSetSize {

    // Finds and returns the highest unique-element count across a list of sets
    public static int computeMaxCardinality(List<Set<Integer>> setCollection) {
        int maxSize = 0;

        // Compare each set's size against the running maximum
        for (Set<Integer> currentSet : setCollection) {
            if (currentSet.size() > maxSize) {
                maxSize = currentSet.size();
            }
        }
        return maxSize;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read how many sets the user wants to compare
        System.out.print("Enter the number of sets: ");
        int numberOfSets = scanner.nextInt();

        List<Set<Integer>> allSets = new ArrayList<>();

        // Read elements for each individual set
        for (int setIndex = 1; setIndex <= numberOfSets; setIndex++) {
            System.out.print("Enter count of elements for Set " + setIndex + ": ");
            int itemCount = scanner.nextInt();

            Set<Integer> current = new HashSet<>();
            System.out.println("Enter " + itemCount + " integers for Set " + setIndex + ":");
            for (int j = 0; j < itemCount; j++) {
                current.add(scanner.nextInt());
            }
            allSets.add(current);
        }

        // Determine the largest unique size across all sets
        int largestSize = computeMaxCardinality(allSets);

        // Display every entered set and the largest set size
        System.out.println("\nSummary of Entered Sets:");
        for (int i = 0; i < allSets.size(); i++) {
            System.out.println("Set " + (i + 1) + " (size " + allSets.get(i).size() + "): " + allSets.get(i));
        }
        System.out.println("Largest Set Size: " + largestSize);

        scanner.close();
    }
}
