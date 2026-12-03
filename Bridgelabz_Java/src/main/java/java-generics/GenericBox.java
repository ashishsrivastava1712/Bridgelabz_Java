/*
 * Program     : Generic Box Container
 * Description : Defines a parameterized GenericBox<T> class capable of storing and retrieving
 *               an object of any reference type with compile-time type safety and no casting.
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.javagenerics;

// Generic container parameterized by a single type T
public class GenericBox<T> {

    // Stores the boxed value of type T
    private T content;

    // Default constructor creates an initially empty box
    public GenericBox() {
        this.content = null;
    }

    // Parameterized constructor initializes the box with a value
    public GenericBox(T initialContent) {
        this.content = initialContent;
    }

    // Replaces the stored item inside the box
    public void store(T newContent) {
        this.content = newContent;
    }

    // Retrieves the currently stored item with full type safety
    public T retrieve() {
        return content;
    }

    // Checks whether the box currently holds a non-null item
    public boolean hasContent() {
        return content != null;
    }

    @Override
    public String toString() {
        return "GenericBox[content=" + content + "]";
    }

    public static void main(String[] args) {
        // Instantiate a GenericBox holding a String value
        GenericBox<String> greetingBox = new GenericBox<>("Welcome to Java Generics, Ashish!");
        System.out.println("String Box  : " + greetingBox);
        System.out.println("Retrieved   : " + greetingBox.retrieve());

        // Instantiate a GenericBox holding an Integer value
        GenericBox<Integer> scoreBox = new GenericBox<>();
        System.out.println("\nEmpty Box?  : " + !scoreBox.hasContent());
        scoreBox.store(98);
        System.out.println("Integer Box : " + scoreBox);
        System.out.println("Retrieved   : " + scoreBox.retrieve());

        // Instantiate a GenericBox holding a Double value
        GenericBox<Double> priceBox = new GenericBox<>(249.75);
        System.out.println("\nDouble Box  : " + priceBox);
    }
}
