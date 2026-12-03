/*
 * Program     : Hospital Appointment Eligibility Engine
 * Description : Evaluates patient appointment eligibility and consultation priority
 *               using Predicate, BiPredicate, Function, method references, and a custom
 *               EligibilityChecker functional interface based on user-supplied patient data.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

public class AppointmentEligibilityEngine {

    // Static nested model representing a hospital patient requesting an appointment
    static class Patient {
        private final String patientId;
        private final String fullName;
        private final int age;
        private final String department;
        private final boolean hasInsurance;
        private final boolean emergencyCase;
        private final double outstandingDues;

        Patient(
                String patientId,
                String fullName,
                int age,
                String department,
                boolean hasInsurance,
                boolean emergencyCase,
                double outstandingDues) {
            this.patientId = patientId;
            this.fullName = fullName;
            this.age = age;
            this.department = department;
            this.hasInsurance = hasInsurance;
            this.emergencyCase = emergencyCase;
            this.outstandingDues = outstandingDues;
        }

        String getPatientId() {
            return patientId;
        }

        String getFullName() {
            return fullName;
        }

        int getAge() {
            return age;
        }

        String getDepartment() {
            return department;
        }

        boolean hasInsurance() {
            return hasInsurance;
        }

        boolean isEmergencyCase() {
            return emergencyCase;
        }

        double getOutstandingDues() {
            return outstandingDues;
        }

        // Method referenced via Patient::isSeniorPatient for senior priority checks
        boolean isSeniorPatient() {
            return age >= 60;
        }

        // Method referenced via Patient::hasClearBilling for dues validation
        boolean hasClearBilling() {
            return outstandingDues <= 5000.0;
        }
    }

    // Custom functional interface for pluggable hospital eligibility policies
    @FunctionalInterface
    interface EligibilityChecker {
        boolean verify(Patient patient);
    }

    // Helper method referenced as AppointmentEligibilityEngine::formatConsultationTag
    private static String formatConsultationTag(Patient patient) {
        String priority = patient.isEmergencyCase()
                ? "CRITICAL-FASTTRACK"
                : (patient.isSeniorPatient() ? "SENIOR-PRIORITY" : "STANDARD");
        return String.format("[%s] %s | Dept: %s | Priority: %s",
                patient.getPatientId(), patient.getFullName(), patient.getDepartment(), priority);
    }

    // Reads a single patient's appointment details from console input
    private static Patient readPatientFromConsole(Scanner scanner, int index) {
        System.out.println("\n--- Patient Request #" + index + " ---");
        System.out.print("Patient ID (e.g., PAT-101): ");
        String id = scanner.nextLine().trim();

        System.out.print("Patient Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Requested Department (Cardiology / Pediatrics / Orthopedics / General): ");
        String dept = scanner.nextLine().trim();

        System.out.print("Has Active Health Insurance? (true/false): ");
        boolean insured = Boolean.parseBoolean(scanner.nextLine().trim());

        System.out.print("Is Emergency Case? (true/false): ");
        boolean emergency = Boolean.parseBoolean(scanner.nextLine().trim());

        System.out.print("Outstanding Hospital Dues (INR): ");
        double dues = Double.parseDouble(scanner.nextLine().trim());

        return new Patient(id, name, age, dept, insured, emergency, dues);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Hospital Appointment Eligibility Engine ===");
        System.out.print("Enter number of patients to evaluate: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<Patient> patients = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            patients.add(readPatientFromConsole(scanner, i));
        }

        // Predicates defined using method references and lambdas
        Predicate<Patient> clearBillingRule = Patient::hasClearBilling;
        Predicate<Patient> insuranceRule = Patient::hasInsurance;
        Predicate<Patient> emergencyOverride = Patient::isEmergencyCase;

        // BiPredicate checks whether a patient's age fits the requested specialist department
        BiPredicate<Patient, String> departmentAgeRule = (patient, dept) -> {
            if (dept.equalsIgnoreCase("Pediatrics")) {
                return patient.getAge() <= 17;
            }
            return patient.getAge() >= 0;
        };

        // Compose standard eligibility: either emergency override OR (clear billing AND (insured OR senior))
        Predicate<Patient> standardEligibility =
                emergencyOverride.or(clearBillingRule.and(insuranceRule.or(Patient::isSeniorPatient)));

        // Custom functional interface tying department check with standard eligibility
        EligibilityChecker hospitalPolicy =
                p -> standardEligibility.test(p) && departmentAgeRule.test(p, p.getDepartment());

        // Function using static method reference to produce a formatted summary badge
        Function<Patient, String> badgeFormatter = AppointmentEligibilityEngine::formatConsultationTag;

        // Function computing estimated consultation fee after insurance/senior discounts
        Function<Patient, Double> consultationFeeCalculator = p -> {
            double baseFee = p.getDepartment().equalsIgnoreCase("Cardiology") ? 1200.0 : 600.0;
            if (p.hasInsurance()) {
                baseFee *= 0.25;
            } else if (p.isSeniorPatient()) {
                baseFee *= 0.70;
            }
            return baseFee;
        };

        System.out.println("\n================ ELIGIBILITY EVALUATION REPORT ================");
        int approvedCount = 0;
        for (Patient patient : patients) {
            boolean eligible = hospitalPolicy.verify(patient);
            String badge = badgeFormatter.apply(patient);

            if (eligible) {
                approvedCount++;
                double payable = consultationFeeCalculator.apply(patient);
                System.out.printf("APPROVED : %s | Est. Fee: INR %.2f%n", badge, payable);
            } else {
                // Identify primary rejection reason for clear front-desk feedback
                String reason = !departmentAgeRule.test(patient, patient.getDepartment())
                        ? "Age not eligible for " + patient.getDepartment()
                        : (!clearBillingRule.test(patient)
                        ? "Outstanding dues exceed INR 5000 limit"
                        : "Requires active insurance or senior eligibility for non-emergency slot");
                System.out.printf("DECLINED : %s | Reason: %s%n", badge, reason);
            }
        }
        System.out.println("---------------------------------------------------------------");
        System.out.println("Total Evaluated: " + patients.size() + " | Approved: " + approvedCount
                + " | Declined: " + (patients.size() - approvedCount));
        System.out.println("===============================================================");

        scanner.close();
    }
}
