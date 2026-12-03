/*
 * Program     : SafeVarargs Annotation Demonstration
 * Description : Shows how @SafeVarargs suppresses unchecked heap-pollution warnings
 *               on a generic varargs utility method that only reads its arguments safely.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.util.Arrays;
import java.util.List;

public class SafeVarargsDemo {

    // Marks this static generic varargs method as safe against heap pollution
    @SafeVarargs
    public static <T> void displayGroupedItems(List<T>... itemGroups) {
        int groupIndex = 1;

        // Read elements sequentially without storing unsafe types into the varargs array
        for (List<T> group : itemGroups) {
            System.out.println("Group " + groupIndex + ": " + group);
            groupIndex++;
        }
    }

    public static void main(String[] args) {
        // Create sample lists of student names for demonstration
        List<String> batchOne = Arrays.asList("Ashish", "Rohan", "Sneha");
        List<String> batchTwo = Arrays.asList("Vikram", "Ananya", "Kabir");

        // Invoke the @SafeVarargs method with parameterized List arguments
        System.out.println("Printing student batches safely:");
        displayGroupedItems(batchOne, batchTwo);

        // Demonstrate the same generic method with Integer lists
        List<Integer> scoresA = Arrays.asList(88, 92, 95);
        List<Integer> scoresB = Arrays.asList(79, 84, 91);

        System.out.println("Printing score groups safely:");
        displayGroupedItems(scoresA, scoresB);
    }
}
