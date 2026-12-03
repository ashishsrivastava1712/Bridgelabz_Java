/*
 * Program     : Type-Safe Generic Key-Value Cache
 * Description : Implements a reusable GenericCache<K, V> backed by a LinkedHashMap that
 *               provides type-safe put, get, remove, containsKey, clear, and size operations.
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.javagenerics;

import java.util.LinkedHashMap;
import java.util.Map;

// Parameterized cache supporting arbitrary key type K and value type V
public class GenericCache<K, V> {

    // LinkedHashMap preserves insertion order for clean display and inspection
    private final Map<K, V> entryStore;

    // Initializes an empty cache instance
    public GenericCache() {
        this.entryStore = new LinkedHashMap<>();
    }

    // Inserts or updates a key-value mapping in the cache
    public void put(K key, V value) {
        entryStore.put(key, value);
    }

    // Retrieves the cached value for the specified key, or null if absent
    public V get(K key) {
        return entryStore.get(key);
    }

    // Checks whether an entry exists for the given key
    public boolean containsKey(K key) {
        return entryStore.containsKey(key);
    }

    // Removes the entry associated with the given key and returns its previous value
    public V evict(K key) {
        return entryStore.remove(key);
    }

    // Returns the number of currently cached entries
    public int size() {
        return entryStore.size();
    }

    // Clears all entries from the cache
    public void clear() {
        entryStore.clear();
    }

    // Displays all cached key-value pairs cleanly
    public void displayCache() {
        System.out.println("Cache Contents (" + size() + " entries): " + entryStore);
    }

    public static void main(String[] args) {
        // Create a String-to-Integer cache storing student marks
        GenericCache<String, Integer> marksCache = new GenericCache<>();
        marksCache.put("Rohan", 91);
        marksCache.put("Priya", 96);
        marksCache.put("Kabir", 84);

        marksCache.displayCache();
        System.out.println("Priya's Score : " + marksCache.get("Priya"));
        System.out.println("Has Rohan?    : " + marksCache.containsKey("Rohan"));

        // Evict one entry and verify cache update
        Integer removed = marksCache.evict("Kabir");
        System.out.println("Evicted Kabir : " + removed);
        marksCache.displayCache();

        // Create an Integer-to-String cache mapping employee IDs to names
        GenericCache<Integer, String> employeeCache = new GenericCache<>();
        employeeCache.put(101, "Sneha");
        employeeCache.put(102, "Vikram");
        employeeCache.put(103, "Ananya");

        System.out.println();
        employeeCache.displayCache();
        System.out.println("Employee #102 : " + employeeCache.get(102));

        // Clear the employee cache
        employeeCache.clear();
        System.out.println("After clear, size: " + employeeCache.size());
    }
}
