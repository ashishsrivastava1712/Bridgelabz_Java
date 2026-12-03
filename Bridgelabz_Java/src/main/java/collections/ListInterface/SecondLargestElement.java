/*
 * Program     : Second Largest Element in a List
 * Description : Finds the second largest distinct integer in a user-provided list in a
 *               single O(n) pass without sorting the list.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.listinterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SecondLargestElement {

    // Determines the second largest distinct value using two tracking variables
    public static Integer findSecondHighest(List<Integer> numbers) {
        // Need at least two elements to have a second largest value
        if (numbers == null || numbers.size() < 2) {
            return null;
        }

        Integer largest = null;
        Integer secondLargest = null;

        // Traverse the list once and update both trackers appropriately
        for (int current : numbers) {
            if (largest == null || current > largest) {
                // Demote previous largest before assigning the new peak
                secondLargest = largest;
                largest = current;
            } else if (current < largest && (secondLargest == null || current > secondLargest)) {
                // Update secondLargest only for values strictly smaller than largest
                secondLargest = current;
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user for list size and elements
        System.out.print("Enter number of elements in the list: ");
        int count = scanner.nextInt();

        List<Integer> values = new ArrayList<>();
        System.out.println("Enter " + count + " integers:");
        for (int i = 0; i < count; i++) {
            values.add(scanner.nextInt());
        }

        // Compute the second largest distinct element
        Integer result = findSecondHighest(values);

        // Display input list and result
        System.out.println("Input List: " + values);
        if (result == null) {
            System.out.println("Second largest distinct element does not exist.");
        } else {
            System.out.println("Second Largest Element: " + result);
        }

        scanner.close();
    }
}
