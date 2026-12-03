/*
 * Program     : Read Console Input Line by Line Using InputStreamReader
 * Description : Wraps System.in with InputStreamReader and BufferedReader to read lines
 *               interactively from standard input, echoing each entry until the user types
 *               "exit" (case-insensitive) or EOF is reached.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReadConsoleInput {

    // Continuously reads lines from System.in and echoes them until "exit" is entered
    public static void echoConsoleLines() {
        // Wrap System.in byte stream into a buffered character reader
        try (BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Enter lines of text (type 'exit' to quit):");

            String entry;
            int lineNumber = 0;
            while ((entry = consoleReader.readLine()) != null) {
                // Stop reading when the user enters the exit sentinel
                if (entry.trim().equalsIgnoreCase("exit")) {
                    System.out.println("Session ended. Total lines processed: " + lineNumber);
                    break;
                }
                lineNumber++;
                System.out.println("Line " + lineNumber + " -> " + entry);
            }
        } catch (IOException ex) {
            System.out.println("Error reading console input: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Start interactive console reading session
        echoConsoleLines();
    }
}
