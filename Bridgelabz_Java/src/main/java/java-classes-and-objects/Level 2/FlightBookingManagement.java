/*
 * Program     : Flight Seat Booking Management
 * Description : Simulates airline flight scheduling and seat reservation through an
 *               encapsulated FlightSchedule class with seat validation, booking updates,
 *               and formatted flight manifest reporting.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class FlightBookingManagement {

    // Encapsulated model representing a scheduled commercial flight
    static class FlightSchedule {
        private final String flightCode;
        private final String carrierName;
        private final String destinationCity;
        private final String departureTime;
        private int openSeats;

        // Initializes flight metadata and initial available seat capacity
        public FlightSchedule(String flightCode, String carrierName, String destinationCity,
                              String departureTime, int openSeats) {
            this.flightCode = flightCode;
            this.carrierName = carrierName;
            this.destinationCity = destinationCity;
            this.departureTime = departureTime;
            this.openSeats = Math.max(openSeats, 0);
        }

        public String getFlightCode() {
            return flightCode;
        }

        public String getCarrierName() {
            return carrierName;
        }

        public String getDestinationCity() {
            return destinationCity;
        }

        public String getDepartureTime() {
            return departureTime;
        }

        public int getOpenSeats() {
            return openSeats;
        }

        // Reserves the requested number of seats if sufficient capacity remains
        public boolean reserveSeats(int requestedCount) {
            if (requestedCount <= 0) {
                System.out.println("Booking failed: requested seat count must be positive.");
                return false;
            }
            if (requestedCount > openSeats) {
                System.out.println("Booking failed: only " + openSeats + " seat(s) remaining.");
                return false;
            }
            openSeats -= requestedCount;
            System.out.println("Confirmed: " + requestedCount + " seat(s) booked on flight " + flightCode + ".");
            return true;
        }

        // Releases previously booked seats back into available inventory
        public void cancelSeats(int releasedCount) {
            if (releasedCount > 0) {
                openSeats += releasedCount;
                System.out.println("Cancelled: " + releasedCount + " seat(s) restored to flight " + flightCode + ".");
            }
        }

        // Displays formatted flight schedule and real-time seat availability
        public void displayFlightInfo() {
            System.out.println("\n=========== FLIGHT MANIFEST ===========");
            System.out.println("Flight ID       : " + flightCode);
            System.out.println("Airline         : " + carrierName);
            System.out.println("Destination     : " + destinationCity);
            System.out.println("Departure Time  : " + departureTime);
            System.out.println("Available Seats : " + openSeats);
            System.out.println("=======================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Airline Flight Reservation Desk ===");
        // Prompt user for flight schedule information
        System.out.print("Enter Flight ID (e.g., AI-402): ");
        String flightId = scanner.nextLine().trim();

        System.out.print("Enter Airline Name: ");
        String airline = scanner.nextLine().trim();

        System.out.print("Enter Destination City: ");
        String destination = scanner.nextLine().trim();

        System.out.print("Enter Departure Time (e.g., 14:30 IST): ");
        String departure = scanner.nextLine().trim();

        System.out.print("Enter Initial Available Seats: ");
        int seats = scanner.nextInt();

        FlightSchedule flight = new FlightSchedule(flightId, airline, destination, departure, seats);
        flight.displayFlightInfo();

        // Allow user to attempt seat booking interactively
        System.out.print("\nHow many seats would you like to book? ");
        int toBook = scanner.nextInt();
        flight.reserveSeats(toBook);

        // Print updated flight manifest after reservation attempt
        flight.displayFlightInfo();
        scanner.close();
    }
}
