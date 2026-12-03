/*
 * Program     : Generic Stack with Bounded Comparable Type
 * Description : Implements a type-safe LIFO stack bounded to types implementing Comparable,
 *               supporting standard push/pop/peek operations as well as finding the maximum item.
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.javagenerics;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

// Bounded generic class ensuring every stored element supports natural ordering via Comparable
public class ComparableStack<T extends Comparable<T>> {

    // Internal dynamic list used to store stack elements from bottom to top
    private final List<T> storage;

    // Constructor initializes an empty stack
    public ComparableStack() {
        this.storage = new ArrayList<>();
    }

    // Pushes a non-null element onto the top of the stack
    public void push(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Null values cannot be pushed onto ComparableStack.");
        }
        storage.add(item);
    }

    // Removes and returns the top element of the stack
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return storage.remove(storage.size() - 1);
    }

    // Returns the top element without removing it from the stack
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return storage.get(storage.size() - 1);
    }

    // Returns true if no elements are currently held in the stack
    public boolean isEmpty() {
        return storage.isEmpty();
    }

    // Returns the total number of elements currently on the stack
    public int size() {
        return storage.size();
    }

    // Leverages the Comparable bound to find the largest element currently in the stack
    public T findMax() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T maximum = storage.get(0);
        for (int i = 1; i < storage.size(); i++) {
            T candidate = storage.get(i);
            if (candidate.compareTo(maximum) > 0) {
                maximum = candidate;
            }
        }
        return maximum;
    }

    @Override
    public String toString() {
        return "ComparableStack" + storage;
    }

    public static void main(String[] args) {
        // Demonstrate ComparableStack with Integer values
        ComparableStack<Integer> scoreStack = new ComparableStack<>();
        scoreStack.push(42);
        scoreStack.push(88);
        scoreStack.push(19);
        scoreStack.push(95);

        System.out.println("Integer Stack      : " + scoreStack);
        System.out.println("Top Element (peek) : " + scoreStack.peek());
        System.out.println("Maximum Element    : " + scoreStack.findMax());
        System.out.println("Popped Element     : " + scoreStack.pop());
        System.out.println("After Pop (size " + scoreStack.size() + ") : " + scoreStack);

        // Demonstrate ComparableStack with String values (lexicographical ordering)
        ComparableStack<String> nameStack = new ComparableStack<>();
        nameStack.push("Ashish");
        nameStack.push("Priya");
        nameStack.push("Vikram");
        nameStack.push("Neha");

        System.out.println("\nString Stack       : " + nameStack);
        System.out.println("Lexicographic Max  : " + nameStack.findMax());
        System.out.println("Is Stack Empty?    : " + nameStack.isEmpty());
    }
}
