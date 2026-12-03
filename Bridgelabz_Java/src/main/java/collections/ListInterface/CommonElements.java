/*
 * Program     : Common Elements Between Two Lists
 * Description : Reads two integer lists from the user and identifies all unique elements
 *               present in both lists using a HashSet for fast lookup while preserving order.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.listinterface;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class CommonElements {

    // Helper method to read an integer list of specified size from user input
    private static List<Integer> readIntegerList(Scanner input, String label) {
        System.out.print("Enter number of elements for " + label + ": ");
        int count = input.nextInt();

        // Populate a fresh ArrayList with the entered numbers
        List<Integer> numbers = new ArrayList<>();
        System.out.println("Enter " + count + " integers for " + label + ":");
        for (int i = 0; i < count; i++) {
            numbers.add(input.nextInt());
        }
        return numbers;
    }

    // Finds unique elements that appear in both input lists
    public static List<Integer> extractSharedElements(List<Integer> firstList, List<Integer> secondList) {
        // Store second list elements in a HashSet for O(1) average lookup
        Set<Integer> lookupSet = new HashSet<>(secondList);
        // Track already-recorded matches to avoid duplicates in the result
        Set<Integer> recorded = new HashSet<>();
        List<Integer> shared = new ArrayList<>();

        // Iterate through the first list to maintain original encounter order
        for (Integer value : firstList) {
            if (lookupSet.contains(value) && recorded.add(value)) {
                shared.add(value);
            }
        }
        return shared;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read both integer lists from the console
        List<Integer> listOne = readIntegerList(scanner, "First List");
        List<Integer> listTwo = readIntegerList(scanner, "Second List");

        // Compute the intersection of the two lists
        List<Integer> common = extractSharedElements(listOne, listTwo);

        // Display the original inputs and resulting common elements
        System.out.println("First List  : " + listOne);
        System.out.println("Second List : " + listTwo);
        if (common.isEmpty()) {
            System.out.println("No common elements found between the two lists.");
        } else {
            System.out.println("Common Elements: " + common);
        }

        scanner.close();
    }
}
