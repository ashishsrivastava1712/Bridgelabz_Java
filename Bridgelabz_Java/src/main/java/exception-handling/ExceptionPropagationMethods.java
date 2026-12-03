/*
 * Program     : Exception Propagation Methods
 * Description : Exception Propagation in Methods
 *               Problem Statement:
 *               Create a Java program with three methods:
 *               method1(): Throws an ArithmeticException (10 / 0).
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */
package main.java.exceptionhandling;

// Defines ExceptionPropagationMethods class logic and operations
public class ExceptionPropagationMethods {
    
    // Entry point of the program
    public static void main(String[] args) {
        // Execute protected operations with exception handling
        try {
            method2();
        } catch (ArithmeticException e) {
            System.out.println("Handled exception in main");
        }
    }
    
    // Performs method2 logic
    public static void method2() {
        method1();
    }
    
    // Performs method1 logic
    public static void method1() {
        int result = 10 / 0; //throws an exception
    }
}
