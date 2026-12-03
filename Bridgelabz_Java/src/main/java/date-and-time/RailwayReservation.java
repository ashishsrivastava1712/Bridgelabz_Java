/*
 * Program     : Smart Railway Reservation & Multi-Train Journey Planner
 * Description : Validates multi-leg railway itineraries with station continuity, minimum
 *               transfer layover buffers, chronological ordering, and full travel vs.
 *               waiting time analytics using LocalDateTime, Duration, and Comparator.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class RailwayReservation {

    // Minimum safe interchange buffer (in minutes) required when switching trains at a junction
    private static final long MIN_TRANSFER_MINUTES = 30L;

    // Maximum recommended layover before flagging an unusually long wait
    private static final long LONG_LAYOVER_HOURS = 6L;

    // Formatters for input parsing and itinerary tables
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("dd-MMM HH:mm");

    // Static nested model representing a single train leg
    static class TrainSchedule {
        private final String trainNumber;
        private final String trainName;
        private final String originStation;
        private final String destinationStation;
        private final LocalDateTime departureTime;
        private final LocalDateTime arrivalTime;

        TrainSchedule(
                String trainNumber,
                String trainName,
                String originStation,
                String destinationStation,
                LocalDateTime departureTime,
                LocalDateTime arrivalTime) {
            this.trainNumber = trainNumber;
            this.trainName = trainName;
            this.originStation = originStation;
            this.destinationStation = destinationStation;
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
        }

        String getTrainNumber() {
            return trainNumber;
        }

        String getTrainName() {
            return trainName;
        }

        String getOriginStation() {
            return originStation;
        }

        String getDestinationStation() {
            return destinationStation;
        }

        LocalDateTime getDepartureTime() {
            return departureTime;
        }

        LocalDateTime getArrivalTime() {
            return arrivalTime;
        }

        // Returns on-board duration for this train leg
        Duration getTravelDuration() {
            return Duration.between(departureTime, arrivalTime);
        }

        // Checks whether arrival occurs strictly after departure
        boolean isChronologicallyValid() {
            return arrivalTime.isAfter(departureTime);
        }
    }

    // Sorts train legs in ascending order of departure timestamp
    private static List<TrainSchedule> sortByDeparture(List<TrainSchedule> legs) {
        List<TrainSchedule> ordered = new ArrayList<>(legs);
        ordered.sort(Comparator.comparing(TrainSchedule::getDepartureTime));
        return ordered;
    }

    // Calculates waiting layover between the arrival of leg A and departure of leg B
    private static Duration computeLayover(TrainSchedule firstLeg, TrainSchedule nextLeg) {
        return Duration.between(firstLeg.getArrivalTime(), nextLeg.getDepartureTime());
    }

    // Checks whether two consecutive legs match stations and satisfy the minimum transfer buffer
    private static String validateTransfer(TrainSchedule firstLeg, TrainSchedule nextLeg) {
        if (!firstLeg.getDestinationStation().equalsIgnoreCase(nextLeg.getOriginStation())) {
            return "STATION MISMATCH (" + firstLeg.getDestinationStation()
                    + " != " + nextLeg.getOriginStation() + ")";
        }

        Duration layover = computeLayover(firstLeg, nextLeg);
        if (layover.isNegative()) {
            return "IMPOSSIBLE (Next train departs before arrival)";
        }
        if (layover.toMinutes() < MIN_TRANSFER_MINUTES) {
            return "TIGHT CONNECTION (Only " + layover.toMinutes() + " mins; minimum "
                    + MIN_TRANSFER_MINUTES + " mins required)";
        }
        if (layover.toHours() >= LONG_LAYOVER_HOURS) {
            return "VALID (Long layover: " + formatDuration(layover) + ")";
        }
        return "VALID (Comfortable transfer: " + formatDuration(layover) + ")";
    }

    // Formats any Duration into "Xd Yh Zm" or "Xh Ym"
    private static String formatDuration(Duration duration) {
        long totalMinutes = Math.abs(duration.toMinutes());
        long days = totalMinutes / (24 * 60);
        long hours = (totalMinutes % (24 * 60)) / 60;
        long minutes = totalMinutes % 60;
        if (days > 0) {
            return String.format("%dd %02dh %02dm", days, hours, minutes);
        }
        return String.format("%dh %02dm", hours, minutes);
    }

    // Builds a realistic multi-train journey across India (Delhi -> Nagpur -> Bengaluru)
    private static List<TrainSchedule> loadSampleJourney() {
        List<TrainSchedule> legs = new ArrayList<>();
        legs.add(new TrainSchedule(
                "12430", "Rajdhani Express", "New Delhi", "Nagpur",
                LocalDateTime.of(2026, 10, 22, 16, 15),
                LocalDateTime.of(2026, 10, 23, 6, 40)));
        legs.add(new TrainSchedule(
                "12628", "Karnataka Express", "Nagpur", "Secunderabad",
                LocalDateTime.of(2026, 10, 23, 8, 5),
                LocalDateTime.of(2026, 10, 23, 17, 15)));
        legs.add(new TrainSchedule(
                "12785", "Kacheguda SF Express", "Secunderabad", "Bengaluru",
                LocalDateTime.of(2026, 10, 23, 19, 0),
                LocalDateTime.of(2026, 10, 24, 6, 25)));
        return legs;
    }

    // Collects custom multi-train legs from user input
    private static List<TrainSchedule> readCustomJourney(Scanner scanner, int legCount) {
        List<TrainSchedule> legs = new ArrayList<>();
        for (int i = 1; i <= legCount; i++) {
            System.out.println("\n--- Train Leg #" + i + " ---");
            System.out.print("Train Number: ");
            String number = scanner.nextLine().trim();

            System.out.print("Train Name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Origin Station: ");
            String origin = scanner.nextLine().trim();

            System.out.print("Destination Station: ");
            String destination = scanner.nextLine().trim();

            System.out.print("Departure (yyyy-MM-dd HH:mm): ");
            String depText = scanner.nextLine().trim();

            System.out.print("Arrival (yyyy-MM-dd HH:mm): ");
            String arrText = scanner.nextLine().trim();

            try {
                LocalDateTime dep = LocalDateTime.parse(depText, INPUT_FORMAT);
                LocalDateTime arr = LocalDateTime.parse(arrText, INPUT_FORMAT);
                TrainSchedule leg = new TrainSchedule(number, name, origin, destination, dep, arr);
                if (!leg.isChronologicallyValid()) {
                    System.out.println("Warning: Arrival is not after departure; skipping leg.");
                } else {
                    legs.add(leg);
                }
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid timestamp format; skipping leg.");
            }
        }
        return legs;
    }

    // Evaluates and prints the complete multi-train itinerary and duration metrics
    private static void printJourneyPlan(String passengerName, List<TrainSchedule> rawLegs) {
        if (rawLegs.isEmpty()) {
            System.out.println("No valid train legs available to plan a journey.");
            return;
        }

        List<TrainSchedule> legs = sortByDeparture(rawLegs);
        Duration totalOnBoard = Duration.ZERO;
        Duration totalLayover = Duration.ZERO;
        boolean allConnectionsValid = true;

        System.out.println("\n================= MULTI-TRAIN JOURNEY PLAN =================");
        System.out.println("Passenger : " + passengerName);
        System.out.println("Route     : " + legs.get(0).getOriginStation()
                + " -> " + legs.get(legs.size() - 1).getDestinationStation());
        System.out.println("------------------------------------------------------------");

        for (int i = 0; i < legs.size(); i++) {
            TrainSchedule leg = legs.get(i);
            Duration rideTime = leg.getTravelDuration();
            totalOnBoard = totalOnBoard.plus(rideTime);

            System.out.printf("Leg %d: [%s] %s%n", i + 1, leg.getTrainNumber(), leg.getTrainName());
            System.out.printf("       %s (%s)  --->  %s (%s)  | Ride: %s%n",
                    leg.getOriginStation(), leg.getDepartureTime().format(DISPLAY_FORMAT),
                    leg.getDestinationStation(), leg.getArrivalTime().format(DISPLAY_FORMAT),
                    formatDuration(rideTime));

            // Validate connection to the subsequent train if one exists
            if (i < legs.size() - 1) {
                TrainSchedule nextLeg = legs.get(i + 1);
                String status = validateTransfer(leg, nextLeg);
                Duration wait = computeLayover(leg, nextLeg);
                if (!wait.isNegative()) {
                    totalLayover = totalLayover.plus(wait);
                }
                if (!status.startsWith("VALID")) {
                    allConnectionsValid = false;
                }
                System.out.println("       Transfer Status : " + status);
            }
        }

        Duration endToEndSpan = Duration.between(
                legs.get(0).getDepartureTime(), legs.get(legs.size() - 1).getArrivalTime());

        System.out.println("------------------------------------------------------------");
        System.out.println("Total On-Board Time : " + formatDuration(totalOnBoard));
        System.out.println("Total Layover Time  : " + formatDuration(totalLayover));
        System.out.println("End-to-End Duration : " + formatDuration(endToEndSpan));
        System.out.println("Itinerary Verdict   : "
                + (allConnectionsValid ? "CONFIRMED & FEASIBLE" : "ACTION REQUIRED (Check transfer warnings)"));
        System.out.println("============================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Smart Railway Reservation & Multi-Train Journey Planner ===");
        System.out.print("Enter Passenger Name: ");
        String passengerName = scanner.nextLine().trim();

        System.out.print("Enter number of train legs (0 to preview sample 3-train route): ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<TrainSchedule> journeyLegs = (count <= 0)
                ? loadSampleJourney()
                : readCustomJourney(scanner, count);

        printJourneyPlan(passengerName, journeyLegs);
        scanner.close();
    }
}
