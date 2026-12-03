/*
 * Program     : HashMap vs ArrayList Search Comparison
 * Description : Evaluates lookup speed between an ArrayList linear search O(n) and a
 *               HashMap key lookup O(1) average time across a large collection of user
 *               identifiers, displaying elapsed time in nanoseconds.
 * Author      : Ashish Srivastava
 * Date        : 16/10/2026
 */
package main.java.runtimeanalysisandbigonotation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapVsArrayListSearch {

    // Populates both the list and map with matching employee codes
    private static void loadEmployeeRecords(List<String> codeList, Map<String, Integer> codeIndexMap, int count) {
        for (int id = 1; id <= count; id++) {
            String empCode = "EMP-" + id;
            codeList.add(empCode);
            codeIndexMap.put(empCode, id);
        }
    }

    public static void main(String[] args) {
        int recordCount = 200_000;
        List<String> employeeList = new ArrayList<>(recordCount);
        Map<String, Integer> employeeMap = new HashMap<>(recordCount * 2);

        // Initialize both collections with identical records
        loadEmployeeRecords(employeeList, employeeMap, recordCount);

        // Pick a record close to the tail of the list for fair comparison
        String lookupCode = "EMP-195420";

        // Time the ArrayList contains() linear scan
        long listStart = System.nanoTime();
        boolean foundInList = employeeList.contains(lookupCode);
        long listElapsed = System.nanoTime() - listStart;

        // Time the HashMap containsKey() hash-based lookup
        long mapStart = System.nanoTime();
        boolean foundInMap = employeeMap.containsKey(lookupCode);
        long mapElapsed = System.nanoTime() - mapStart;

        // Present the observed execution metrics
        System.out.println("=== Lookup Performance Comparison (Records: " + recordCount + ") ===");
        System.out.println("Search Key        : " + lookupCode);
        System.out.println("ArrayList Found   : " + foundInList + " | Elapsed: " + listElapsed + " ns (O(n))");
        System.out.println("HashMap Found     : " + foundInMap + " | Elapsed: " + mapElapsed + " ns (O(1) avg)");
    }
}
