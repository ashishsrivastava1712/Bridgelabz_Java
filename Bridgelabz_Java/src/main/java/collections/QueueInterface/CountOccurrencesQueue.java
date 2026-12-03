/*
 * Program     : Count Occurrences of an Element in a Queue
 * Description : Enqueues integers provided by the user into a LinkedList-backed Queue and
 *               counts how many times a given target appears while keeping the queue intact.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.queueinterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CountOccurrencesQueue {

    // Counts matches by rotating each element out and back into the queue once
    public static int countTargetFrequency(Queue<Integer> queue, int target) {
        int frequency = 0;
        int totalElements = queue.size();

        // Dequeue and re-enqueue every item so original order is completely preserved
        for (int step = 0; step < totalElements; step++) {
            int current = queue.poll();
            if (current == target) {
                frequency++;
            }
            queue.offer(current);
        }
        return frequency;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the queue size from the user
        System.out.print("Enter number of elements in the queue: ");
        int size = scanner.nextInt();

        // Fill a LinkedList queue with user inputs
        Queue<Integer> numberQueue = new LinkedList<>();
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            numberQueue.offer(scanner.nextInt());
        }

        // Read the element whose occurrences should be counted
        System.out.print("Enter element to count: ");
        int target = scanner.nextInt();

        // Calculate occurrences while keeping the queue unchanged
        int occurrences = countTargetFrequency(numberQueue, target);

        // Display the preserved queue and final count
        System.out.println("Queue Contents: " + numberQueue);
        System.out.println("Occurrences of " + target + ": " + occurrences);

        scanner.close();
    }
}
