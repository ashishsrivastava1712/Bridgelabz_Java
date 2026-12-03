/*
 * Program     : Industrial Equipment Predictive Maintenance
 * Description : Predicts immediate maintenance needs for factory machinery using primitive
 *               functional interfaces (ToIntFunction, ToDoubleFunction, IntPredicate),
 *               a custom MaintenanceStrategy interface, and Function composition.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;

public class PredictiveMaintenanceEngine {

    // Static nested model representing a monitored industrial machine on the factory floor
    static class Machine {
        private final String machineId;
        private final String equipmentName;
        private final double temperatureCelsius;
        private final double vibrationMmPerSec;
        private final int operatingHoursSinceService;
        private final int faultAlertsLastWeek;

        Machine(
                String machineId,
                String equipmentName,
                double temperatureCelsius,
                double vibrationMmPerSec,
                int operatingHoursSinceService,
                int faultAlertsLastWeek) {
            this.machineId = machineId;
            this.equipmentName = equipmentName;
            this.temperatureCelsius = temperatureCelsius;
            this.vibrationMmPerSec = vibrationMmPerSec;
            this.operatingHoursSinceService = operatingHoursSinceService;
            this.faultAlertsLastWeek = faultAlertsLastWeek;
        }

        String getMachineId() {
            return machineId;
        }

        String getEquipmentName() {
            return equipmentName;
        }

        double getTemperatureCelsius() {
            return temperatureCelsius;
        }

        double getVibrationMmPerSec() {
            return vibrationMmPerSec;
        }

        int getOperatingHoursSinceService() {
            return operatingHoursSinceService;
        }

        int getFaultAlertsLastWeek() {
            return faultAlertsLastWeek;
        }
    }

    // Custom functional interface returning a recommended plant maintenance action
    @FunctionalInterface
    interface MaintenanceStrategy {
        String recommendAction(Machine machine, int healthScore);
    }

    // Reads sensor telemetry for a single machine interactively from the user
    private static Machine readMachineTelemetry(Scanner scanner, int index) {
        System.out.println("\n--- Equipment Telemetry #" + index + " ---");
        System.out.print("Machine ID (e.g., CNC-01): ");
        String id = scanner.nextLine().trim();

        System.out.print("Equipment Name (e.g., Hydraulic Press): ");
        String name = scanner.nextLine().trim();

        System.out.print("Core Temperature (Celsius): ");
        double temp = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Vibration Velocity (mm/s): ");
        double vibration = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Operating Hours Since Last Overhaul: ");
        int hours = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Sensor Fault Alerts in Last 7 Days: ");
        int alerts = Integer.parseInt(scanner.nextLine().trim());

        return new Machine(id, name, temp, vibration, hours, alerts);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Industrial Predictive Maintenance Engine ===");
        System.out.print("Enter number of factory machines to inspect: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<Machine> fleet = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            fleet.add(readMachineTelemetry(scanner, i));
        }

        // ToDoubleFunction computing normalized mechanical wear index from temperature and vibration
        ToDoubleFunction<Machine> thermalVibrationIndex = m -> {
            double tempFactor = Math.max(0.0, (m.getTemperatureCelsius() - 60.0) * 1.2);
            double vibFactor = Math.max(0.0, (m.getVibrationMmPerSec() - 4.5) * 8.0);
            return tempFactor + vibFactor;
        };

        // ToIntFunction translating telemetry and wear index into a 0-100 equipment health score
        ToIntFunction<Machine> healthScoreCalculator = m -> {
            double penalty = thermalVibrationIndex.applyAsDouble(m);
            if (m.getOperatingHoursSinceService() > 1000) {
                penalty += (m.getOperatingHoursSinceService() - 1000) * 0.03;
            }
            penalty += m.getFaultAlertsLastWeek() * 6.0;
            int score = (int) Math.round(100.0 - penalty);
            return Math.max(0, Math.min(100, score));
        };

        // Primitive IntPredicates categorizing critical vs preventive thresholds without boxing
        IntPredicate requiresImmediateShutdown = score -> score < 40;
        IntPredicate requiresScheduledService = score -> score >= 40 && score < 70;

        // Function composition mapping integer health score to urgency label and shift ticket badge
        Function<Integer, String> urgencyBand = score -> {
            if (requiresImmediateShutdown.test(score)) {
                return "CRITICAL";
            } else if (requiresScheduledService.test(score)) {
                return "WARNING";
            }
            return "HEALTHY";
        };
        Function<String, String> formatWorkOrderBanner = band -> "[" + band + " PRIORITY]";
        Function<Integer, String> composedBadgePipeline = urgencyBand.andThen(formatWorkOrderBanner);

        // Custom MaintenanceStrategy deciding actionable engineering steps
        MaintenanceStrategy maintenancePlanner = (machine, score) -> {
            if (requiresImmediateShutdown.test(score)) {
                return "IMMEDIATE SHUTDOWN: Inspect bearings, cooling jacket, and sensors now.";
            } else if (requiresScheduledService.test(score)) {
                return "SCHEDULE SERVICE: Book preventive lubrication and alignment within 48 hours.";
            }
            return "NORMAL OPERATION: Continue routine shift telemetry monitoring.";
        };

        System.out.println("\n================ PREDICTIVE MAINTENANCE REPORT ================");
        int criticalCount = 0;
        for (Machine machine : fleet) {
            double wearIndex = thermalVibrationIndex.applyAsDouble(machine);
            int healthScore = healthScoreCalculator.applyAsInt(machine);
            String badge = composedBadgePipeline.apply(healthScore);
            String action = maintenancePlanner.recommendAction(machine, healthScore);

            if (requiresImmediateShutdown.test(healthScore)) {
                criticalCount++;
            }

            System.out.printf("[%s] %-18s | WearIdx: %5.1f | Health: %3d/100 | %s%n",
                    machine.getMachineId(), machine.getEquipmentName(), wearIndex, healthScore, badge);
            System.out.println("   Action: " + action);
        }

        System.out.println("---------------------------------------------------------------");
        System.out.println("Machines Inspected: " + fleet.size()
                + " | Immediate Shutdown Required: " + criticalCount);
        System.out.println("===============================================================");

        scanner.close();
    }
}
