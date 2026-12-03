/*
 * Program     : Patient Medical Record Retrieval
 * Description : Healthcare EMR lookup utility that retrieves a patient's latest clinical diagnosis
 *               using Optional, map(), filter(), orElse(), and orElseThrow() to clearly distinguish
 *               between an unregistered patient and a patient with no recorded diagnosis yet.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class PatientMedicalRecordRetrieval {

    // Custom unchecked exception raised when a patient ID does not exist in the hospital registry
    static class PatientRecordMissingException extends RuntimeException {
        public PatientRecordMissingException(String message) {
            super(message);
        }
    }

    // Represents an electronic clinical diagnosis record for a patient
    static class DiagnosisRecord {
        private final String diagnosisSummary;
        private final String attendingDoctor;
        private final String recordedDate;

        public DiagnosisRecord(String diagnosisSummary, String attendingDoctor, String recordedDate) {
            this.diagnosisSummary = diagnosisSummary;
            this.attendingDoctor = attendingDoctor;
            this.recordedDate = recordedDate;
        }

        public String getDiagnosisSummary() {
            return diagnosisSummary;
        }

        public String getAttendingDoctor() {
            return attendingDoctor;
        }

        public String getRecordedDate() {
            return recordedDate;
        }

        @Override
        public String toString() {
            return String.format("%s (Dr. %s on %s)", diagnosisSummary, attendingDoctor, recordedDate);
        }
    }

    // Models a hospital patient whose medical record may not yet be populated
    static class HospitalPatient {
        private final String patientId;
        private final String fullName;
        private final int age;
        private final DiagnosisRecord latestRecord; // May be null for newly admitted patients

        public HospitalPatient(String patientId, String fullName, int age, DiagnosisRecord latestRecord) {
            this.patientId = patientId;
            this.fullName = fullName;
            this.age = age;
            this.latestRecord = latestRecord;
        }

        public String getPatientId() {
            return patientId;
        }

        public String getFullName() {
            return fullName;
        }

        public int getAge() {
            return age;
        }

        // Exposes the latest diagnosis record safely as an Optional
        public Optional<DiagnosisRecord> getLatestRecord() {
            return Optional.ofNullable(latestRecord);
        }
    }

    // In-memory hospital registry providing null-safe Optional queries
    static class PatientRegistry {
        private final Map<String, HospitalPatient> patients = new HashMap<>();

        // Adds or updates a patient record by uppercase patient ID
        public void savePatient(HospitalPatient patient) {
            if (patient != null && patient.getPatientId() != null) {
                patients.put(patient.getPatientId().trim().toUpperCase(), patient);
            }
        }

        // Looks up a patient safely without returning raw null
        public Optional<HospitalPatient> findById(String patientId) {
            if (patientId == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(patients.get(patientId.trim().toUpperCase()));
        }

        // Throws when patient is absent; returns a default status when only diagnosis is absent
        public String fetchLatestDiagnosis(String patientId) {
            HospitalPatient patient = findById(patientId)
                    .orElseThrow(() -> new PatientRecordMissingException(
                            "No hospital record found for Patient ID: " + patientId));

            // Filter out blank diagnosis strings and map to a formatted clinical description
            return patient.getLatestRecord()
                    .filter(rec -> rec.getDiagnosisSummary() != null && !rec.getDiagnosisSummary().isBlank())
                    .map(DiagnosisRecord::toString)
                    .orElse("Diagnosis pending - awaiting clinical assessment");
        }
    }

    // Seeds representative patients including one without a diagnosis yet
    private static void loadSamplePatients(PatientRegistry registry) {
        registry.savePatient(new HospitalPatient(
                "PAT-101", "Sneha Deshmukh", 34,
                new DiagnosisRecord("Seasonal Allergic Rhinitis", "Vikram Menon", "2026-10-18")));
        registry.savePatient(new HospitalPatient(
                "PAT-102", "Kabir Sharma", 47, null));
        registry.savePatient(new HospitalPatient(
                "PAT-103", "Neha Verma", 29,
                new DiagnosisRecord("Mild Iron Deficiency", "Ananya Iyer", "2026-10-21")));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientRegistry registry = new PatientRegistry();
        loadSamplePatients(registry);

        System.out.println("=== Patient Medical Record Retrieval ===");
        System.out.print("How many new patients would you like to enter? ");
        int totalNew = Integer.parseInt(scanner.nextLine().trim());

        // Capture new patient entries with optional diagnosis details
        for (int i = 1; i <= totalNew; i++) {
            System.out.println("\n--- New Patient #" + i + " ---");
            System.out.print("Patient ID : ");
            String id = scanner.nextLine().trim();
            System.out.print("Full Name  : ");
            String name = scanner.nextLine().trim();
            System.out.print("Age        : ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Has recorded diagnosis? (yes/no): ");
            String hasDiagnosis = scanner.nextLine().trim();

            DiagnosisRecord record = null;
            if (hasDiagnosis.equalsIgnoreCase("yes")) {
                System.out.print("Diagnosis Summary : ");
                String summary = scanner.nextLine().trim();
                System.out.print("Attending Doctor  : ");
                String doctor = scanner.nextLine().trim();
                System.out.print("Recorded Date     : ");
                String date = scanner.nextLine().trim();
                record = new DiagnosisRecord(summary, doctor, date);
            }

            registry.savePatient(new HospitalPatient(id, name, age, record));
        }

        // Retrieve latest diagnosis and cleanly handle missing patient exceptions
        System.out.print("\nEnter Patient ID to retrieve diagnosis (e.g., PAT-101, PAT-102): ");
        String lookupId = scanner.nextLine().trim();

        try {
            HospitalPatient found = registry.findById(lookupId)
                    .orElseThrow(() -> new PatientRecordMissingException("Patient ID not found: " + lookupId));
            String diagnosis = registry.fetchLatestDiagnosis(lookupId);

            System.out.println("\n--- Electronic Medical Record ---");
            System.out.println("Patient   : " + found.getFullName() + " (Age: " + found.getAge() + ")");
            System.out.println("Diagnosis : " + diagnosis);
        } catch (PatientRecordMissingException ex) {
            System.out.println("\n[ERROR] " + ex.getMessage());
        }

        scanner.close();
    }
}
