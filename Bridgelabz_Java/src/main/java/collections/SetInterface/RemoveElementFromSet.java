/*
 * Program     : Remove Element from a Set
 * Description : Populates a HashSet with user-entered integers and removes a target
 *               element if present, reporting whether the removal succeeded.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.setinterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveElementFromSet {

    // Attempts to delete the specified target from the set and returns true if removed
    public static boolean deleteFromSet(Set<Integer> numberSet, int target) {
        // HashSet stores unique elements, so remove() eliminates the entry in O(1) average time
        return numberSet.remove(target);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt for how many elements to add to the set
        System.out.print("Enter number of elements to insert into the set: ");
        int total = scanner.nextInt();

        // Populate HashSet with user inputs (duplicates are ignored automatically)
        Set<Integer> uniqueNumbers = new HashSet<>();
        System.out.println("Enter " + total + " integers:");
        for (int i = 0; i < total; i++) {
            uniqueNumbers.add(scanner.nextInt());
        }

        System.out.println("Original Set: " + uniqueNumbers);

        // Prompt for the element to delete
        System.out.print("Enter element to remove from the set: ");
        int elementToRemove = scanner.nextInt();

        // Remove the element and display feedback
        boolean wasRemoved = deleteFromSet(uniqueNumbers, elementToRemove);
        if (wasRemoved) {
            System.out.println("Element " + elementToRemove + " was successfully removed.");
        } else {
            System.out.println("Element " + elementToRemove + " was not present in the set.");
        }

        // Display final set state
        System.out.println("Updated Set : " + uniqueNumbers);

        scanner.close();
    }
}
