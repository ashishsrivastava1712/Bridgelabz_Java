/*
 * Program     : Integer Square Root Using Binary Search
 * Description : Computes the floor of the square root of a non-negative integer without
 *               using Math.sqrt() by applying Binary Search over [1, n/2] with 64-bit
 *               multiplication to guard against integer overflow.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.binarysearch;

public class SquareRootBinarySearch {

    // Computes floor(sqrt(value)) in O(log n) time using binary search
    public static int integerSqrt(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Square root is undefined for negative integers: " + value);
        }
        // Handle small trivial inputs directly
        if (value == 0 || value == 1) {
            return value;
        }

        long left = 1;
        long right = value / 2;
        long bestRoot = 1;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            long square = mid * mid;

            if (square == value) {
                // Exact integer square root found
                return (int) mid;
            } else if (square < value) {
                // Record candidate and search higher for a tighter floor
                bestRoot = mid;
                left = mid + 1;
            } else {
                // Square exceeded target; narrow upper bound
                right = mid - 1;
            }
        }
        return (int) bestRoot;
    }

    public static void main(String[] args) {
        int[] inputs = { 0, 1, 16, 28, 81, 150, 2147395599 };

        System.out.println("=== Integer Square Root Results ===");
        // Compute and display floor square roots for perfect and non-perfect squares
        for (int num : inputs) {
            System.out.println("floor(sqrt(" + num + ")) = " + integerSqrt(num));
        }
    }
}
