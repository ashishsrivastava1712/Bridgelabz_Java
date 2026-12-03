/*
 * Program     : First N Natural Numbers Using Queue
 * Description : Generates the first N natural numbers using a FIFO Queue and dequeues
 *               them sequentially to print the series in ascending order.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.queueinterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FirstNNaturalNumbers {

    // Enqueues integers from 1 up to limit and returns the populated queue
    public static Queue<Integer> buildNaturalNumberQueue(int limit) {
        Queue<Integer> seriesQueue = new LinkedList<>();

        // Insert natural numbers sequentially from 1 to limit
        for (int num = 1; num <= limit; num++) {
            seriesQueue.offer(num);
        }
        return seriesQueue;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for N
        System.out.print("Enter a positive integer N: ");
        int n = scanner.nextInt();

        // Validate that N is positive before building the queue
        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
            scanner.close();
            return;
        }

        // Generate the queue containing 1..N
        Queue<Integer> naturalQueue = buildNaturalNumberQueue(n);

        // Poll elements in FIFO order to print the sequence
        System.out.print("First " + n + " natural numbers: ");
        while (!naturalQueue.isEmpty()) {
            System.out.print(naturalQueue.poll());
            if (!naturalQueue.isEmpty()) {
                System.out.print(" ");
            }
        }
        System.out.println();

        scanner.close();
    }
}
