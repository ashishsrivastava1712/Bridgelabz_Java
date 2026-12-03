/*
 * Program     : Dynamic Network Traffic Policy Engine
 * Description : Allocates and throttles telecom subscriber bandwidth during peak traffic
 *               using BiFunction, BinaryOperator, Predicate, Function composition, and a
 *               custom BandwidthPolicy functional interface driven by user input.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;

public class BandwidthPolicyEngine {

    // Minimum guaranteed floor speed in Mbps to preserve basic connectivity
    private static final double MINIMUM_FLOOR_MBPS = 10.0;

    // Static nested model representing a broadband/mobile telecom subscriber
    static class Subscriber {
        private final String subscriberId;
        private final String name;
        private final String planTier;
        private final double baseSpeedMbps;
        private final double dataUsedGb;
        private final double monthlyCapGb;

        Subscriber(
                String subscriberId,
                String name,
                String planTier,
                double baseSpeedMbps,
                double dataUsedGb,
                double monthlyCapGb) {
            this.subscriberId = subscriberId;
            this.name = name;
            this.planTier = planTier;
            this.baseSpeedMbps = baseSpeedMbps;
            this.dataUsedGb = dataUsedGb;
            this.monthlyCapGb = monthlyCapGb;
        }

        String getSubscriberId() {
            return subscriberId;
        }

        String getName() {
            return name;
        }

        String getPlanTier() {
            return planTier;
        }

        double getBaseSpeedMbps() {
            return baseSpeedMbps;
        }

        double getDataUsedGb() {
            return dataUsedGb;
        }

        double getMonthlyCapGb() {
            return monthlyCapGb;
        }

        double getUsagePercentage() {
            return monthlyCapGb > 0 ? (dataUsedGb / monthlyCapGb) * 100.0 : 100.0;
        }
    }

    // Custom functional interface calculating allocated speed given a subscriber and network load factor
    @FunctionalInterface
    interface BandwidthPolicy {
        double computeAllocatedMbps(Subscriber subscriber, double congestionPercent);
    }

    // Reads one subscriber's telecom profile interactively from the console
    private static Subscriber readSubscriber(Scanner scanner, int number) {
        System.out.println("\n--- Subscriber #" + number + " ---");
        System.out.print("Subscriber ID (e.g., SUB-301): ");
        String id = scanner.nextLine().trim();

        System.out.print("Subscriber Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Plan Tier (ENTERPRISE / PREMIUM / STANDARD): ");
        String tier = scanner.nextLine().trim().toUpperCase();

        System.out.print("Subscribed Base Speed (Mbps): ");
        double baseSpeed = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Data Consumed This Cycle (GB): ");
        double usedGb = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Monthly Fair-Usage Cap (GB): ");
        double capGb = Double.parseDouble(scanner.nextLine().trim());

        return new Subscriber(id, name, tier, baseSpeed, usedGb, capGb);
    }

    // Evaluates and prints the live bandwidth allocation table across all subscribers
    private static void evaluateNetworkTraffic(
            List<Subscriber> subscribers,
            double congestionPercent,
            BandwidthPolicy peakPolicy,
            Function<Double, Double> qosStabilizerPipeline,
            BinaryOperator<Double> totalCapacityAggregator) {

        System.out.println("\n================ NETWORK BANDWIDTH ALLOCATION REPORT ================");
        System.out.printf("Current Cell-Tower Congestion: %.1f%%%n", congestionPercent);
        System.out.println("---------------------------------------------------------------------");

        double totalAllocatedMbps = 0.0;
        for (Subscriber sub : subscribers) {
            // Apply custom policy followed by composed QoS floor/rounding pipeline
            double rawMbps = peakPolicy.computeAllocatedMbps(sub, congestionPercent);
            double finalMbps = qosStabilizerPipeline.apply(rawMbps);
            totalAllocatedMbps = totalCapacityAggregator.apply(totalAllocatedMbps, finalMbps);

            String status = finalMbps < sub.getBaseSpeedMbps() ? "THROTTLED" : "FULL-SPEED";
            System.out.printf("[%s] %-14s | %-10s | Usage: %5.1f%% | Base: %6.1f | Alloc: %6.1f Mbps (%s)%n",
                    sub.getSubscriberId(),
                    sub.getName(),
                    sub.getPlanTier(),
                    sub.getUsagePercentage(),
                    sub.getBaseSpeedMbps(),
                    finalMbps,
                    status);
        }

        System.out.println("---------------------------------------------------------------------");
        System.out.printf("Total Active Tower Throughput Allocated: %.2f Mbps%n", totalAllocatedMbps);
        System.out.println("=====================================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Dynamic Network Traffic & Bandwidth Policy Engine ===");
        System.out.print("Enter current peak-hour network congestion percentage (0-100): ");
        double congestionPercent = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Enter number of subscribers connected: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<Subscriber> subscribers = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            subscribers.add(readSubscriber(scanner, i));
        }

        // Predicates classifying subscriber plan priority and fair-usage threshold breaches
        Predicate<Subscriber> isEnterprise = s -> s.getPlanTier().equalsIgnoreCase("ENTERPRISE");
        Predicate<Subscriber> exceededFupCap = s -> s.getDataUsedGb() >= s.getMonthlyCapGb();
        Predicate<Subscriber> nearFupCap = s -> s.getUsagePercentage() >= 80.0 && !exceededFupCap.test(s);

        // BiFunction calculating dynamic scaling multiplier based on subscriber profile and tower load
        BiFunction<Subscriber, Double, Double> throttleFactorResolver = (sub, congestion) -> {
            if (isEnterprise.test(sub)) {
                return congestion > 85.0 ? 0.90 : 1.00;
            }
            double multiplier = 1.0;
            if (exceededFupCap.test(sub)) {
                multiplier *= 0.35;
            } else if (nearFupCap.test(sub)) {
                multiplier *= 0.70;
            }
            if (congestion >= 75.0) {
                multiplier *= sub.getPlanTier().equalsIgnoreCase("PREMIUM") ? 0.80 : 0.60;
            } else if (congestion >= 50.0) {
                multiplier *= 0.85;
            }
            return multiplier;
        };

        // Custom BandwidthPolicy functional interface applying the resolved scaling factor
        BandwidthPolicy peakPolicy =
                (sub, load) -> sub.getBaseSpeedMbps() * throttleFactorResolver.apply(sub, load);

        // Composed Functions enforcing minimum SLA floor and rounding to one decimal place
        Function<Double, Double> enforceFloorSpeed = speed -> Math.max(MINIMUM_FLOOR_MBPS, speed);
        Function<Double, Double> roundToOneDecimal = speed -> Math.round(speed * 10.0) / 10.0;
        Function<Double, Double> qosStabilizerPipeline = enforceFloorSpeed.andThen(roundToOneDecimal);

        // BinaryOperator summing total allocated bandwidth across subscribers
        BinaryOperator<Double> capacitySummer = Double::sum;

        evaluateNetworkTraffic(
                subscribers, congestionPercent, peakPolicy, qosStabilizerPipeline, capacitySummer);

        scanner.close();
    }
}
