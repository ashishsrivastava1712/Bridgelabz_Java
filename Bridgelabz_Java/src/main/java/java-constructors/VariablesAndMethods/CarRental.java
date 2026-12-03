/*
 * Program     : Car Rental Cost Calculator
 * Description : Models a vehicle rental booking with rental ID, customer name,
 *               car model, duration in days, and daily tariff, computing total
 *               rental charges including multi-day discounts.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.variablesandmethods;

import java.util.Scanner;

public class CarRental {

    // Instance fields storing booking details
    private String bookingId;
    private String customerName;
    private String vehicleModel;
    private int rentalDays;
    private double dailyTariff;

    // Constructor initializing a new rental booking
    public CarRental(String bookingId, String customerName, String vehicleModel,
                     int rentalDays, double dailyTariff) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.vehicleModel = vehicleModel;
        this.rentalDays = Math.max(1, rentalDays);
        this.dailyTariff = Math.max(0.0, dailyTariff);
    }

    // Calculates discount for extended bookings (10% off for 7+ days)
    public double calculateDiscount() {
        double grossCost = rentalDays * dailyTariff;
        return rentalDays >= 7 ? grossCost * 0.10 : 0.0;
    }

    // Computes net payable rental amount after applying eligible discount
    public double calculateTotalCost() {
        return (rentalDays * dailyTariff) - calculateDiscount();
    }

    // Displays formatted booking invoice on the console
    public void showRentalInvoice() {
        double gross = rentalDays * dailyTariff;
        double discount = calculateDiscount();

        System.out.println("\n===== Car Rental Invoice =====");
        System.out.println("Booking ID    : " + bookingId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Car Model     : " + vehicleModel);
        System.out.println("Duration      : " + rentalDays + " day(s)");
        System.out.printf("Daily Tariff  : Rs. %.2f%n", dailyTariff);
        System.out.printf("Gross Charge  : Rs. %.2f%n", gross);
        System.out.printf("Discount      : Rs. %.2f%n", discount);
        System.out.printf("Total Payable : Rs. %.2f%n", calculateTotalCost());
        System.out.println("==============================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Gather rental booking inputs from user
        System.out.print("Enter Rental Booking ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Customer Name: ");
        String customer = scanner.nextLine().trim();

        System.out.print("Enter Car Model: ");
        String model = scanner.nextLine().trim();

        System.out.print("Enter Number of Rental Days: ");
        int days = scanner.nextInt();

        System.out.print("Enter Daily Rate (Rs.): ");
        double rate = scanner.nextDouble();

        // Build CarRental instance and print invoice
        CarRental rental = new CarRental(id, customer, model, days, rate);
        rental.showRentalInvoice();

        scanner.close();
    }
}
