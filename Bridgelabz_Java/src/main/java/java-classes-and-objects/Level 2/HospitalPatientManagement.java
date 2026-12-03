/*
 * Program     : Hospital Patient Management System
 * Description : Encapsulates inpatient records (patient ID, name, age, diagnosis, and
 *               admission date) inside a PatientChart class with controlled diagnosis
 *               updates and structured clinical chart output.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class HospitalPatientManagement {

    // Encapsulated clinical model storing inpatient admission details
    static class PatientChart {
        private final String patientId;
        private final String patientName;
        private final int ageYears;
        private String diagnosisNotes;
        private final String admissionDate;

        // Parameterized constructor initializing an inpatient chart
        public PatientChart(String patientId, String patientName, int ageYears,
                            String diagnosisNotes, String admissionDate) {
            this.patientId = patientId;
            this.patientName = patientName;
            this.ageYears = Math.max(ageYears, 0);
            this.diagnosisNotes = diagnosisNotes;
            this.admissionDate = admissionDate;
        }

        public String getPatientId() {
            return patientId;
        }

        public String getPatientName() {
            return patientName;
        }

        public int getAgeYears() {
            return ageYears;
        }

        public String getDiagnosisNotes() {
            return diagnosisNotes;
        }

        public String getAdmissionDate() {
            return admissionDate;
        }

        // Updates medical diagnosis only when non-empty clinical text is supplied
        public void reviseDiagnosis(String updatedDiagnosis) {
            if (updatedDiagnosis == null || updatedDiagnosis.isEmpty()) {
                System.out.println("Diagnosis update rejected: description cannot be blank.");
                return;
            }
            this.diagnosisNotes = updatedDiagnosis;
            System.out.println("Diagnosis updated successfully for patient " + patientId + ".");
        }

        // Prints formatted patient admission chart
        public void displayChart() {
            System.out.println("\n========= HOSPITAL PATIENT CHART =========");
            System.out.println("Patient ID     : " + patientId);
            System.out.println("Patient Name   : " + patientName);
            System.out.println("Age            : " + ageYears + " years");
            System.out.println("Diagnosis      : " + diagnosisNotes);
            System.out.println("Admission Date : " + admissionDate);
            System.out.println("==========================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Hospital Inpatient Admission Portal ===");
        // Collect inpatient metadata interactively
        System.out.print("Enter Patient ID (e.g., PAT-312): ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Patient Age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline after integer

        System.out.print("Enter Initial Diagnosis: ");
        String diagnosis = scanner.nextLine().trim();

        System.out.print("Enter Admission Date (DD/MM/YYYY): ");
        String date = scanner.nextLine().trim();

        PatientChart chart = new PatientChart(id, name, age, diagnosis, date);
        chart.displayChart();

        // Offer clinician the option to revise the diagnosis
        System.out.print("\nWould you like to update the diagnosis? (yes/no): ");
        String reply = scanner.nextLine().trim();
        if (reply.equalsIgnoreCase("yes") || reply.equalsIgnoreCase("y")) {
            System.out.print("Enter Revised Diagnosis: ");
            String newDiagnosis = scanner.nextLine().trim();
            chart.reviseDiagnosis(newDiagnosis);
            chart.displayChart();
        }

        scanner.close();
    }
}
