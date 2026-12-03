/*
 * Program     : Interleave Two Halves of a Queue
 * Description : Takes an even-sized Queue of integers and interleaves elements from the
 *               first half with elements from the second half (e.g., [1,2,3,4] -> [1,3,2,4]).
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.queueinterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class InterleaveQueue {

    // Rearranges an even-sized queue in-place by alternating first-half and second-half items
    public static void interleaveHalves(Queue<Integer> queue) {
        int halfSize = queue.size() / 2;
        Queue<Integer> firstHalf = new LinkedList<>();

        // Move the first half of the elements into an auxiliary queue
        for (int i = 0; i < halfSize; i++) {
            firstHalf.offer(queue.poll());
        }

        // Alternate pulling from the first half and rotating from the remaining second half
        while (!firstHalf.isEmpty()) {
            queue.offer(firstHalf.poll());
            queue.offer(queue.poll());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read queue length and ensure it is even and positive
        System.out.print("Enter an even number of elements for the queue: ");
        int size = scanner.nextInt();

        if (size <= 0 || size % 2 != 0) {
            System.out.println("Queue size must be a positive even integer.");
            scanner.close();
            return;
        }

        // Enqueue elements provided by the user
        Queue<Integer> dataQueue = new LinkedList<>();
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            dataQueue.offer(scanner.nextInt());
        }

        System.out.println("Original Queue   : " + dataQueue);

        // Interleave both halves of the queue
        interleaveHalves(dataQueue);

        System.out.println("Interleaved Queue: " + dataQueue);

        scanner.close();
    }
}
