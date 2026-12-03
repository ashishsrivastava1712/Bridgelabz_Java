/*
 * Program     : Check if Two Sets Are Disjoint
 * Description : Reads two integer HashSets from the user and determines whether they
 *               share zero common elements by iterating over the smaller set for efficiency.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.setinterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class DisjointSets {

    // Helper method to read a set of integers from the console
    private static Set<Integer> readIntegerSet(Scanner input, String setName) {
        System.out.print("Enter number of elements for " + setName + ": ");
        int count = input.nextInt();

        Set<Integer> resultSet = new HashSet<>();
        System.out.println("Enter " + count + " integers for " + setName + ":");
        for (int i = 0; i < count; i++) {
            resultSet.add(input.nextInt());
        }
        return resultSet;
    }

    // Returns true if the two sets have no element in common
    public static boolean areSetsDisjoint(Set<Integer> firstSet, Set<Integer> secondSet) {
        // Iterate over the smaller set to minimize lookup operations
        Set<Integer> smaller = firstSet.size() <= secondSet.size() ? firstSet : secondSet;
        Set<Integer> larger = firstSet.size() <= secondSet.size() ? secondSet : firstSet;

        // Immediately return false upon finding any shared element
        for (Integer element : smaller) {
            if (larger.contains(element)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read both sets from user input
        Set<Integer> setA = readIntegerSet(scanner, "Set A");
        Set<Integer> setB = readIntegerSet(scanner, "Set B");

        // Evaluate whether the sets are disjoint
        boolean disjoint = areSetsDisjoint(setA, setB);

        // Print the unique contents of both sets and the verdict
        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);
        if (disjoint) {
            System.out.println("Result: Set A and Set B are DISJOINT (no common elements).");
        } else {
            System.out.println("Result: Set A and Set B are NOT disjoint (they share elements).");
        }

        scanner.close();
    }
}
