/*
 * Program     : Distributed Patient Referral and Specialist Discovery System
 * Description : Multi-branch hospital referral engine that discovers available medical specialists
 *               at a patient's preferred branch and falls back across alternative network branches
 *               using Optional, flatMap(), map(), filter(), or(), orElseThrow(), orElseGet(),
 *               OptionalInt, Stream API, Collectors, and function composition.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class DistributedPatientReferralAndSpecialistDiscoverySystem {

    // Exception raised when a patient cannot be found or no specialist exists anywhere in the network
    static class ReferralException extends RuntimeException {
        public ReferralException(String message) {
            super(message);
        }
    }

    // Represents a patient registered in the distributed hospital network
    static class NetworkPatient {
        private final String patientId;
        private final String fullName;
        private final String city;
        private final String preferredBranchCode;

        public NetworkPatient(String patientId, String fullName, String city, String preferredBranchCode) {
            this.patientId = patientId;
            this.fullName = fullName;
            this.city = city;
            this.preferredBranchCode = preferredBranchCode;
        }

        public String getPatientId() {
            return patientId;
        }

        public String getFullName() {
            return fullName;
        }

        public String getCity() {
            return city;
        }

        public Optional<String> getPreferredBranchCode() {
            return Optional.ofNullable(preferredBranchCode).filter(code -> !code.isBlank());
        }
    }

    // Represents a medical specialist assigned to a hospital branch
    static class MedicalSpecialist {
        private final String doctorId;
        private final String doctorName;
        private final String specialty;
        private final boolean onDuty;
        private final int openSlots;
        private final int experienceYears;

        public MedicalSpecialist(String doctorId, String doctorName, String specialty,
                                 boolean onDuty, int openSlots, int experienceYears) {
            this.doctorId = doctorId;
            this.doctorName = doctorName;
            this.specialty = specialty;
            this.onDuty = onDuty;
            this.openSlots = openSlots;
            this.experienceYears = experienceYears;
        }

        public String getDoctorId() {
            return doctorId;
        }

        public String getDoctorName() {
            return doctorName;
        }

        public String getSpecialty() {
            return specialty;
        }

        public boolean isOnDuty() {
            return onDuty;
        }

        public int getOpenSlots() {
            return openSlots;
        }

        public int getExperienceYears() {
            return experienceYears;
        }
    }

    // Represents a physical hospital branch containing a roster of specialists
    static class HospitalBranch {
        private final String branchCode;
        private final String branchName;
        private final String city;
        private final List<MedicalSpecialist> specialists = new ArrayList<>();

        public HospitalBranch(String branchCode, String branchName, String city) {
            this.branchCode = branchCode;
            this.branchName = branchName;
            this.city = city;
        }

        public void assignSpecialist(MedicalSpecialist specialist) {
            if (specialist != null) {
                specialists.add(specialist);
            }
        }

        public String getBranchCode() {
            return branchCode;
        }

        public String getBranchName() {
            return branchName;
        }

        public String getCity() {
            return city;
        }

        public List<MedicalSpecialist> getSpecialists() {
            return specialists;
        }
    }

    // Pairs a matched hospital branch with the selected specialist for referral output
    static class SpecialistAssignment {
        private final HospitalBranch branch;
        private final MedicalSpecialist specialist;
        private final String matchScope; // PREFERRED_BRANCH, SAME_CITY_FALLBACK, NETWORK_FALLBACK

        public SpecialistAssignment(HospitalBranch branch, MedicalSpecialist specialist, String matchScope) {
            this.branch = branch;
            this.specialist = specialist;
            this.matchScope = matchScope;
        }

        public HospitalBranch getBranch() {
            return branch;
        }

        public MedicalSpecialist getSpecialist() {
            return specialist;
        }

        public String getMatchScope() {
            return matchScope;
        }
    }

    // Stores registered patients for null-safe lookups
    static class PatientCatalog {
        private final Map<String, NetworkPatient> patients = new HashMap<>();

        public void registerPatient(NetworkPatient patient) {
            patients.put(patient.getPatientId().trim().toUpperCase(), patient);
        }

        public Optional<NetworkPatient> findById(String patientId) {
            if (patientId == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(patients.get(patientId.trim().toUpperCase()));
        }
    }

    // Manages all hospital branches and orchestrates specialist discovery & analytics
    static class BranchNetwork {
        private final Map<String, HospitalBranch> branches = new HashMap<>();

        public void registerBranch(HospitalBranch branch) {
            branches.put(branch.getBranchCode().trim().toUpperCase(), branch);
        }

        public Optional<HospitalBranch> findBranch(String branchCode) {
            if (branchCode == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(branches.get(branchCode.trim().toUpperCase()));
        }

        // Composes specialty, duty status, and slot availability predicates
        private Predicate<MedicalSpecialist> buildSpecialistFilter(String requiredSpecialty) {
            Predicate<MedicalSpecialist> matchesSpecialty = s -> s.getSpecialty().equalsIgnoreCase(requiredSpecialty.trim());
            Predicate<MedicalSpecialist> isAvailable = MedicalSpecialist::isOnDuty;
            Predicate<MedicalSpecialist> hasOpenSlot = s -> s.getOpenSlots() > 0;
            return matchesSpecialty.and(isAvailable).and(hasOpenSlot);
        }

        // Finds the most experienced available specialist inside a specific branch
        private Optional<MedicalSpecialist> findBestSpecialistInBranch(HospitalBranch branch, String specialty) {
            Predicate<MedicalSpecialist> eligible = buildSpecialistFilter(specialty);
            return branch.getSpecialists().stream()
                    .filter(eligible)
                    .max(Comparator.comparingInt(MedicalSpecialist::getOpenSlots)
                            .thenComparingInt(MedicalSpecialist::getExperienceYears));
        }

        // Resolves specialist: preferred branch -> same-city branch -> any network branch
        public SpecialistAssignment discoverSpecialist(NetworkPatient patient, String requiredSpecialty) {
            // Tier 1: Search the patient's preferred branch first
            Optional<SpecialistAssignment> preferredMatch = patient.getPreferredBranchCode()
                    .flatMap(this::findBranch)
                    .flatMap(branch -> findBestSpecialistInBranch(branch, requiredSpecialty)
                            .map(doc -> new SpecialistAssignment(branch, doc, "PREFERRED_BRANCH")));

            // Tier 2: Fall back to other branches located in the patient's city
            Optional<SpecialistAssignment> cityMatch = preferredMatch.or(() -> branches.values().stream()
                    .filter(branch -> branch.getCity().equalsIgnoreCase(patient.getCity()))
                    .filter(branch -> !patient.getPreferredBranchCode()
                            .map(code -> code.equalsIgnoreCase(branch.getBranchCode()))
                            .orElse(false))
                    .flatMap(branch -> findBestSpecialistInBranch(branch, requiredSpecialty)
                            .map(doc -> new SpecialistAssignment(branch, doc, "SAME_CITY_FALLBACK"))
                            .stream())
                    .max(Comparator.comparingInt(pair -> pair.getSpecialist().getOpenSlots())));

            // Tier 3: Fall back across the entire distributed hospital network
            return cityMatch
                    .or(() -> branches.values().stream()
                            .flatMap(branch -> findBestSpecialistInBranch(branch, requiredSpecialty)
                                    .map(doc -> new SpecialistAssignment(branch, doc, "NETWORK_FALLBACK"))
                                    .stream())
                            .max(Comparator.comparingInt(pair -> pair.getSpecialist().getOpenSlots())))
                    .orElseThrow(() -> new ReferralException(
                            "No on-duty " + requiredSpecialty + " specialist with open slots found across the network."));
        }

        // Uses OptionalInt to compute the maximum open slots available for a specialty in the network
        public OptionalInt findMaxOpenSlotsForSpecialty(String specialty) {
            Predicate<MedicalSpecialist> eligible = buildSpecialistFilter(specialty);
            return branches.values().stream()
                    .flatMap(branch -> branch.getSpecialists().stream())
                    .filter(eligible)
                    .mapToInt(MedicalSpecialist::getOpenSlots)
                    .max();
        }

        // Summarizes total open slots grouped by city for a given specialty using Collectors
        public Map<String, Integer> summarizeOpenSlotsByCity(String specialty) {
            Predicate<MedicalSpecialist> eligible = buildSpecialistFilter(specialty);
            return branches.values().stream()
                    .collect(Collectors.groupingBy(
                            HospitalBranch::getCity,
                            Collectors.summingInt(branch -> branch.getSpecialists().stream()
                                    .filter(eligible)
                                    .mapToInt(MedicalSpecialist::getOpenSlots)
                                    .sum())));
        }
    }

    // Seeds a multi-city hospital network with varied specialist duty and slot states
    private static void seedHospitalNetwork(PatientCatalog patientCatalog, BranchNetwork branchNetwork) {
        HospitalBranch delhiCentral = new HospitalBranch("BR-DEL1", "Metro Care Central", "Delhi");
        delhiCentral.assignSpecialist(new MedicalSpecialist("DOC-101", "Dr. Vikram Khanna", "Cardiology", true, 0, 14)); // Full
        delhiCentral.assignSpecialist(new MedicalSpecialist("DOC-102", "Dr. Sneha Kapoor", "Neurology", false, 3, 10)); // Off-duty
        branchNetwork.registerBranch(delhiCentral);

        HospitalBranch delhiSouth = new HospitalBranch("BR-DEL2", "Metro Care South", "Delhi");
        delhiSouth.assignSpecialist(new MedicalSpecialist("DOC-201", "Dr. Meera Iyer", "Cardiology", true, 4, 12));
        delhiSouth.assignSpecialist(new MedicalSpecialist("DOC-202", "Dr. Arjun Deshmukh", "Orthopedics", true, 5, 9));
        branchNetwork.registerBranch(delhiSouth);

        HospitalBranch puneEast = new HospitalBranch("BR-PUN1", "Sahyadri Specialty Hub", "Pune");
        puneEast.assignSpecialist(new MedicalSpecialist("DOC-301", "Dr. Ananya Kulkarni", "Neurology", true, 6, 15));
        puneEast.assignSpecialist(new MedicalSpecialist("DOC-302", "Dr. Rohan Joshi", "Cardiology", true, 2, 8));
        branchNetwork.registerBranch(puneEast);

        patientCatalog.registerPatient(new NetworkPatient("PT-501", "Ashish Srivastava", "Delhi", "BR-DEL1"));
        patientCatalog.registerPatient(new NetworkPatient("PT-502", "Neha Verma", "Pune", "BR-PUN1"));
        patientCatalog.registerPatient(new NetworkPatient("PT-503", "Kabir Sharma", "Jaipur", null));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientCatalog patientCatalog = new PatientCatalog();
        BranchNetwork branchNetwork = new BranchNetwork();
        seedHospitalNetwork(patientCatalog, branchNetwork);

        System.out.println("=== Distributed Patient Referral & Specialist Discovery ===");
        System.out.print("Do you want to register a new patient? (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            System.out.print("Patient ID               : ");
            String pid = scanner.nextLine().trim();
            System.out.print("Patient Name             : ");
            String pname = scanner.nextLine().trim();
            System.out.print("City                     : ");
            String city = scanner.nextLine().trim();
            System.out.print("Preferred Branch Code (or blank): ");
            String prefBranch = scanner.nextLine().trim();

            patientCatalog.registerPatient(new NetworkPatient(pid, pname, city, prefBranch));
        }

        // Request specialist referral for a patient
        System.out.print("\nEnter Patient ID (e.g., PT-501, PT-502, PT-503): ");
        String lookupPatientId = scanner.nextLine().trim();
        System.out.print("Required Specialty (e.g., Cardiology, Neurology, Orthopedics): ");
        String specialty = scanner.nextLine().trim();

        // Compose a formatting pipeline transforming SpecialistAssignment -> Referral Slip
        Function<SpecialistAssignment, String> formatDoctor = pair ->
                pair.getSpecialist().getDoctorName() + " (" + pair.getSpecialist().getSpecialty()
                        + ", " + pair.getSpecialist().getExperienceYears() + " yrs exp)";
        Function<SpecialistAssignment, String> buildReferralSlip = pair -> String.format(
                "Match Tier : %s%nBranch     : %s (%s, %s)%nSpecialist : %s%nOpen Slots : %d",
                pair.getMatchScope(),
                pair.getBranch().getBranchName(), pair.getBranch().getBranchCode(), pair.getBranch().getCity(),
                formatDoctor.apply(pair),
                pair.getSpecialist().getOpenSlots());

        System.out.println("\n--- Referral Discovery Output ---");
        try {
            NetworkPatient patient = patientCatalog.findById(lookupPatientId)
                    .orElseThrow(() -> new ReferralException("Patient not registered: " + lookupPatientId));

            String preferredLabel = patient.getPreferredBranchCode()
                    .orElseGet(() -> "None (Auto-Discover Across Network)");
            System.out.println("Patient          : " + patient.getFullName() + " (" + patient.getCity() + ")");
            System.out.println("Preferred Branch : " + preferredLabel);

            SpecialistAssignment assignment = branchNetwork.discoverSpecialist(patient, specialty);
            System.out.println(buildReferralSlip.apply(assignment));
        } catch (ReferralException ex) {
            System.out.println("[REFERRAL FAILED] " + ex.getMessage());
        }

        // Show network-wide slot availability summary via OptionalInt and Collectors
        int maxSlots = branchNetwork.findMaxOpenSlotsForSpecialty(specialty).orElse(0);
        Map<String, Integer> citySlots = branchNetwork.summarizeOpenSlotsByCity(specialty);
        System.out.println("\n--- Network Availability (" + specialty + ") ---");
        System.out.println("Highest Open Slots at Any Specialist : " + maxSlots);
        System.out.println("Open Slots by City                   : " + citySlots);

        scanner.close();
    }
}
