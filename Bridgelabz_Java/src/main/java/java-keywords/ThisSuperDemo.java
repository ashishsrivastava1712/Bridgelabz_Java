/*
 * Program     : This and Super Keywords Demonstration
 * Description : Demonstrates the 'this' keyword for current-instance field
 *               resolution and constructor chaining, alongside 'super' for
 *               parent constructor calls and overridden method invocation.
 * Author      : Ashish Srivastava
 * Date        : 07/10/2026
 */

import java.util.Scanner;

public class ThisSuperDemo {

    // Base class representing a general motor vehicle
    static class Vehicle {
        protected String brand;
        protected String model;
        protected int year;

        // Constructor using 'this' to disambiguate instance fields from parameters
        public Vehicle(String brand, String model, int year) {
            this.brand = brand;
            this.model = model;
            this.year = year;
        }

        // Base method invoked by subclasses via 'super.displayVehicleInfo()'
        public void displayVehicleInfo() {
            System.out.println("Brand : " + this.brand);
            System.out.println("Model : " + this.model);
            System.out.println("Year  : " + this.year);
        }

        // Base ignition behavior extended by child vehicle types
        public void startEngine() {
            System.out.println(this.brand + " " + this.model + " -> Ignition system engaged.");
        }
    }

    // Derived Car class illustrating both 'super' and 'this' constructor chaining
    static class Car extends Vehicle {
        private String fuelType;
        private int doorCount;

        // Overloaded constructor chaining to primary constructor via 'this(...)'
        public Car(String brand, String model, int year, String fuelType) {
            this(brand, model, year, fuelType, 4);
        }

        // Primary constructor delegating parent initialization via 'super(...)'
        public Car(String brand, String model, int year, String fuelType, int doorCount) {
            super(brand, model, year);
            this.fuelType = fuelType;
            this.doorCount = Math.max(2, doorCount);
        }

        @Override
        public void displayVehicleInfo() {
            System.out.println("\n--- Vehicle Profile [Car] ---");
            super.displayVehicleInfo(); // Reuse parent display logic
            System.out.println("Fuel  : " + this.fuelType);
            System.out.println("Doors : " + this.doorCount);
        }

        @Override
        public void startEngine() {
            super.startEngine(); // Run base ignition sequence first
            System.out.println("Car running smoothly on " + this.fuelType + " power.");
        }
    }

    // Derived Bike class illustrating 'super' and 'this'
    static class Bike extends Vehicle {
        private String category;
        private boolean helmetIncluded;

        // Constructor invoking parent constructor with 'super(...)'
        public Bike(String brand, String model, int year, String category, boolean helmetIncluded) {
            super(brand, model, year);
            this.category = category;
            this.helmetIncluded = helmetIncluded;
        }

        @Override
        public void displayVehicleInfo() {
            System.out.println("\n--- Vehicle Profile [Bike] ---");
            super.displayVehicleInfo(); // Delegate common fields to Vehicle
            System.out.println("Style : " + this.category);
            System.out.println("Helmet: " + (this.helmetIncluded ? "Included" : "Not Included"));
        }

        @Override
        public void startEngine() {
            super.startEngine(); // Invoke parent startEngine behavior
            System.out.println(this.category + " bike engine revved and ready to ride.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user to choose between creating a Car or a Bike
        System.out.println("=== Vehicle Management (this & super Demo) ===");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.print("Select vehicle type (1-2): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear newline

        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine().trim();

        System.out.print("Enter Model: ");
        String model = scanner.nextLine().trim();

        System.out.print("Enter Manufacturing Year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        // Construct chosen vehicle and demonstrate overridden methods using 'super'
        Vehicle vehicle;
        if (choice == 1) {
            System.out.print("Enter Fuel Type (Petrol / Diesel / Electric): ");
            String fuel = scanner.nextLine().trim();
            System.out.print("Enter Number of Doors (enter 0 to use default 4): ");
            int doors = scanner.nextInt();
            vehicle = (doors <= 0)
                    ? new Car(brand, model, year, fuel)
                    : new Car(brand, model, year, fuel, doors);
        } else {
            System.out.print("Enter Bike Category (Cruiser / Commuter / Sports): ");
            String category = scanner.nextLine().trim();
            System.out.print("Is a helmet included? (true/false): ");
            boolean helmet = scanner.nextBoolean();
            vehicle = new Bike(brand, model, year, category, helmet);
        }

        // Display vehicle details and trigger engine startup sequence
        vehicle.displayVehicleInfo();
        vehicle.startEngine();

        scanner.close();
    }
}
