/*
 * Program     : Stream Map Transformation Demonstration
 * Description : Demonstrates the Java Stream API map() operation with method references
 *               and lambdas to convert a list of names to uppercase and measure lengths.
 * Author      : Ashish Srivastava
 * Date        : 21/10/2026
 */
package main.java.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMapDemo {

    public static void main(String[] args) {
        // Initialize a list of lowercase participant names
        List<String> participantNames = Arrays.asList("ashish", "priya", "rohan", "sneha", "vikram", "neha");

        // Transform every string to uppercase using the String::toUpperCase method reference
        List<String> uppercaseNames = participantNames.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        // Transform each string into its character length using String::length
        List<Integer> nameLengths = participantNames.stream()
                .map(String::length)
                .collect(Collectors.toList());

        // Format each name with a greeting prefix using a lambda mapper
        List<String> greetings = participantNames.stream()
                .map(name -> "Hello, " + Character.toUpperCase(name.charAt(0)) + name.substring(1) + "!")
                .collect(Collectors.toList());

        // Print the original and transformed lists
        System.out.println("Original Names  : " + participantNames);
        System.out.println("Uppercase Names : " + uppercaseNames);
        System.out.println("Name Lengths    : " + nameLengths);
        System.out.println("Greetings       : " + greetings);
    }
}
