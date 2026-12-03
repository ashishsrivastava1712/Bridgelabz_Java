/*
 * Program     : Radix Sort (LSD)
 * Description : Sorts an array of non-negative integers in linear time relative
 *               to digit count by applying stable counting sort from least to most significant digit.
 * Author      : Ashish Srivastava
 * Date        : 14/10/2026
 */
package main.java.sortingalogrithms;

import java.util.Arrays;

public class RadixSort {

    // Finds the largest integer in the array to determine the maximum digit count
    private static int findPeak(int[] data) {
        int peak = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] > peak) {
                peak = data[i];
            }
        }
        return peak;
    }

    // Performs a stable counting sort on data using the digit at placeValue (1, 10, 100, ...)
    private static void sortByDigitPlace(int[] data, int placeValue) {
        int n = data.length;
        int[] sortedPass = new int[n];
        int[] digitBucket = new int[10];

        // Count frequency of each decimal digit (0..9) at the current place value
        for (int value : data) {
            int digit = (value / placeValue) % 10;
            digitBucket[digit]++;
        }

        // Convert counts to prefix sums representing ending positions in sortedPass
        for (int d = 1; d < 10; d++) {
            digitBucket[d] += digitBucket[d - 1];
        }

        // Populate sortedPass from right to left to preserve stability across passes
        for (int i = n - 1; i >= 0; i--) {
            int digit = (data[i] / placeValue) % 10;
            int targetPos = digitBucket[digit] - 1;
            sortedPass[targetPos] = data[i];
            digitBucket[digit]--;
        }

        // Copy the pass result back into the main array
        System.arraycopy(sortedPass, 0, data, 0, n);
    }

    // Executes LSD Radix Sort across all decimal digit positions
    public static void radixSort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }

        int maxVal = findPeak(data);

        // Sort digit by digit starting from ones place up to the highest digit
        for (int place = 1; maxVal / place > 0; place *= 10) {
            sortByDigitPlace(data, place);
        }
    }

    public static void main(String[] args) {
        // Sample non-negative integers with varying digit lengths
        int[] invoiceIds = {170, 45, 75, 90, 802, 24, 2, 66, 315};

        System.out.println("Before Radix Sort : " + Arrays.toString(invoiceIds));
        radixSort(invoiceIds);
        System.out.println("After Radix Sort  : " + Arrays.toString(invoiceIds));
    }
}
