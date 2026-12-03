/*
 * Program     : Intelligent Flight Disruption and Passenger Reallocation System
 * Description : Reallocates disrupted passengers from cancelled flights onto optimal
 *               alternate flights using custom functional interfaces, BiFunction,
 *               Predicate, Comparator, BinaryOperator, Supplier, Optional, and Stream API.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class FlightDisruptionSystem {

    // Static nested model representing a passenger impacted by a flight cancellation
    static class Passenger {
        private final String passengerId;
        private final String fullName;
        private final String loyaltyTier;
        private final String destination;
        private final String cabinClass;
        private final boolean hasConnectingFlight;
        private final boolean specialAssistance;

        Passenger(
                String passengerId,
                String fullName,
                String loyaltyTier,
                String destination,
                String cabinClass,
                boolean hasConnectingFlight,
                boolean specialAssistance) {
            this.passengerId = passengerId;
            this.fullName = fullName;
            this.loyaltyTier = loyaltyTier;
            this.destination = destination;
            this.cabinClass = cabinClass;
            this.hasConnectingFlight = hasConnectingFlight;
            this.specialAssistance = specialAssistance;
        }

        String getPassengerId() {
            return passengerId;
        }

        String getFullName() {
            return fullName;
        }

        String getLoyaltyTier() {
            return loyaltyTier;
        }

        String getDestination() {
            return destination;
        }

        String getCabinClass() {
            return cabinClass;
        }

        boolean hasConnectingFlight() {
            return hasConnectingFlight;
        }

        boolean needsSpecialAssistance() {
            return specialAssistance;
        }
    }

    // Static nested model representing an available alternate flight
    static class Flight {
        private final String flightCode;
        private final String destination;
        private final String cabinSupported;
        private final int departureDelayHours;
        private int availableSeats;
        private final double rebookingCost;

        Flight(
                String flightCode,
                String destination,
                String cabinSupported,
                int departureDelayHours,
                int availableSeats,
                double rebookingCost) {
            this.flightCode = flightCode;
            this.destination = destination;
            this.cabinSupported = cabinSupported;
            this.departureDelayHours = departureDelayHours;
            this.availableSeats = availableSeats;
            this.rebookingCost = rebookingCost;
        }

        String getFlightCode() {
            return flightCode;
        }

        String getDestination() {
            return destination;
        }

        String getCabinSupported() {
            return cabinSupported;
        }

        int getDepartureDelayHours() {
            return departureDelayHours;
        }

        int getAvailableSeats() {
            return availableSeats;
        }

        double getRebookingCost() {
            return rebookingCost;
        }

        void reserveOneSeat() {
            if (availableSeats > 0) {
                availableSeats--;
            }
        }
    }

    // Static nested model capturing the final reallocation outcome for one passenger
    static class Reallocation {
        private final String confirmationCode;
        private final Passenger passenger;
        private final Flight assignedFlight;
        private final int priorityScore;
        private final double compensationAmount;

        Reallocation(
                String confirmationCode,
                Passenger passenger,
                Flight assignedFlight,
                int priorityScore,
                double compensationAmount) {
            this.confirmationCode = confirmationCode;
            this.passenger = passenger;
            this.assignedFlight = assignedFlight;
            this.priorityScore = priorityScore;
            this.compensationAmount = compensationAmount;
        }

        String getConfirmationCode() {
            return confirmationCode;
        }

        Passenger getPassenger() {
            return passenger;
        }

        Flight getAssignedFlight() {
            return assignedFlight;
        }

        int getPriorityScore() {
            return priorityScore;
        }

        double getCompensationAmount() {
            return compensationAmount;
        }

        boolean isRebooked() {
            return assignedFlight != null;
        }
    }

    // Custom functional interface computing a passenger's disruption priority score
    @FunctionalInterface
    interface PassengerPriorityPolicy {
        int evaluatePriority(Passenger passenger);
    }

    // Custom functional interface testing whether a flight can accommodate a passenger
    @FunctionalInterface
    interface FlightMatcher {
        boolean isSuitable(Passenger passenger, Flight flight);
    }

    // Reads impacted passengers interactively from console input
    private static List<Passenger> readPassengers(Scanner scanner, int count) {
        List<Passenger> passengers = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Disrupted Passenger #" + i + " ---");
            System.out.print("Passenger ID (e.g., PAX-01): ");
            String id = scanner.nextLine().trim();

            System.out.print("Full Name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Loyalty Tier (PLATINUM / GOLD / SILVER / NONE): ");
            String tier = scanner.nextLine().trim().toUpperCase();

            System.out.print("Destination Airport Code (e.g., DEL, LHR, DXB): ");
            String dest = scanner.nextLine().trim().toUpperCase();

            System.out.print("Booked Cabin Class (BUSINESS / ECONOMY): ");
            String cabin = scanner.nextLine().trim().toUpperCase();

            System.out.print("Has Tight Connecting Flight? (true/false): ");
            boolean connecting = Boolean.parseBoolean(scanner.nextLine().trim());

            System.out.print("Requires Special Assistance? (true/false): ");
            boolean assistance = Boolean.parseBoolean(scanner.nextLine().trim());

            passengers.add(new Passenger(id, name, tier, dest, cabin, connecting, assistance));
        }
        return passengers;
    }

    // Reads alternate recovery flights interactively from console input
    private static List<Flight> readAlternateFlights(Scanner scanner, int count) {
        List<Flight> flights = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Alternate Flight #" + i + " ---");
            System.out.print("Flight Code (e.g., AI-402): ");
            String code = scanner.nextLine().trim().toUpperCase();

            System.out.print("Destination Airport Code (e.g., DEL, LHR, DXB): ");
            String dest = scanner.nextLine().trim().toUpperCase();

            System.out.print("Supported Cabin (BUSINESS / ECONOMY / ALL): ");
            String cabin = scanner.nextLine().trim().toUpperCase();

            System.out.print("Departure Delay Compared to Original (hours): ");
            int delayHours = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Available Seats: ");
            int seats = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Airline Rebooking Cost per Seat (INR): ");
            double cost = Double.parseDouble(scanner.nextLine().trim());

            flights.add(new Flight(code, dest, cabin, delayHours, seats, cost));
        }
        return flights;
    }

    // Calculates base loyalty score for a passenger's frequent-flyer tier
    private static int resolveTierPoints(String tier) {
        switch (tier.toUpperCase()) {
            case "PLATINUM":
                return 50;
            case "GOLD":
                return 35;
            case "SILVER":
                return 20;
            default:
                return 5;
        }
    }

    // Prints complete passenger reallocation outcomes and aggregate cost statistics
    private static void printReallocationSummary(
            List<Reallocation> results,
            BinaryOperator<Double> costSummer) {

        System.out.println("\n================ PASSENGER REALLOCATION MANIFEST ================");
        for (Reallocation record : results) {
            Passenger pax = record.getPassenger();
            if (record.isRebooked()) {
                Flight f = record.getAssignedFlight();
                System.out.printf("[%s] %-14s (Score: %3d) -> Rebooked on %-7s | Delay: %2dh | Voucher: INR %.2f | Ref: %s%n",
                        pax.getPassengerId(),
                        pax.getFullName(),
                        record.getPriorityScore(),
                        f.getFlightCode(),
                        f.getDepartureDelayHours(),
                        record.getCompensationAmount(),
                        record.getConfirmationCode());
            } else {
                System.out.printf("[%s] %-14s (Score: %3d) -> STANDBY / HOTEL STAY | Voucher: INR %.2f | Ref: %s%n",
                        pax.getPassengerId(),
                        pax.getFullName(),
                        record.getPriorityScore(),
                        record.getCompensationAmount(),
                        record.getConfirmationCode());
            }
        }

        long rebookedCount = results.stream().filter(Reallocation::isRebooked).count();
        double totalCompensation = results.stream()
                .map(Reallocation::getCompensationAmount)
                .reduce(0.0, costSummer);

        System.out.println("-----------------------------------------------------------------");
        System.out.println("Rebooked Successfully : " + rebookedCount + " / " + results.size());
        System.out.println("Hotel Standby Needed  : " + (results.size() - rebookedCount));
        System.out.printf("Total Compensation    : INR %.2f%n", totalCompensation);
        System.out.println("=================================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Intelligent Flight Disruption & Passenger Reallocation ===");
        System.out.print("Enter number of disrupted passengers: ");
        int passengerCount = Integer.parseInt(scanner.nextLine().trim());
        List<Passenger> passengers = readPassengers(scanner, passengerCount);

        System.out.print("\nEnter number of available alternate flights: ");
        int flightCount = Integer.parseInt(scanner.nextLine().trim());
        List<Flight> alternateFlights = readAlternateFlights(scanner, flightCount);

        // Custom functional interface evaluating numeric priority score for each passenger
        PassengerPriorityPolicy priorityPolicy = pax -> {
            int score = resolveTierPoints(pax.getLoyaltyTier());
            if (pax.getCabinClass().equalsIgnoreCase("BUSINESS")) {
                score += 25;
            }
            if (pax.hasConnectingFlight()) {
                score += 20;
            }
            if (pax.needsSpecialAssistance()) {
                score += 15;
            }
            return score;
        };

        // Predicate verifying seat inventory on candidate recovery flights
        Predicate<Flight> hasOpenSeat = flight -> flight.getAvailableSeats() > 0;

        // Custom functional interface validating destination, seat availability, and cabin compatibility
        FlightMatcher flightMatcher = (pax, flight) ->
                hasOpenSeat.test(flight)
                        && flight.getDestination().equalsIgnoreCase(pax.getDestination())
                        && (flight.getCabinSupported().equalsIgnoreCase("ALL")
                        || flight.getCabinSupported().equalsIgnoreCase(pax.getCabinClass()));

        // Supplier creating unique rebooking reference codes
        AtomicInteger refCounter = new AtomicInteger(5000);
        Supplier<String> bookingCodeSupplier = () -> "REBK-" + refCounter.incrementAndGet();

        // BiFunction computing disruption voucher compensation from passenger tier and delay hours
        BiFunction<Passenger, Integer, Double> baseCompensationCalc = (pax, delayHours) -> {
            double hourlyRate = pax.getCabinClass().equalsIgnoreCase("BUSINESS") ? 1500.0 : 800.0;
            return delayHours > 2 ? delayHours * hourlyRate : 0.0;
        };

        // Function composition capping single-passenger voucher at INR 15,000
        Function<Double, Double> capVoucher = amount -> Math.min(15000.0, amount);
        Function<Double, Double> addMealStipend = amount -> amount > 0 ? amount + 500.0 : 0.0;
        Function<Double, Double> finalCompensationPipeline = addMealStipend.andThen(capVoucher);

        // Sort passengers highest priority first using Stream API and Comparator
        List<Passenger> prioritizedQueue = passengers.stream()
                .sorted(Comparator.comparingInt(priorityPolicy::evaluatePriority).reversed())
                .collect(Collectors.toList());

        // Allocate the lowest-delay, lowest-cost suitable alternate flight to each passenger
        List<Reallocation> outcomes = new ArrayList<>();
        for (Passenger pax : prioritizedQueue) {
            int priorityScore = priorityPolicy.evaluatePriority(pax);

            Optional<Flight> bestOption = alternateFlights.stream()
                    .filter(flight -> flightMatcher.isSuitable(pax, flight))
                    .min(Comparator.comparingInt(Flight::getDepartureDelayHours)
                            .thenComparingDouble(Flight::getRebookingCost));

            if (bestOption.isPresent()) {
                Flight chosen = bestOption.get();
                chosen.reserveOneSeat();
                double rawComp = baseCompensationCalc.apply(pax, chosen.getDepartureDelayHours());
                double finalComp = finalCompensationPipeline.apply(rawComp);
                outcomes.add(new Reallocation(
                        bookingCodeSupplier.get(), pax, chosen, priorityScore, finalComp));
            } else {
                // Passenger placed on hotel standby with standard overnight compensation
                double standbyVoucher = finalCompensationPipeline.apply(baseCompensationCalc.apply(pax, 12));
                outcomes.add(new Reallocation(
                        bookingCodeSupplier.get(), pax, null, priorityScore, standbyVoucher));
            }
        }

        BinaryOperator<Double> costSummer = Double::sum;
        printReallocationSummary(outcomes, costSummer);
        scanner.close();
    }
}
