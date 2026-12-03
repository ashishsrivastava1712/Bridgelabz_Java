/*
 * Program     : Generic Method to Find Maximum in Array
 * Description : Demonstrates bounded generic methods and Java type inference by finding
 *               the largest element and printing arrays of any Comparable reference type.
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.javagenerics;

import java.util.Arrays;

public class GenericMethodDemo {

    // Bounded generic method that locates the maximum value in any Comparable array
    public static <T extends Comparable<T>> T findMaximum(T[] elements) {
        // Validate that the array has at least one element
        if (elements == null || elements.length == 0) {
            throw new IllegalArgumentException("Input array must not be null or empty.");
        }

        // Assume the first element is the largest and scan the remaining items
        T best = elements[0];
        for (int i = 1; i < elements.length; i++) {
            if (elements[i].compareTo(best) > 0) {
                best = elements[i];
            }
        }
        return best;
    }

    // Generic utility method to display an array along with its computed maximum
    public static <T extends Comparable<T>> void printArrayReport(String label, T[] items) {
        T maxElement = findMaximum(items);
        System.out.println(label + " Array : " + Arrays.toString(items));
        System.out.println(label + " Max   : " + maxElement);
        System.out.println();
    }

    public static void main(String[] args) {
        // Compiler automatically infers T = Integer
        Integer[] integerScores = { 34, 78, 12, 95, 61 };
        printArrayReport("Integer", integerScores);

        // Compiler automatically infers T = Double
        Double[] temperatures = { 28.4, 36.9, 31.2, 41.5, 39.0 };
        printArrayReport("Double", temperatures);

        // Compiler automatically infers T = String (lexicographic comparison)
        String[] cities = { "Pune", "Bengaluru", "Jaipur", "Mumbai", "Delhi" };
        printArrayReport("String", cities);

        // Compiler automatically infers T = Character
        Character[] grades = { 'B', 'A', 'D', 'C', 'E' };
        printArrayReport("Character", grades);
    }
}
