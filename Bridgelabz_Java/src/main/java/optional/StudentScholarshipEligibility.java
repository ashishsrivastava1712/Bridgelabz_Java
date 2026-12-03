/*
 * Program     : Student Scholarship Eligibility
 * Description : University scholarship evaluator that handles incomplete academic profiles
 *               (such as transfer or lateral-entry students) using OptionalInt, OptionalDouble,
 *               filter(), mapToInt(), and orElse() without null-pointer failures.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Scanner;

public class StudentScholarshipEligibility {

    // Represents a university student whose CGPA or completed credits may be missing
    static class LearnerProfile {
        private final String rollNumber;
        private final String studentName;
        private final String entryType; // Regular, Lateral, Transfer
        private final OptionalDouble cgpa;
        private final OptionalInt completedCredits;
        private final OptionalInt attendancePercent;

        public LearnerProfile(String rollNumber, String studentName, String entryType,
                              OptionalDouble cgpa, OptionalInt completedCredits, OptionalInt attendancePercent) {
            this.rollNumber = rollNumber;
            this.studentName = studentName;
            this.entryType = entryType;
            this.cgpa = cgpa;
            this.completedCredits = completedCredits;
            this.attendancePercent = attendancePercent;
        }

        public String getRollNumber() {
            return rollNumber;
        }

        public String getStudentName() {
            return studentName;
        }

        public String getEntryType() {
            return entryType;
        }

        public OptionalDouble getCgpa() {
            return cgpa;
        }

        public OptionalInt getCompletedCredits() {
            return completedCredits;
        }

        public OptionalInt getAttendancePercent() {
            return attendancePercent;
        }
    }

    // Maintains university student profiles and evaluates scholarship eligibility safely
    static class UniversityRegistry {
        private final List<LearnerProfile> learners = new ArrayList<>();

        // Adds a student profile into the registry
        public void enrollStudent(LearnerProfile profile) {
            if (profile != null) {
                learners.add(profile);
            }
        }

        // Searches for a student by roll number using Stream and Optional
        public Optional<LearnerProfile> findByRollNumber(String rollNumber) {
            return learners.stream()
                    .filter(s -> s.getRollNumber().equalsIgnoreCase(rollNumber.trim()))
                    .findFirst();
        }

        // Calculates average attendance across all students who have attendance recorded
        public OptionalDouble calculateAverageRecordedAttendance() {
            return learners.stream()
                    .filter(s -> s.getAttendancePercent().isPresent())
                    .mapToInt(s -> s.getAttendancePercent().getAsInt())
                    .average();
        }

        // Evaluates scholarship tier based on CGPA, credits, and attendance thresholds
        public String evaluateScholarship(LearnerProfile student) {
            // Check whether mandatory metrics are present before applying numeric cutoffs
            if (student.getCgpa().isEmpty() || student.getCompletedCredits().isEmpty()) {
                return "PROVISIONAL REVIEW (Incomplete academic history for " + student.getEntryType() + " entry)";
            }

            double gpa = student.getCgpa().orElse(0.0);
            int credits = student.getCompletedCredits().orElse(0);
            int attendance = student.getAttendancePercent().orElse(0);

            // Apply scholarship bands in descending order of merit
            if (gpa >= 9.0 && credits >= 40 && attendance >= 85) {
                return "GOLD MERIT SCHOLARSHIP (100% Tuition Waiver)";
            }
            if (gpa >= 8.0 && credits >= 30 && attendance >= 75) {
                return "SILVER MERIT SCHOLARSHIP (50% Tuition Waiver)";
            }
            if (gpa >= 7.0 && credits >= 20 && attendance >= 70) {
                return "BRONZE SUPPORT GRANT (25% Tuition Waiver)";
            }
            return "NOT ELIGIBLE (Does not meet minimum academic/attendance thresholds)";
        }
    }

    // Helper to parse optional double inputs where empty string or "NA" denotes missing data
    private static OptionalDouble parseOptionalDouble(String raw) {
        if (raw == null || raw.isBlank() || raw.equalsIgnoreCase("NA")) {
            return OptionalDouble.empty();
        }
        return OptionalDouble.of(Double.parseDouble(raw.trim()));
    }

    // Helper to parse optional int inputs where empty string or "NA" denotes missing data
    private static OptionalInt parseOptionalInt(String raw) {
        if (raw == null || raw.isBlank() || raw.equalsIgnoreCase("NA")) {
            return OptionalInt.empty();
        }
        return OptionalInt.of(Integer.parseInt(raw.trim()));
    }

    // Seeds sample students covering regular, lateral, and transfer scenarios
    private static void seedStudents(UniversityRegistry registry) {
        registry.enrollStudent(new LearnerProfile(
                "UNI-101", "Ananya Rao", "Regular",
                OptionalDouble.of(9.3), OptionalInt.of(48), OptionalInt.of(92)));
        registry.enrollStudent(new LearnerProfile(
                "UNI-102", "Vikram Joshi", "Lateral",
                OptionalDouble.empty(), OptionalInt.of(24), OptionalInt.of(84)));
        registry.enrollStudent(new LearnerProfile(
                "UNI-103", "Meera Nair", "Transfer",
                OptionalDouble.of(8.2), OptionalInt.of(32), OptionalInt.empty()));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UniversityRegistry registry = new UniversityRegistry();
        seedStudents(registry);

        System.out.println("=== Student Scholarship Eligibility Evaluator ===");
        System.out.print("How many student records do you want to enter? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        // Read student records allowing blank or NA for missing numeric metrics
        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Student #" + i + " ---");
            System.out.print("Roll Number : ");
            String roll = scanner.nextLine().trim();
            System.out.print("Full Name   : ");
            String name = scanner.nextLine().trim();
            System.out.print("Entry Type (Regular/Lateral/Transfer): ");
            String entryType = scanner.nextLine().trim();
            System.out.print("CGPA (or NA if pending)              : ");
            OptionalDouble cgpa = parseOptionalDouble(scanner.nextLine());
            System.out.print("Completed Credits (or NA if pending) : ");
            OptionalInt credits = parseOptionalInt(scanner.nextLine());
            System.out.print("Attendance % (or NA if pending)      : ");
            OptionalInt attendance = parseOptionalInt(scanner.nextLine());

            registry.enrollStudent(new LearnerProfile(roll, name, entryType, cgpa, credits, attendance));
        }

        // Look up a specific student and print their safe scholarship evaluation
        System.out.print("\nEnter Roll Number to evaluate scholarship (e.g., UNI-101, UNI-102): ");
        String targetRoll = scanner.nextLine().trim();

        Optional<LearnerProfile> matched = registry.findByRollNumber(targetRoll);
        System.out.println("\n--- Scholarship Assessment ---");
        matched.ifPresentOrElse(student -> {
            System.out.println("Student    : " + student.getStudentName() + " [" + student.getEntryType() + "]");
            System.out.println("CGPA       : " + (student.getCgpa().isPresent()
                    ? String.format("%.2f", student.getCgpa().getAsDouble()) : "Not Recorded"));
            System.out.println("Credits    : " + student.getCompletedCredits().orElse(0)
                    + (student.getCompletedCredits().isEmpty() ? " (Pending)" : ""));
            System.out.println("Attendance : " + student.getAttendancePercent().orElse(0) + "%");
            System.out.println("Decision   : " + registry.evaluateScholarship(student));
        }, () -> System.out.println("No student record found for Roll Number: " + targetRoll));

        // Display cohort-level average attendance safely via OptionalDouble.orElse()
        double cohortAvg = registry.calculateAverageRecordedAttendance().orElse(0.0);
        System.out.printf("\nCohort Average Recorded Attendance: %.1f%%%n", cohortAvg);

        scanner.close();
    }
}
