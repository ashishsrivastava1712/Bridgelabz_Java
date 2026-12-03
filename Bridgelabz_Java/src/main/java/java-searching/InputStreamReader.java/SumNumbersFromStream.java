/*
 * Program     : Sum Console Numbers Using InputStreamReader
 * Description : Reads integer inputs line by line from System.in via InputStreamReader and
 *               BufferedReader, gracefully skips invalid non-numeric entries, and displays
 *               the running total once the user enters "done".
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SumNumbersFromStream {

    // Reads integers from standard input until "done" is entered and returns their sum
    public static long accumulateConsoleNumbers() {
        long runningSum = 0;
        int validEntries = 0;

        // Wrap System.in inside InputStreamReader and BufferedReader
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Enter integers one per line (type 'done' to finish):");

            String rawInput;
            while ((rawInput = reader.readLine()) != null) {
                String trimmed = rawInput.trim();
                // Terminate input loop on sentinel command
                if (trimmed.equalsIgnoreCase("done")) {
                    break;
                }
                if (trimmed.isEmpty()) {
                    continue;
                }

                // Parse integer safely so malformed input does not abort execution
                try {
                    int value = Integer.parseInt(trimmed);
                    runningSum += value;
                    validEntries++;
                } catch (NumberFormatException nfe) {
                    System.out.println("Ignored invalid integer: '" + trimmed + "'");
                }
            }
            System.out.println("Valid numbers entered: " + validEntries);
        } catch (IOException ex) {
            System.out.println("Input stream error: " + ex.getMessage());
        }
        return runningSum;
    }

    public static void main(String[] args) {
        long total = accumulateConsoleNumbers();
        System.out.println("Total Sum: " + total);
    }
}
