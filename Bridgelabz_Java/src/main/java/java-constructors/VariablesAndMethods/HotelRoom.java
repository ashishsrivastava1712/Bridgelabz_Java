/*
 * Program     : Hotel Room Booking Management
 * Description : Represents a hotel room reservation with room number, category,
 *               nightly rate, and nights stayed, computing stay charges with
 *               hospitality tax and displaying a formatted folio.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.variablesandmethods;

import java.util.Scanner;

public class HotelRoom {

    // Instance variables storing room booking details
    private int roomNumber;
    private String roomCategory;
    private double nightlyRate;
    private int nightsBooked;

    // Constructor initializing reservation attributes
    public HotelRoom(int roomNumber, String roomCategory, double nightlyRate, int nightsBooked) {
        this.roomNumber = roomNumber;
        this.roomCategory = roomCategory;
        this.nightlyRate = Math.max(0.0, nightlyRate);
        this.nightsBooked = Math.max(1, nightsBooked);
    }

    // Computes base room charge before taxes
    public double calculateBaseStayCost() {
        return nightlyRate * nightsBooked;
    }

    // Computes total payable bill including 12% hospitality GST
    public double calculateTotalBill() {
        double baseCost = calculateBaseStayCost();
        return baseCost + (baseCost * 0.12);
    }

    // Displays formatted hotel reservation summary
    public void printReservationSummary() {
        double baseCost = calculateBaseStayCost();
        double taxAmount = baseCost * 0.12;

        System.out.println("\n===== Hotel Room Folio =====");
        System.out.println("Room Number   : " + roomNumber);
        System.out.println("Room Category : " + roomCategory);
        System.out.printf("Nightly Rate  : Rs. %.2f%n", nightlyRate);
        System.out.println("Nights Booked : " + nightsBooked);
        System.out.printf("Room Subtotal : Rs. %.2f%n", baseCost);
        System.out.printf("GST (12%%)     : Rs. %.2f%n", taxAmount);
        System.out.printf("Grand Total   : Rs. %.2f%n", calculateTotalBill());
        System.out.println("============================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read room reservation details from user
        System.out.print("Enter Room Number: ");
        int number = scanner.nextInt();
        scanner.nextLine(); // Clear newline after numeric read

        System.out.print("Enter Room Type (Standard / Deluxe / Suite): ");
        String category = scanner.nextLine().trim();

        System.out.print("Enter Price per Night (Rs.): ");
        double rate = scanner.nextDouble();

        System.out.print("Enter Number of Nights Booked: ");
        int nights = scanner.nextInt();

        // Build HotelRoom object and display bill
        HotelRoom booking = new HotelRoom(number, category, rate, nights);
        booking.printReservationSummary();

        scanner.close();
    }
}
