/*
 * Program     : Queue Palindrome Checker
 * Description : Verifies whether the sequence of integers stored in a Queue reads the
 *               same forward and backward using a Stack for reverse comparison while
 *               preserving the original queue.
 * Author      : Ashish Srivastava
 * Date        : 18/10/2026
 */
package main.java.collections.queueinterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class QueuePalindrome {

    // Checks palindrome symmetry by comparing queue order against stack (reversed) order
    public static boolean checkSymmetricQueue(Queue<Integer> queue) {
        Stack<Integer> reverseStack = new Stack<>();
        int length = queue.size();

        // First rotation: push every element onto the stack while restoring the queue
        for (int i = 0; i < length; i++) {
            int item = queue.poll();
            reverseStack.push(item);
            queue.offer(item);
        }

        // Second rotation: compare front-to-back elements with stack top (back-to-front)
        boolean palindrome = true;
        for (int i = 0; i < length; i++) {
            int frontItem = queue.poll();
            int backItem = reverseStack.pop();
            if (frontItem != backItem) {
                palindrome = false;
            }
            // Re-enqueue unconditionally so original queue stays intact
            queue.offer(frontItem);
        }

        return palindrome;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read number of integers to enqueue
        System.out.print("Enter number of elements in the queue: ");
        int count = scanner.nextInt();

        // Populate queue from standard input
        Queue<Integer> numberQueue = new LinkedList<>();
        System.out.println("Enter " + count + " integers:");
        for (int i = 0; i < count; i++) {
            numberQueue.offer(scanner.nextInt());
        }

        // Evaluate whether the queue forms a palindrome
        boolean isPal = checkSymmetricQueue(numberQueue);

        // Display queue and verification outcome
        System.out.println("Queue: " + numberQueue);
        if (isPal) {
            System.out.println("Result: The queue IS a palindrome.");
        } else {
            System.out.println("Result: The queue is NOT a palindrome.");
        }

        scanner.close();
    }
}
