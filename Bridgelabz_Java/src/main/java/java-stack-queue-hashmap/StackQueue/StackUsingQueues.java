/*
 * Program     : Implement Stack Using Two Queues
 * Description : Simulates Last-In-First-Out (LIFO) stack behavior using two FIFO
 *               queues by reordering elements during push so pop and top run in O(1).
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class StackUsingQueues {

    // Primary queue always holds the most recently pushed item at its front
    private Queue<Integer> primaryQueue;
    // Staging queue is used temporarily to place newly pushed items ahead of older ones
    private Queue<Integer> stagingQueue;

    // Initializes both underlying FIFO queues
    public StackUsingQueues() {
        this.primaryQueue = new LinkedList<>();
        this.stagingQueue = new LinkedList<>();
    }

    // Pushes element onto stack top in O(n) by rotating existing elements behind it
    public void push(int item) {
        // Step 1: Enqueue the new element into the empty staging queue
        stagingQueue.offer(item);

        // Step 2: Transfer all previously stored elements behind the new element
        while (!primaryQueue.isEmpty()) {
            stagingQueue.offer(primaryQueue.poll());
        }

        // Step 3: Swap queue references so primaryQueue holds the updated LIFO order
        Queue<Integer> temp = primaryQueue;
        primaryQueue = stagingQueue;
        stagingQueue = temp;
    }

    // Removes and returns the top element of the stack in O(1)
    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot pop from an empty stack.");
        }
        return primaryQueue.poll();
    }

    // Returns the top element without removing it in O(1)
    public int top() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty.");
        }
        return primaryQueue.peek();
    }

    // Checks whether the stack currently contains zero elements
    public boolean isEmpty() {
        return primaryQueue.isEmpty();
    }

    public static void main(String[] args) {
        // Verify LIFO ordering using push, top, pop, and isEmpty
        StackUsingQueues lifoStack = new StackUsingQueues();

        lifoStack.push(10);
        lifoStack.push(25);
        lifoStack.push(40);

        System.out.println("Current Top : " + lifoStack.top()); // Expected 40
        System.out.println("Popped      : " + lifoStack.pop()); // Expected 40
        System.out.println("New Top     : " + lifoStack.top()); // Expected 25

        lifoStack.push(55);
        System.out.println("After push(55) -> Top : " + lifoStack.top());

        // Drain the remaining items to confirm complete LIFO order
        System.out.print("Draining stack: ");
        while (!lifoStack.isEmpty()) {
            System.out.print(lifoStack.pop() + " ");
        }
        System.out.println("\nIs stack empty? " + lifoStack.isEmpty());
    }
}
