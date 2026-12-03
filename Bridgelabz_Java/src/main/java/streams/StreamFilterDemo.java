/*
 * Program     : Stream Filter Demonstration
 * Description : Uses the Java Stream API filter() and collect() operations to extract
 *               even integers and numbers above a threshold from a source list cleanly.
 * Author      : Ashish Srivastava
 * Date        : 21/10/2026
 */
package main.java.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamFilterDemo {

    public static void main(String[] args) {
        // Create an immutable source list of sample integers
        List<Integer> numbers = Arrays.asList(11, 24, 37, 42, 55, 68, 73, 80, 91, 100);

        // Stream pipeline: keep only numbers divisible by 2 and gather into a new List
        List<Integer> evenNumbers = numbers.stream()
                .filter(num -> num % 2 == 0)
                .collect(Collectors.toList());

        // Stream pipeline: chain multiple predicates to find even numbers greater than 50
        List<Integer> largeEvenNumbers = numbers.stream()
                .filter(num -> num % 2 == 0)
                .filter(num -> num > 50)
                .collect(Collectors.toList());

        // Display original input alongside both filtered outputs
        System.out.println("Original Numbers         : " + numbers);
        System.out.println("Even Numbers             : " + evenNumbers);
        System.out.println("Even Numbers Above 50    : " + largeEvenNumbers);
    }
}
