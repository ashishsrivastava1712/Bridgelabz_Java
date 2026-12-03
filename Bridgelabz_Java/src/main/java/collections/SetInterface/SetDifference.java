/*
 * Program     : Set Difference (A - B)
 * Description : Computes the mathematical difference between two user-provided integer sets,
 *               producing a new set with all elements belonging to Set A that are absent in Set B.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.setinterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class SetDifference {

    // Computes A - B without mutating either input set
    public static Set<Integer> computeDifference(Set<Integer> primarySet, Set<Integer> subtractSet) {
        // Copy Set A into a new HashSet so original data stays untouched
        Set<Integer> difference = new HashSet<>(primarySet);
        // Remove all elements that also exist in Set B
        difference.removeAll(subtractSet);
        return difference;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read elements of Set A
        System.out.print("Enter number of elements for Set A: ");
        int sizeA = scanner.nextInt();
        Set<Integer> setA = new HashSet<>();
        System.out.println("Enter " + sizeA + " integers for Set A:");
        for (int i = 0; i < sizeA; i++) {
            setA.add(scanner.nextInt());
        }

        // Read elements of Set B
        System.out.print("Enter number of elements for Set B: ");
        int sizeB = scanner.nextInt();
        Set<Integer> setB = new HashSet<>();
        System.out.println("Enter " + sizeB + " integers for Set B:");
        for (int i = 0; i < sizeB; i++) {
            setB.add(scanner.nextInt());
        }

        // Calculate difference A - B
        Set<Integer> diffSet = computeDifference(setA, setB);

        // Print both original sets and their difference
        System.out.println("Set A       : " + setA);
        System.out.println("Set B       : " + setB);
        System.out.println("Difference (A - B): " + diffSet);

        scanner.close();
    }
}
