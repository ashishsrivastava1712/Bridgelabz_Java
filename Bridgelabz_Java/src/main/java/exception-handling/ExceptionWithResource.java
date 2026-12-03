/*
 * Program     : Exception With Resource
 * Description : 7: Exception Handling with Resource Cleanup
 *               You need to manage a connection that requires cleanup. Implement a class that demonstrates
 *               handling exceptions while ensuring proper resource cleanup.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */
package main.java.exceptionhandling;

// Defines ExceptionWithResource class logic and operations
public class ExceptionWithResource {
    // Entry point of the program
    public static void main(String[] args) {
        // try-with-resources ensures close() is called automatically
        try (ResourceConnection conn = new ResourceConnection("database.url")) {
            conn.connect();
            conn.execute("SELECT * FROM users");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
