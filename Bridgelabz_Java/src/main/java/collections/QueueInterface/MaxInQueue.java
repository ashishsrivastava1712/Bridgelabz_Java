/*
 * Program     : Maximum Element in a Queue
 * Description : Finds the highest integer inside a user-populated Queue without altering
 *               the queue's contents or ordering by rotating elements through one full cycle.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.queueinterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class MaxInQueue {

    // Finds the maximum value in a queue while preserving its exact original order
    public static Integer getPeakElement(Queue<Integer> queue) {
        // Return null when the queue has no elements
        if (queue == null || queue.isEmpty()) {
            return null;
        }

        int peak = Integer.MIN_VALUE;
        int totalItems = queue.size();

        // Poll and immediately re-offer every item so the queue stays unmodified
        for (int i = 0; i < totalItems; i++) {
            int current = queue.poll();
            if (current > peak) {
                peak = current;
            }
            queue.offer(current);
        }

        return peak;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for number of queue items
        System.out.print("Enter number of elements in the queue: ");
        int count = scanner.nextInt();

        // Populate the queue with user-provided integers
        Queue<Integer> valuesQueue = new LinkedList<>();
        System.out.println("Enter " + count + " integers:");
        for (int i = 0; i < count; i++) {
            valuesQueue.offer(scanner.nextInt());
        }

        // Compute the maximum element without altering queue state
        Integer maxVal = getPeakElement(valuesQueue);

        // Display result alongside the preserved queue
        System.out.println("Queue (unchanged): " + valuesQueue);
        if (maxVal == null) {
            System.out.println("The queue is empty; no maximum element exists.");
        } else {
            System.out.println("Maximum Element  : " + maxVal);
        }

        scanner.close();
    }
}
