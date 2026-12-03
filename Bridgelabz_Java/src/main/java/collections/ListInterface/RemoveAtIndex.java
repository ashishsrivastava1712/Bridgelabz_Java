/*
 * Program     : Remove Element at Specific Index
 * Description : Reads a list of elements and a target index from the user, validates
 *               the index bounds, removes the element, and shifts remaining elements left.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.listinterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RemoveAtIndex {

    // Removes the item at the specified index after validating list boundaries
    public static Integer deleteElementAt(List<Integer> items, int position) {
        // Guard against negative or out-of-range indices
        if (position < 0 || position >= items.size()) {
            return null;
        }
        // ArrayList.remove(int) deletes the item and automatically shifts trailing elements left
        return items.remove(position);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read number of elements to populate
        System.out.print("Enter the number of elements: ");
        int total = scanner.nextInt();

        // Store user-supplied integers in an ArrayList
        List<Integer> numberList = new ArrayList<>();
        System.out.println("Enter " + total + " integers:");
        for (int i = 0; i < total; i++) {
            numberList.add(scanner.nextInt());
        }

        System.out.println("Original List: " + numberList);

        // Prompt for the zero-based index to remove
        System.out.print("Enter index of the element to remove (0 to " + (numberList.size() - 1) + "): ");
        int indexToRemove = scanner.nextInt();

        // Perform removal and report status to the user
        Integer removedValue = deleteElementAt(numberList, indexToRemove);
        if (removedValue == null) {
            System.out.println("Invalid index! Removal aborted.");
        } else {
            System.out.println("Removed Element: " + removedValue);
            System.out.println("Updated List   : " + numberList);
        }

        scanner.close();
    }
}
