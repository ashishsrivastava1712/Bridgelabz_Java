/*
 * Program     : Floor and Ceil in a Sorted Array
 * Description : Uses Binary Search to determine the floor (greatest element <= target) and
 *               the ceiling (smallest element >= target) in a sorted integer array,
 *               returning -1 when either bound does not exist.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.binarysearch;

import java.util.Arrays;

public class FloorAndCeil {

    // Finds the largest element that is less than or equal to target
    public static int computeFloor(int[] sortedValues, int target) {
        int left = 0;
        int right = sortedValues.length - 1;
        int floorCandidate = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (sortedValues[mid] <= target) {
                // Record valid floor and try to find a closer larger value on the right
                floorCandidate = sortedValues[mid];
                left = mid + 1;
            } else {
                // Discard right half because elements exceed target
                right = mid - 1;
            }
        }
        return floorCandidate;
    }

    // Finds the smallest element that is greater than or equal to target
    public static int computeCeil(int[] sortedValues, int target) {
        int left = 0;
        int right = sortedValues.length - 1;
        int ceilCandidate = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (sortedValues[mid] >= target) {
                // Record valid ceil and search left for a potentially smaller match
                ceilCandidate = sortedValues[mid];
                right = mid - 1;
            } else {
                // Discard left half because elements are smaller than target
                left = mid + 1;
            }
        }
        return ceilCandidate;
    }

    public static void main(String[] args) {
        int[] milestones = { 5, 12, 18, 25, 34, 47, 60 };
        int[] queries = { 20, 5, 2, 75 };

        System.out.println("Sorted Array: " + Arrays.toString(milestones));

        // Evaluate floor and ceil for multiple boundary and interior test queries
        for (int query : queries) {
            int floorVal = computeFloor(milestones, query);
            int ceilVal = computeCeil(milestones, query);
            System.out.println("Target = " + query + " -> Floor: " + floorVal + ", Ceil: " + ceilVal);
        }
    }
}
