/*
 * Program     : Vehicle Service History and Warranty Validation
 * Description : Automotive warranty validation system that verifies repair coverage against
 *               expiry year, odometer mileage limit, and recorded service history using
 *               Optional, map(), flatMap(), filter(), orElseThrow(), and OptionalLong.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.time.Year;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.Scanner;

public class VehicleServiceHistoryAndWarrantyValidation {

    // Exception raised when a requested VIN does not exist in the manufacturer registry
    static class VehicleNotRegisteredException extends RuntimeException {
        public VehicleNotRegisteredException(String message) {
            super(message);
        }
    }

    // Holds warranty terms for a vehicle
    static class WarrantyPolicy {
        private final String policyNumber;
        private final int expiryYear;
        private final long maxCoveredKm;
        private final boolean powertrainIncluded;

        public WarrantyPolicy(String policyNumber, int expiryYear, long maxCoveredKm, boolean powertrainIncluded) {
            this.policyNumber = policyNumber;
            this.expiryYear = expiryYear;
            this.maxCoveredKm = maxCoveredKm;
            this.powertrainIncluded = powertrainIncluded;
        }

        public String getPolicyNumber() {
            return policyNumber;
        }

        public int getExpiryYear() {
            return expiryYear;
        }

        public long getMaxCoveredKm() {
            return maxCoveredKm;
        }

        public boolean isPowertrainIncluded() {
            return powertrainIncluded;
        }

        // Checks whether the warranty is active for the current calendar year
        public boolean isWithinTimeLimit(int currentYear) {
            return currentYear <= expiryYear;
        }
    }

    // Represents a manufactured vehicle with optional warranty and optional odometer reading
    static class Automobile {
        private final String vin;
        private final String modelName;
        private final String ownerName;
        private final WarrantyPolicy warrantyPolicy; // Nullable if vehicle has no active policy
        private final OptionalLong lastRecordedMileageKm; // Empty if service history is incomplete
        private final String lastServiceSummary; // Nullable if never serviced at authorized center

        public Automobile(String vin, String modelName, String ownerName, WarrantyPolicy warrantyPolicy,
                          OptionalLong lastRecordedMileageKm, String lastServiceSummary) {
            this.vin = vin;
            this.modelName = modelName;
            this.ownerName = ownerName;
            this.warrantyPolicy = warrantyPolicy;
            this.lastRecordedMileageKm = lastRecordedMileageKm;
            this.lastServiceSummary = lastServiceSummary;
        }

        public String getVin() {
            return vin;
        }

        public String getModelName() {
            return modelName;
        }

        public String getOwnerName() {
            return ownerName;
        }

        public Optional<WarrantyPolicy> getWarrantyPolicy() {
            return Optional.ofNullable(warrantyPolicy);
        }

        public OptionalLong getLastRecordedMileageKm() {
            return lastRecordedMileageKm;
        }

        public Optional<String> getLastServiceSummary() {
            return Optional.ofNullable(lastServiceSummary)
                    .filter(summary -> !summary.isBlank());
        }
    }

    // Repository supporting null-safe vehicle lookup and automated warranty claim decisions
    static class VehicleRegistry {
        private final Map<String, Automobile> vehicles = new HashMap<>();

        public void registerVehicle(Automobile vehicle) {
            if (vehicle != null && vehicle.getVin() != null) {
                vehicles.put(vehicle.getVin().trim().toUpperCase(), vehicle);
            }
        }

        public Optional<Automobile> findByVin(String vin) {
            if (vin == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(vehicles.get(vin.trim().toUpperCase()));
        }

        // Evaluates whether a repair claim is eligible under active warranty and mileage rules
        public String validateRepairClaim(String vin, long claimMileageKm, boolean isPowertrainRepair) {
            Automobile car = findByVin(vin)
                    .orElseThrow(() -> new VehicleNotRegisteredException("No vehicle found for VIN: " + vin));

            int currentYear = Year.now().getValue();

            // Verify that warranty exists, is not expired, and covers the requested mileage
            Optional<WarrantyPolicy> validPolicy = car.getWarrantyPolicy()
                    .filter(policy -> policy.isWithinTimeLimit(currentYear))
                    .filter(policy -> claimMileageKm <= policy.getMaxCoveredKm())
                    .filter(policy -> !isPowertrainRepair || policy.isPowertrainIncluded());

            // Ensure odometer has not been tampered with compared to last recorded service reading
            long previousKm = car.getLastRecordedMileageKm().orElse(0L);
            if (car.getLastRecordedMileageKm().isPresent() && claimMileageKm < previousKm) {
                return "REJECTED: Reported mileage (" + claimMileageKm
                        + " km) is lower than last recorded service odometer (" + previousKm + " km).";
            }

            // Use flatMap() / map() to produce an itemized decision string
            return validPolicy
                    .map(policy -> {
                        String serviceNote = car.getLastServiceSummary()
                                .map(s -> "Verified Service: " + s)
                                .orElse("Warning: Incomplete service history - physical inspection required");
                        return String.format("APPROVED under Policy %s (Valid till %d, Limit %d km) | %s",
                                policy.getPolicyNumber(), policy.getExpiryYear(),
                                policy.getMaxCoveredKm(), serviceNote);
                    })
                    .orElseGet(() -> diagnoseDenialReason(car, claimMileageKm, currentYear, isPowertrainRepair));
        }

        // Determines the exact denial reason safely using Optional chains
        private String diagnoseDenialReason(Automobile car, long claimMileageKm,
                                            int currentYear, boolean isPowertrainRepair) {
            return car.getWarrantyPolicy()
                    .map(policy -> {
                        if (!policy.isWithinTimeLimit(currentYear)) {
                            return "DENIED: Warranty expired in " + policy.getExpiryYear() + ".";
                        }
                        if (claimMileageKm > policy.getMaxCoveredKm()) {
                            return "DENIED: Mileage " + claimMileageKm + " km exceeds limit of "
                                    + policy.getMaxCoveredKm() + " km.";
                        }
                        if (isPowertrainRepair && !policy.isPowertrainIncluded()) {
                            return "DENIED: Policy " + policy.getPolicyNumber() + " excludes powertrain repairs.";
                        }
                        return "DENIED: Repair claim outside policy terms.";
                    })
                    .orElse("DENIED: No active warranty policy is registered for this vehicle.");
        }
    }

    // Parses optional mileage input cleanly into OptionalLong
    private static OptionalLong parseOptionalLong(String raw) {
        if (raw == null || raw.isBlank() || raw.equalsIgnoreCase("NA")) {
            return OptionalLong.empty();
        }
        return OptionalLong.of(Long.parseLong(raw.trim()));
    }

    // Seeds sample vehicles with complete, partial, and missing warranty records
    private static void seedVehicles(VehicleRegistry registry) {
        registry.registerVehicle(new Automobile(
                "VIN-1001", "Nexon EV Max", "Ashish Srivastava",
                new WarrantyPolicy("WR-8821", 2028, 100000L, true),
                OptionalLong.of(24500L), "20,000 km scheduled checkup"));
        registry.registerVehicle(new Automobile(
                "VIN-1002", "Creta SX", "Neha Verma",
                new WarrantyPolicy("WR-4410", 2027, 60000L, false),
                OptionalLong.empty(), null));
        registry.registerVehicle(new Automobile(
                "VIN-1003", "City ZX", "Arjun Mehta",
                null,
                OptionalLong.of(78000L), "Brake pad replacement"));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleRegistry registry = new VehicleRegistry();
        seedVehicles(registry);

        System.out.println("=== Vehicle Service History & Warranty Validation ===");
        System.out.print("How many new vehicles do you want to register? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        // Capture new vehicle records including optional warranty and service details
        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Vehicle #" + i + " ---");
            System.out.print("VIN        : ");
            String vin = scanner.nextLine().trim();
            System.out.print("Model Name : ");
            String model = scanner.nextLine().trim();
            System.out.print("Owner Name : ");
            String owner = scanner.nextLine().trim();
            System.out.print("Has Warranty Policy? (yes/no): ");
            String hasWarranty = scanner.nextLine().trim();

            WarrantyPolicy policy = null;
            if (hasWarranty.equalsIgnoreCase("yes")) {
                System.out.print("Policy Number             : ");
                String policyNo = scanner.nextLine().trim();
                System.out.print("Expiry Year (e.g., 2028)  : ");
                int expYear = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Max Covered Mileage (km)  : ");
                long maxKm = Long.parseLong(scanner.nextLine().trim());
                System.out.print("Includes Powertrain? (true/false): ");
                boolean powertrain = Boolean.parseBoolean(scanner.nextLine().trim());
                policy = new WarrantyPolicy(policyNo, expYear, maxKm, powertrain);
            }

            System.out.print("Last Service Odometer km (or NA) : ");
            OptionalLong lastKm = parseOptionalLong(scanner.nextLine());
            System.out.print("Last Service Summary (or blank)  : ");
            String lastService = scanner.nextLine().trim();

            registry.registerVehicle(new Automobile(vin, model, owner, policy, lastKm, lastService));
        }

        // Validate a warranty repair claim
        System.out.print("\nEnter VIN to validate warranty (e.g., VIN-1001, VIN-1002): ");
        String lookupVin = scanner.nextLine().trim();
        System.out.print("Current Odometer Reading (km) : ");
        long currentKm = Long.parseLong(scanner.nextLine().trim());
        System.out.print("Is this a Powertrain repair? (true/false): ");
        boolean powertrainClaim = Boolean.parseBoolean(scanner.nextLine().trim());

        try {
            Automobile car = registry.findByVin(lookupVin)
                    .orElseThrow(() -> new VehicleNotRegisteredException("No vehicle found for VIN: " + lookupVin));
            String decision = registry.validateRepairClaim(lookupVin, currentKm, powertrainClaim);

            System.out.println("\n--- Warranty Claim Assessment ---");
            System.out.println("Vehicle  : " + car.getModelName() + " (Owner: " + car.getOwnerName() + ")");
            System.out.println("Last Km  : " + (car.getLastRecordedMileageKm().isPresent()
                    ? car.getLastRecordedMileageKm().getAsLong() + " km" : "Not Recorded"));
            System.out.println("Decision : " + decision);
        } catch (VehicleNotRegisteredException ex) {
            System.out.println("\n[ERROR] " + ex.getMessage());
        }

        scanner.close();
    }
}
