/*
 * Program     : Car Inventory Management with Access Modifiers
 * Description : Demonstrates constructors alongside private, protected, and public access
 *               modifiers in an automotive dealership inventory model with availability
 *               toggles and formatted showroom specifications.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.accessmodifiers;

import java.util.Scanner;

public class CarInventoryManagement {

    // Dealership vehicle model showcasing public, protected, and private field visibility
    static class ShowroomVehicle {
        public final String vehicleId;       // Public identifier accessible anywhere
        protected String make;               // Protected fields accessible to subclasses/package
        protected String model;
        protected int manufactureYear;
        private double showroomPrice;        // Private pricing controlled via getter/setter
        private boolean inStock;             // Private availability flag

        // Parameterized constructor initializing all inventory fields
        public ShowroomVehicle(String vehicleId, String make, String model,
                               int manufactureYear, double showroomPrice, boolean inStock) {
            this.vehicleId = vehicleId;
            this.make = make;
            this.model = model;
            this.manufactureYear = manufactureYear;
            setShowroomPrice(showroomPrice);
            this.inStock = inStock;
        }

        // Public getter for encapsulated showroom price
        public double getShowroomPrice() {
            return showroomPrice;
        }

        // Validates price updates before modifying private field
        public void setShowroomPrice(double showroomPrice) {
            if (showroomPrice >= 0.0) {
                this.showroomPrice = showroomPrice;
            } else {
                System.out.println("Invalid price entered; retaining previous value.");
            }
        }

        // Returns current availability state
        public boolean isInStock() {
            return inStock;
        }

        // Marks vehicle as sold if currently available in showroom stock
        public void markAsSold() {
            if (!inStock) {
                System.out.println("Vehicle " + vehicleId + " is already marked as sold.");
                return;
            }
            inStock = false;
            System.out.println("Vehicle " + vehicleId + " has been marked as sold.");
        }

        // Prints formatted vehicle details and stock status
        public void displayVehicleDetails() {
            System.out.println("\n========= DEALERSHIP VEHICLE RECORD =========");
            System.out.println("Car ID       : " + vehicleId);
            System.out.println("Make         : " + make);
            System.out.println("Model        : " + model);
            System.out.println("Year         : " + manufactureYear);
            System.out.printf("Price        : INR %.2f%n", showroomPrice);
            System.out.println("Availability : " + (inStock ? "Available in Showroom" : "Sold Out"));
            System.out.println("=============================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Car Dealership Inventory Entry ===");
        // Collect car metadata interactively
        System.out.print("Enter Car ID (e.g., CAR-801): ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Make (e.g., Honda): ");
        String make = scanner.nextLine().trim();

        System.out.print("Enter Model (e.g., City ZX): ");
        String model = scanner.nextLine().trim();

        System.out.print("Enter Manufacture Year: ");
        int year = scanner.nextInt();

        System.out.print("Enter Showroom Price (INR): ");
        double price = scanner.nextDouble();

        System.out.print("Is the car currently available? (true/false): ");
        boolean available = scanner.nextBoolean();

        // Construct ShowroomVehicle object and display initial inventory status
        ShowroomVehicle car = new ShowroomVehicle(id, make, model, year, price, available);
        car.displayVehicleDetails();

        // Offer option to record a sale if vehicle is in stock
        if (car.isInStock()) {
            System.out.print("\nRecord a sale for this vehicle now? (1 = Yes, 0 = No): ");
            int sellChoice = scanner.nextInt();
            if (sellChoice == 1) {
                car.markAsSold();
                car.displayVehicleDetails();
            }
        }

        scanner.close();
    }
}
