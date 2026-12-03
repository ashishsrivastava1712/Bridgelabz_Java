/*
 * Program     : Recursion vs Iteration Factorial Analysis
 * Description : Computes the factorial of a non-negative integer using both recursive and
 *               iterative strategies, comparing execution time and illustrating O(n) call
 *               stack overhead versus O(1) auxiliary space.
 * Author      : Ashish Srivastava
 * Date        : 16/10/2026
 */
package main.java.runtimeanalysisandbigonotation;

public class RecursionVsIterationFactorial {

    // Computes n! using a simple loop with constant O(1) extra memory
    private static long factorialIterative(int number) {
        long product = 1L;
        for (int factor = 2; factor <= number; factor++) {
            product *= factor;
        }
        return product;
    }

    // Computes n! recursively, consuming O(n) stack frames
    private static long factorialRecursive(int number) {
        // Base case stops recursion at 0 or 1
        if (number <= 1) {
            return 1L;
        }
        return number * factorialRecursive(number - 1);
    }

    public static void main(String[] args) {
        int inputValue = 20;

        // Measure iterative factorial runtime
        long iterStart = System.nanoTime();
        long iterResult = factorialIterative(inputValue);
        long iterDuration = System.nanoTime() - iterStart;

        // Measure recursive factorial runtime
        long recStart = System.nanoTime();
        long recResult = factorialRecursive(inputValue);
        long recDuration = System.nanoTime() - recStart;

        // Print results alongside runtime and space complexity notes
        System.out.println("=== Factorial Runtime Comparison (n = " + inputValue + ") ===");
        System.out.println("Iterative Result : " + iterResult + " | Time: " + iterDuration + " ns | Space: O(1)");
        System.out.println("Recursive Result : " + recResult + " | Time: " + recDuration + " ns | Space: O(n)");
    }
}
