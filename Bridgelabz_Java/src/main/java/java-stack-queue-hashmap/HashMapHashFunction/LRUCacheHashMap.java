/*
 * Program     : LRU Cache Using HashMap and Doubly Linked List
 * Description : Implements a fixed-capacity Least Recently Used (LRU) cache supporting
 *               O(1) get and put operations via a HashMap backed by a doubly linked list.
 * Author      : Ashish Srivastava
 * Date        : 12/10/2026
 */

import java.util.HashMap;
import java.util.Map;

public class LRUCacheHashMap {

    // Doubly linked list node representing a cached key-value entry
    private static class CacheNode {
        int key;
        int value;
        CacheNode prev;
        CacheNode next;

        CacheNode(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int maxCapacity;
    private final Map<Integer, CacheNode> lookupTable;
    private final CacheNode headSentinel;
    private final CacheNode tailSentinel;

    // Initializes the LRU cache with dummy head and tail boundary nodes
    public LRUCacheHashMap(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Cache capacity must be positive.");
        }
        this.maxCapacity = capacity;
        this.lookupTable = new HashMap<>();

        // Connect headSentinel <-> tailSentinel for simplified pointer updates
        this.headSentinel = new CacheNode(-1, -1);
        this.tailSentinel = new CacheNode(-1, -1);
        headSentinel.next = tailSentinel;
        tailSentinel.prev = headSentinel;
    }

    // Unlinks an existing node from its current list position in O(1)
    private void unlinkNode(CacheNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Inserts a node immediately after headSentinel as the most recently used item
    private void insertAtFront(CacheNode node) {
        node.next = headSentinel.next;
        node.prev = headSentinel;
        headSentinel.next.prev = node;
        headSentinel.next = node;
    }

    // Retrieves the value for key and refreshes its recency, or returns -1 if absent
    public int get(int key) {
        CacheNode existing = lookupTable.get(key);
        if (existing == null) {
            return -1;
        }

        // Move accessed node to the front to mark it most recently used
        unlinkNode(existing);
        insertAtFront(existing);
        return existing.value;
    }

    // Inserts or updates a key-value pair and evicts the least recently used entry if full
    public void put(int key, int value) {
        if (lookupTable.containsKey(key)) {
            // Update existing value and promote node to the front
            CacheNode existing = lookupTable.get(key);
            existing.value = value;
            unlinkNode(existing);
            insertAtFront(existing);
            return;
        }

        // Evict the tail-most node when cache has reached full capacity
        if (lookupTable.size() == maxCapacity) {
            CacheNode leastRecent = tailSentinel.prev;
            unlinkNode(leastRecent);
            lookupTable.remove(leastRecent.key);
        }

        // Create and insert the fresh entry at the front
        CacheNode freshNode = new CacheNode(key, value);
        insertAtFront(freshNode);
        lookupTable.put(key, freshNode);
    }

    public static void main(String[] args) {
        // Create an LRU cache holding at most 2 entries
        LRUCacheHashMap cache = new LRUCacheHashMap(2);

        cache.put(10, 100);
        cache.put(20, 200);
        System.out.println("get(10) -> " + cache.get(10)); // Refreshes key 10; key 20 becomes LRU

        // Adding key 30 evicts key 20
        cache.put(30, 300);
        System.out.println("get(20) -> " + cache.get(20)); // Expected -1 (evicted)

        // Adding key 40 evicts key 10
        cache.put(40, 400);
        System.out.println("get(10) -> " + cache.get(10)); // Expected -1 (evicted)
        System.out.println("get(30) -> " + cache.get(30)); // Expected 300
        System.out.println("get(40) -> " + cache.get(40)); // Expected 400
    }
}
