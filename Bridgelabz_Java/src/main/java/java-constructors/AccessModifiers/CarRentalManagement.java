/*
 * Program     : Car Rental Management with Access Modifiers
 * Description : Models a car rental fleet vehicle using constructors and private,
 *               protected, and public access modifiers to protect daily rates, apply
 *               multi-day discounts, and compute itemized rental costs.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.accessmodifiers;

import java.util.Scanner;

public class CarRentalManagement {

    // Base rental vehicle class demonstrating layered access modifiers
    static class FleetCar {
        public final String fleetCode;     // Public code readable across modules
        protected String brand;            // Protected vehicle metadata for subclass reuse
        protected String modelName;
        protected int modelYear;
        private double dailyTariff;        // Private rate protected from invalid mutation
        private boolean rentedOut;

        // Parameterized constructor initializing fleet vehicle attributes
        public FleetCar(String fleetCode, String brand, String modelName,
                        int modelYear, double dailyTariff) {
            this.fleetCode = fleetCode;
            this.brand = brand;
            this.modelName = modelName;
            this.modelYear = modelYear;
            setDailyTariff(dailyTariff);
            this.rentedOut = false;
        }

        public double getDailyTariff() {
            return dailyTariff;
        }

        // Ensures daily rental tariff stays non-negative
        public void setDailyTariff(double dailyTariff) {
            if (dailyTariff >= 0.0) {
                this.dailyTariff = dailyTariff;
            } else {
                System.out.println("Tariff cannot be negative; defaulting to 0.0");
                this.dailyTariff = 0.0;
            }
        }

        public boolean isRentedOut() {
            return rentedOut;
        }

        // Protected helper usable by subclasses to adjust long-term discount logic
        protected double resolveDiscountRate(int rentalDays) {
            // Grant a 10% loyalty discount for rentals of 7 days or longer
            return rentalDays >= 7 ? 0.10 : 0.0;
        }

        // Computes final rental fee after applying applicable multi-day discount
        public double computeRentalCharge(int rentalDays) {
            if (rentalDays <= 0) {
                return 0.0;
            }
            double baseCharge = dailyTariff * rentalDays;
            double discount = baseCharge * resolveDiscountRate(rentalDays);
            return baseCharge - discount;
        }

        // Marks vehicle as rented out and prints booking confirmation
        public void confirmRental(int rentalDays) {
            if (rentedOut) {
                System.out.println("Car " + fleetCode + " is currently out on another rental.");
                return;
            }
            if (rentalDays <= 0) {
                System.out.println("Rental duration must be at least 1 day.");
                return;
            }
            rentedOut = true;
            double totalFee = computeRentalCharge(rentalDays);
            System.out.printf("Booked %s (%s %s) for %d day(s). Total Payable: INR %.2f%n",
                    fleetCode, brand, modelName, rentalDays, totalFee);
        }

        // Prints complete rental vehicle specification card
        public void displayRentalCard(int plannedDays) {
            double discountPct = resolveDiscountRate(plannedDays) * 100.0;
            System.out.println("\n========= CAR RENTAL SUMMARY =========");
            System.out.println("Car ID        : " + fleetCode);
            System.out.println("Vehicle       : " + brand + " " + modelName + " (" + modelYear + ")");
            System.out.printf("Daily Rate    : INR %.2f%n", dailyTariff);
            System.out.println("Rental Days   : " + plannedDays);
            System.out.printf("Discount      : %.1f%%%n", discountPct);
            System.out.printf("Estimated Fee : INR %.2f%n", computeRentalCharge(plannedDays));
            System.out.println("Status        : " + (rentedOut ? "Rented Out" : "Ready for Pickup"));
            System.out.println("======================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Car Rental Booking Calculator ===");
        // Collect car and trip duration details from the customer
        System.out.print("Enter Car ID (e.g., RNT-415): ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Car Make: ");
        String make = scanner.nextLine().trim();

        System.out.print("Enter Car Model: ");
        String model = scanner.nextLine().trim();

        System.out.print("Enter Model Year: ");
        int year = scanner.nextInt();

        System.out.print("Enter Daily Rental Rate (INR): ");
        double rate = scanner.nextDouble();

        System.out.print("Enter Number of Rental Days: ");
        int days = scanner.nextInt();

        FleetCar rentalCar = new FleetCar(id, make, model, year, rate);
        rentalCar.confirmRental(days);
        rentalCar.displayRentalCard(days);

        scanner.close();
    }
}
