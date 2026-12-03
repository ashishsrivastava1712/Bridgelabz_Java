/*
 * Program     : Find All Indices of an Element in a List
 * Description : Accepts a list of integers and a search target from the user, then
 *               scans the list sequentially to collect every zero-based index where it occurs.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.listinterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ElementIndices {

    // Scans the given list and gathers all positions matching the target element
    public static List<Integer> locateOccurrences(List<Integer> items, int searchKey) {
        List<Integer> matchedPositions = new ArrayList<>();

        // Check every index from start to end of the list
        for (int index = 0; index < items.size(); index++) {
            if (items.get(index) == searchKey) {
                matchedPositions.add(index);
            }
        }
        return matchedPositions;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the desired size of the list
        System.out.print("Enter total number of elements in the list: ");
        int size = scanner.nextInt();

        // Populate the list with integers provided by the user
        List<Integer> values = new ArrayList<>();
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            values.add(scanner.nextInt());
        }

        // Ask the user which element to locate
        System.out.print("Enter target element to search: ");
        int target = scanner.nextInt();

        // Find all matching indices
        List<Integer> indices = locateOccurrences(values, target);

        // Print the list and the search outcome
        System.out.println("Input List: " + values);
        if (indices.isEmpty()) {
            System.out.println("Element " + target + " was not found in the list.");
        } else {
            System.out.println("Element " + target + " found at index/indices: " + indices);
        }

        scanner.close();
    }
}
