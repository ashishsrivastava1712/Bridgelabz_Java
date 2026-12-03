/*
 * Program     : Min Stack with O(1) Minimum Retrieval
 * Description : Implements a stack supporting push, pop, top, and getMin operations
 *               in constant O(1) time by synchronizing a primary stack with a minimum-tracker stack.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class MinStack {

    // Primary stack stores all pushed elements in LIFO order
    private final Deque<Integer> dataStack;
    // Auxiliary stack records the running minimum at each milestone
    private final Deque<Integer> minTracker;

    // Initializes both internal stacks
    public MinStack() {
        this.dataStack = new ArrayDeque<>();
        this.minTracker = new ArrayDeque<>();
    }

    // Pushes a value onto the stack and updates the minimum tracker in O(1)
    public void push(int value) {
        dataStack.push(value);
        // Push onto minTracker when empty or when value ties/beats the current minimum
        if (minTracker.isEmpty() || value <= minTracker.peek()) {
            minTracker.push(value);
        }
    }

    // Removes and returns the top element, syncing minTracker if the minimum was removed
    public int pop() {
        if (dataStack.isEmpty()) {
            throw new NoSuchElementException("Cannot pop from an empty MinStack.");
        }

        int removed = dataStack.pop();
        // Keep minTracker synchronized when popping the current minimum value
        if (removed == minTracker.peek()) {
            minTracker.pop();
        }
        return removed;
    }

    // Returns the top element without removing it in O(1)
    public int top() {
        if (dataStack.isEmpty()) {
            throw new NoSuchElementException("MinStack is empty.");
        }
        return dataStack.peek();
    }

    // Retrieves the minimum element currently stored in the stack in O(1)
    public int getMin() {
        if (minTracker.isEmpty()) {
            throw new NoSuchElementException("MinStack is empty.");
        }
        return minTracker.peek();
    }

    public static void main(String[] args) {
        // Demonstrate O(1) push, pop, top, and getMin behavior
        MinStack stack = new MinStack();

        stack.push(18);
        stack.push(9);
        stack.push(24);
        stack.push(5);
        stack.push(5);

        System.out.println("Top element : " + stack.top() + ", Current Min : " + stack.getMin());

        // Pop duplicate minimum (5); minimum should still remain 5
        System.out.println("Popped      : " + stack.pop());
        System.out.println("After pop 1 -> Top : " + stack.top() + ", Current Min : " + stack.getMin());

        // Pop the remaining 5; minimum should revert to 9
        System.out.println("Popped      : " + stack.pop());
        System.out.println("After pop 2 -> Top : " + stack.top() + ", Current Min : " + stack.getMin());
    }
}
