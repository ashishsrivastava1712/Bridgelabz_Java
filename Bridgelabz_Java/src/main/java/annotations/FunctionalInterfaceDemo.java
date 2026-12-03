/*
 * Program     : Functional Interface Annotation Demonstration
 * Description : Declares a @FunctionalInterface with a single abstract arithmetic
 *               method and implements multiple operations using lambda expressions.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

// @FunctionalInterface enforces that this interface defines exactly one abstract method
@FunctionalInterface
interface BinaryOperation {
    int compute(int left, int right);
}

public class FunctionalInterfaceDemo {

    // Helper method that applies a BinaryOperation strategy and prints the outcome
    private static void evaluateAndPrint(String title, int x, int y, BinaryOperation op) {
        int outcome = op.compute(x, y);
        System.out.println(title + " (" + x + ", " + y + ") = " + outcome);
    }

    public static void main(String[] args) {
        // Define lambda implementations for addition, subtraction, and multiplication
        BinaryOperation addition = (a, b) -> a + b;
        BinaryOperation subtraction = (a, b) -> a - b;
        BinaryOperation multiplication = (a, b) -> a * b;

        // Sample operands for demonstrating the lambda expressions
        int firstNum = 18;
        int secondNum = 6;

        // Execute each operation via the functional interface
        evaluateAndPrint("Addition", firstNum, secondNum, addition);
        evaluateAndPrint("Subtraction", firstNum, secondNum, subtraction);
        evaluateAndPrint("Multiplication", firstNum, secondNum, multiplication);
    }
}
