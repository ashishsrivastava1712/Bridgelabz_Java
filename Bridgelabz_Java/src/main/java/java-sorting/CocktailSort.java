/*
 * Program     : Cocktail Shaker Sort
 * Description : Sorts an integer array in ascending order using bidirectional
 *               bubble passes—sweeping large values right and small values left each round.
 * Author      : Ashish Srivastava
 * Date        : 14/10/2026
 */
package main.java.sortingalogrithms;

import java.util.Arrays;

public class CocktailSort {

    // Performs bidirectional bubble sort in-place on the given array
    public static void cocktailShakerSort(int[] values) {
        // Nothing to sort for null or single-element arrays
        if (values == null || values.length <= 1) {
            return;
        }

        int leftBound = 0;
        int rightBound = values.length - 1;
        boolean didSwap = true;

        // Continue alternating sweeps while at least one swap occurs
        while (didSwap) {
            didSwap = false;

            // Forward sweep pushes the largest unsorted element to rightBound
            for (int i = leftBound; i < rightBound; i++) {
                if (values[i] > values[i + 1]) {
                    int temp = values[i];
                    values[i] = values[i + 1];
                    values[i + 1] = temp;
                    didSwap = true;
                }
            }

            // If no swaps happened during the forward sweep, array is already sorted
            if (!didSwap) {
                break;
            }

            // Shrink right boundary since the rightmost item is now in final position
            rightBound--;
            didSwap = false;

            // Backward sweep brings the smallest unsorted element to leftBound
            for (int i = rightBound; i > leftBound; i--) {
                if (values[i - 1] > values[i]) {
                    int temp = values[i - 1];
                    values[i - 1] = values[i];
                    values[i] = temp;
                    didSwap = true;
                }
            }

            // Advance left boundary since the leftmost item is now settled
            leftBound++;
        }
    }

    public static void main(String[] args) {
        // Unsorted sample dataset including small "turtle" values near the end
        int[] numbers = {34, 12, 78, 5, 61, 23, 2, 47};

        System.out.println("Before Cocktail Sort : " + Arrays.toString(numbers));
        cocktailShakerSort(numbers);
        System.out.println("After Cocktail Sort  : " + Arrays.toString(numbers));
    }
}
