/*
 * Program     : Employee Hierarchical Reporting System
 * Description : HR reporting tool that navigates multi-level employee-to-manager hierarchies
 *               using Optional.map(), flatMap(), filter(), orElseThrow(), and Stream API
 *               to safely handle executives at the top of the org chart or missing records.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class EmployeeHierarchicalReportingSystem {

    // Exception thrown when a queried employee ID cannot be located in the directory
    static class StaffLookupException extends RuntimeException {
        public StaffLookupException(String message) {
            super(message);
        }
    }

    // Represents an employee who may optionally report to a manager
    static class StaffMember {
        private final String employeeId;
        private final String fullName;
        private final String designation;
        private final String department;
        private StaffMember manager; // Null for top-level leadership such as CEO

        public StaffMember(String employeeId, String fullName, String designation, String department) {
            this.employeeId = employeeId;
            this.fullName = fullName;
            this.designation = designation;
            this.department = department;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public String getFullName() {
            return fullName;
        }

        public String getDesignation() {
            return designation;
        }

        public String getDepartment() {
            return department;
        }

        public void assignManager(StaffMember manager) {
            this.manager = manager;
        }

        // Exposes the reporting manager safely as an Optional
        public Optional<StaffMember> getManager() {
            return Optional.ofNullable(manager);
        }

        public String toBadge() {
            return String.format("%s (%s, %s)", fullName, designation, department);
        }
    }

    // Manages employee profiles and hierarchical reporting queries
    static class StaffDirectory {
        private final Map<String, StaffMember> directory = new HashMap<>();

        // Registers an employee keyed by uppercase employee ID
        public void addStaff(StaffMember member) {
            if (member != null && member.getEmployeeId() != null) {
                directory.put(member.getEmployeeId().trim().toUpperCase(), member);
            }
        }

        // Links an employee to their reporting manager when both IDs exist
        public void linkReportingLine(String employeeId, String managerId) {
            if (managerId == null || managerId.isBlank() || managerId.equalsIgnoreCase("NONE")) {
                return;
            }
            findById(employeeId).ifPresent(emp ->
                    findById(managerId).ifPresent(emp::assignManager));
        }

        // Safely fetches an employee by ID
        public Optional<StaffMember> findById(String employeeId) {
            if (employeeId == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(directory.get(employeeId.trim().toUpperCase()));
        }

        // Resolves direct manager badge or indicates top-of-hierarchy status
        public String resolveDirectManager(String employeeId) {
            StaffMember employee = findById(employeeId)
                    .orElseThrow(() -> new StaffLookupException("Employee not found: " + employeeId));

            return employee.getManager()
                    .map(StaffMember::toBadge)
                    .orElse("Top of Hierarchy (No Reporting Manager)");
        }

        // Uses flatMap() to safely traverse two levels up to the skip-level (grand) manager
        public String resolveSkipLevelManager(String employeeId) {
            StaffMember employee = findById(employeeId)
                    .orElseThrow(() -> new StaffLookupException("Employee not found: " + employeeId));

            return employee.getManager()
                    .flatMap(StaffMember::getManager)
                    .map(StaffMember::toBadge)
                    .orElse("No Skip-Level Manager Assigned");
        }

        // Builds the full upward reporting chain while guarding against accidental cycles
        public List<String> buildReportingChain(String employeeId) {
            StaffMember current = findById(employeeId)
                    .orElseThrow(() -> new StaffLookupException("Employee not found: " + employeeId));

            List<String> chain = new ArrayList<>();
            Set<String> visitedIds = new HashSet<>();
            Optional<StaffMember> cursor = Optional.of(current);

            while (cursor.isPresent() && visitedIds.add(cursor.get().getEmployeeId())) {
                chain.add(cursor.get().toBadge());
                cursor = cursor.flatMap(StaffMember::getManager);
            }
            return chain;
        }

        // Lists all employees reporting directly to a given manager using Stream and filter()
        public List<String> listDirectReports(String managerId) {
            String normalizedId = managerId.trim().toUpperCase();
            return directory.values().stream()
                    .filter(emp -> emp.getManager()
                            .map(mgr -> mgr.getEmployeeId().equalsIgnoreCase(normalizedId))
                            .orElse(false))
                    .map(StaffMember::toBadge)
                    .collect(Collectors.toList());
        }
    }

    // Seeds a realistic four-level reporting tree
    private static void seedOrgChart(StaffDirectory directory) {
        directory.addStaff(new StaffMember("EMP-01", "Rajeshwar Rao", "CEO", "Executive"));
        directory.addStaff(new StaffMember("EMP-02", "Kavita Menon", "VP Engineering", "Engineering"));
        directory.addStaff(new StaffMember("EMP-03", "Ashish Srivastava", "Engineering Manager", "Engineering"));
        directory.addStaff(new StaffMember("EMP-04", "Pooja Kulkarni", "Senior Software Engineer", "Engineering"));
        directory.addStaff(new StaffMember("EMP-05", "Devansh Gupta", "Software Engineer", "Engineering"));

        directory.linkReportingLine("EMP-02", "EMP-01");
        directory.linkReportingLine("EMP-03", "EMP-02");
        directory.linkReportingLine("EMP-04", "EMP-03");
        directory.linkReportingLine("EMP-05", "EMP-03");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StaffDirectory directory = new StaffDirectory();
        seedOrgChart(directory);

        System.out.println("=== Employee Hierarchical Reporting System ===");
        System.out.print("How many new employees would you like to add? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        Map<String, String> pendingLinks = new HashMap<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Employee #" + i + " ---");
            System.out.print("Employee ID : ");
            String empId = scanner.nextLine().trim();
            System.out.print("Full Name   : ");
            String name = scanner.nextLine().trim();
            System.out.print("Designation : ");
            String role = scanner.nextLine().trim();
            System.out.print("Department  : ");
            String dept = scanner.nextLine().trim();
            System.out.print("Manager ID (or NONE if top executive): ");
            String mgrId = scanner.nextLine().trim();

            directory.addStaff(new StaffMember(empId, name, role, dept));
            pendingLinks.put(empId, mgrId);
        }

        // Resolve manager links after all new employees have been added
        pendingLinks.forEach(directory::linkReportingLine);

        // Query reporting lines for an employee ID
        System.out.print("\nEnter Employee ID to inspect hierarchy (e.g., EMP-04, EMP-01): ");
        String targetId = scanner.nextLine().trim();

        try {
            System.out.println("\n--- Reporting Hierarchy Summary ---");
            System.out.println("Direct Manager     : " + directory.resolveDirectManager(targetId));
            System.out.println("Skip-Level Manager : " + directory.resolveSkipLevelManager(targetId));
            System.out.println("Full Chain         : " + String.join(" -> ", directory.buildReportingChain(targetId)));

            List<String> reports = directory.listDirectReports(targetId);
            System.out.println("Direct Reports     : " + (reports.isEmpty() ? "None" : String.join(", ", reports)));
        } catch (StaffLookupException ex) {
            System.out.println("\n[ERROR] " + ex.getMessage());
        }

        scanner.close();
    }
}
