/*
 * Program     : Generic Wildcards Demonstration
 * Description : Illustrates upper-bounded (? extends Number), lower-bounded (? super Integer),
 *               and unbounded (?) wildcards following the PECS (Producer Extends, Consumer Super) rule.
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.javagenerics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GenericWildcardDemo {

    // Upper-bounded wildcard: safely reads numeric values from any List of Number subtypes
    public static double computeNumericSum(List<? extends Number> numericList) {
        double total = 0.0;
        for (Number num : numericList) {
            total += num.doubleValue();
        }
        return total;
    }

    // Lower-bounded wildcard: safely writes Integer values into List<Integer>, List<Number>, or List<Object>
    public static void appendSequentialIntegers(List<? super Integer> destination, int start, int count) {
        for (int i = 0; i < count; i++) {
            destination.add(start + i);
        }
    }

    // Unbounded wildcard: reads and prints elements from any generic List regardless of type
    public static void printAnyList(String heading, List<?> items) {
        System.out.println(heading + ": " + items);
    }

    public static void main(String[] args) {
        // Test upper-bounded wildcard with Integer and Double lists
        List<Integer> intValues = Arrays.asList(10, 20, 30, 40);
        List<Double> doubleValues = Arrays.asList(2.5, 3.5, 4.0);

        printAnyList("Integer List", intValues);
        System.out.println("Sum of Integers: " + computeNumericSum(intValues));

        printAnyList("Double List ", doubleValues);
        System.out.println("Sum of Doubles : " + computeNumericSum(doubleValues));

        // Test lower-bounded wildcard with both List<Number> and List<Object>
        List<Number> numberBucket = new ArrayList<>();
        appendSequentialIntegers(numberBucket, 100, 4);
        printAnyList("\nPopulated List<Number>", numberBucket);

        List<Object> objectBucket = new ArrayList<>();
        objectBucket.add("Header");
        appendSequentialIntegers(objectBucket, 1, 3);
        printAnyList("Populated List<Object>", objectBucket);
    }
}
