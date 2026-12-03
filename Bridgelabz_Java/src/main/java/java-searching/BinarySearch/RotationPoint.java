/*
 * Program     : Rotation Point
 * Description : You are given a rotated sorted array. Write a program that performs Binary Search to find the index of the smallest element in the array (the rotation point).
 *               Approach:
 *               Initialize left as 0 and right as n - 1.
 *               Perform a binary search:
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.binarysearch;

public class RotationPoint {

    // Function to find the index of the smallest element
    public static int findRotationPoint(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) { // loop to find the rotation point
            int mid = left + (right - left) / 2; // mid element

            if (arr[mid] > arr[right]) { // if mid element is greater than the last element
                left = mid + 1; // then smallest element is in the right half
            } else { // if mid element is less than the last element
                right = mid;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int index = findRotationPoint(arr);
        System.out.println("Index of smallest element: " + index);
        System.out.println("Smallest element: " + arr[index]);
    }
}
