/*
 * Program     : Bubble Sort
 * Description : Bubble Sort - Sort Student Marks
 *               Problem Statement:
 *               A school maintains student marks in an array. Implement Bubble Sort to sort the student marks in ascending order.
 *               Hint:
 * Author      : Ashish Srivastava
 * Date        : 14/10/2026
 */
package main.java.sortingalogrithms;

// Defines BubbleSort class logic and operations
public class BubbleSort {

    // Sort student marks using Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        // Iterate through elements to execute core computation
        for (int i = 0; i < n - 1; i++) {
            // Iterate through elements to execute core computation
            for (int j = 0; j < n - i - 1; j++) {
                // Validate condition and branch execution accordingly
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    // Entry point of the program
    public static void main(String[] args) {
        int[] marks = {67, 89, 45, 98, 76};
        System.out.println("Marks before sorting: ");
        printArray(marks);
        bubbleSort(marks);
        System.out.println("Marks after sorting: ");
        printArray(marks);
    }
    // Performs print array logic
    public static void printArray(int[] arr) {
        // Iterate through elements to execute core computation
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }   
    
}
