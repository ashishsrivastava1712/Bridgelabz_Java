/*
 * Program     : Capacity Management in StringBuffer
 * Description : Demonstrates how StringBuffer dynamically expands its backing
 *               character array using capacity(), ensureCapacity(), length(), and setLength().
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */
package main.java.searching.stringbuffer;

public class CapacityAndEnsureBuffer {

    // Helper method to display current buffer state cleanly
    private static void printBufferStats(String label, StringBuffer buffer) {
        System.out.println(label + " -> content: \"" + buffer + "\", length: "
                + buffer.length() + ", capacity: " + buffer.capacity());
    }

    public static void main(String[] args) {
        // Construct an empty StringBuffer (starts with default capacity of 16)
        StringBuffer logBuffer = new StringBuffer();
        printBufferStats("Initial state", logBuffer);

        // Append a short phrase that fits inside the initial 16-char buffer
        logBuffer.append("Java Core");
        printBufferStats("After short append", logBuffer);

        // Append more text to exceed 16 characters and trigger capacity growth (old * 2 + 2)
        logBuffer.append(" Programming Lab");
        printBufferStats("After overflow append", logBuffer);

        // Pre-allocate space for upcoming writes using ensureCapacity()
        logBuffer.ensureCapacity(80);
        printBufferStats("After ensureCapacity(80)", logBuffer);

        // Truncate the stored characters cleanly using setLength()
        logBuffer.setLength(9);
        printBufferStats("After setLength(9)", logBuffer);

        // Trim unused trailing capacity down to match current length
        logBuffer.trimToSize();
        printBufferStats("After trimToSize()", logBuffer);
    }
}
