/*
 * Program     : Generic Pair Class with Two Type Parameters
 * Description : Implements a reusable GenericPair<K, V> class holding two related values
 *               of potentially different types, with getters, setters, swap helper, and equals.
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.javagenerics;

import java.util.Objects;

// Generic class parameterized by two independent type variables K and V
public class GenericPair<K, V> {

    // Stores the first (key) and second (value) components of the pair
    private K key;
    private V value;

    // Constructor initializes both components of the pair
    public GenericPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    // Returns the key component
    public K getKey() {
        return key;
    }

    // Updates the key component
    public void setKey(K key) {
        this.key = key;
    }

    // Returns the value component
    public V getValue() {
        return value;
    }

    // Updates the value component
    public void setValue(V value) {
        this.value = value;
    }

    // Produces a new GenericPair with key and value types swapped
    public GenericPair<V, K> swapped() {
        return new GenericPair<>(value, key);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericPair<?, ?> other)) {
            return false;
        }
        return Objects.equals(key, other.key) && Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }

    @Override
    public String toString() {
        return "(" + key + " -> " + value + ")";
    }

    public static void main(String[] args) {
        // Pair mapping a student name to their score
        GenericPair<String, Integer> studentRecord = new GenericPair<>("Ananya", 94);
        System.out.println("Student Pair : " + studentRecord);
        System.out.println("Key          : " + studentRecord.getKey());
        System.out.println("Value        : " + studentRecord.getValue());

        // Update the score and demonstrate swapped pair creation
        studentRecord.setValue(97);
        System.out.println("Updated Pair : " + studentRecord);
        System.out.println("Swapped Pair : " + studentRecord.swapped());

        // Pair mapping an integer product code to its price
        GenericPair<Integer, Double> itemPrice = new GenericPair<>(504, 1299.50);
        System.out.println("\nProduct Pair : " + itemPrice);
    }
}
