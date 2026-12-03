/*
 * Program     : Try With Resources
 * Description : try-with-resources (Auto-closing Resources)
 *               Problem Statement:
 *               Write a Java program that reads the first line of a file named "info.txt" using BufferedReader.
 *               Use try-with-resources to ensure the file is automatically closed after reading.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */
package main.java.exceptionhandling;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// Defines TryWithResources class logic and operations
public class TryWithResources {
    // Entry point of the program
    public static void main(String[] args) {
        // Execute protected operations with exception handling
        try (BufferedReader reader = new BufferedReader(new FileReader("info.txt"))) {
            String line = reader.readLine();
            System.out.println("First line: " + line); //printing the first line
        } catch (IOException e) {
            System.out.println("Error reading file"); //printing the error message
        }
    }
}
