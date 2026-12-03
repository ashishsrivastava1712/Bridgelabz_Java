/*
 * Program     : Delivery Assignment and Route Prioritization
 * Description : Filters, prioritizes, and dispatches logistics delivery orders using
 *               Predicate, Comparator, Function, and Supplier functional interfaces
 *               with user-provided delivery manifests.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class DeliveryAssignmentEngine {

    // Maximum permitted package weight for standard two-wheeler/van urban dispatch
    private static final double MAX_DISPATCH_WEIGHT_KG = 50.0;

    // Static nested model representing a logistics shipment request
    static class Delivery {
        private final String orderId;
        private final String destinationCity;
        private final double distanceKm;
        private final double weightKg;
        private final int priorityRank;
        private final boolean perishable;

        Delivery(
                String orderId,
                String destinationCity,
                double distanceKm,
                double weightKg,
                int priorityRank,
                boolean perishable) {
            this.orderId = orderId;
            this.destinationCity = destinationCity;
            this.distanceKm = distanceKm;
            this.weightKg = weightKg;
            this.priorityRank = priorityRank;
            this.perishable = perishable;
        }

        String getOrderId() {
            return orderId;
        }

        String getDestinationCity() {
            return destinationCity;
        }

        double getDistanceKm() {
            return distanceKm;
        }

        double getWeightKg() {
            return weightKg;
        }

        int getPriorityRank() {
            return priorityRank;
        }

        boolean isPerishable() {
            return perishable;
        }
    }

    // Reads one delivery request interactively from the console
    private static Delivery readDeliveryOrder(Scanner scanner, int index) {
        System.out.println("\n--- Delivery Request #" + index + " ---");
        System.out.print("Order ID (e.g., ORD-701): ");
        String orderId = scanner.nextLine().trim();

        System.out.print("Destination Location: ");
        String destination = scanner.nextLine().trim();

        System.out.print("Route Distance (km): ");
        double distance = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Package Weight (kg): ");
        double weight = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Priority Level (1 = Express, 2 = Standard, 3 = Economy): ");
        int priority = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Is Package Perishable? (true/false): ");
        boolean perishable = Boolean.parseBoolean(scanner.nextLine().trim());

        return new Delivery(orderId, destination, distance, weight, priority, perishable);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Logistics Delivery Assignment & Route Prioritization ===");
        System.out.print("Enter number of delivery orders to schedule: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<Delivery> incomingOrders = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            incomingOrders.add(readDeliveryOrder(scanner, i));
        }

        // Supplier generating sequential courier vehicle dispatch tags on demand
        AtomicInteger vehicleSequence = new AtomicInteger(100);
        Supplier<String> dispatchTagSupplier = () -> "VAN-DLV-" + vehicleSequence.incrementAndGet();

        // Predicate validating whether a shipment fits standard fleet limits
        Predicate<Delivery> withinWeightLimit = d -> d.getWeightKg() > 0 && d.getWeightKg() <= MAX_DISPATCH_WEIGHT_KG;
        Predicate<Delivery> validRouteDistance = d -> d.getDistanceKm() > 0 && d.getDistanceKm() <= 500.0;
        Predicate<Delivery> dispatchableOrder = withinWeightLimit.and(validRouteDistance);

        // Comparator prioritizing perishable items first, then urgent priority rank, then shortest distance
        Comparator<Delivery> routePriorityComparator = Comparator
                .comparing(Delivery::isPerishable).reversed()
                .thenComparingInt(Delivery::getPriorityRank)
                .thenComparingDouble(Delivery::getDistanceKm);

        // Function computing estimated delivery charge based on distance, weight, and priority
        Function<Delivery, Double> shippingCostCalculator = d -> {
            double baseCharge = 50.0 + (d.getDistanceKm() * 6.5) + (d.getWeightKg() * 4.0);
            if (d.getPriorityRank() == 1) {
                baseCharge *= 1.35;
            }
            if (d.isPerishable()) {
                baseCharge += 80.0;
            }
            return baseCharge;
        };

        // Partition orders into dispatchable and held-for-freight lists
        List<Delivery> readyForDispatch = new ArrayList<>();
        List<Delivery> heldOrders = new ArrayList<>();
        for (Delivery order : incomingOrders) {
            if (dispatchableOrder.test(order)) {
                readyForDispatch.add(order);
            } else {
                heldOrders.add(order);
            }
        }

        // Sort eligible orders according to the multi-key route comparator
        readyForDispatch.sort(routePriorityComparator);

        System.out.println("\n================ PRIORITIZED DISPATCH MANIFEST ================");
        int stopNumber = 1;
        for (Delivery order : readyForDispatch) {
            String vehicleTag = dispatchTagSupplier.get();
            double cost = shippingCostCalculator.apply(order);
            System.out.printf("Stop #%d | %s | [%s] -> %-14s | Dist: %5.1f km | Wt: %4.1f kg | P%d %s | INR %.2f%n",
                    stopNumber++,
                    vehicleTag,
                    order.getOrderId(),
                    order.getDestinationCity(),
                    order.getDistanceKm(),
                    order.getWeightKg(),
                    order.getPriorityRank(),
                    order.isPerishable() ? "[PERISHABLE]" : "",
                    cost);
        }

        if (!heldOrders.isEmpty()) {
            System.out.println("\nHeld Orders (Require Heavy Freight / Manual Review):");
            for (Delivery held : heldOrders) {
                System.out.printf("   - [%s] %s (Weight: %.1f kg, Distance: %.1f km)%n",
                        held.getOrderId(), held.getDestinationCity(), held.getWeightKg(), held.getDistanceKm());
            }
        }
        System.out.println("===============================================================");

        scanner.close();
    }
}
