/*
 * Program     : Car Inventory Management
 * Description : Manages dealership vehicle stock with ID, make, model, year,
 *               original price, and mileage, providing instance methods to
 *               calculate depreciation, resale valuation, and formatted listings.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.variablesandmethods;

import java.time.Year;
import java.util.Scanner;

public class CarInventory {

    // Instance variables capturing vehicle specifications
    private String stockId;
    private String make;
    private String model;
    private int modelYear;
    private double originalPrice;
    private double odometerKm;

    // Constructor initializing all vehicle inventory fields
    public CarInventory(String stockId, String make, String model, int modelYear,
                        double originalPrice, double odometerKm) {
        this.stockId = stockId;
        this.make = make;
        this.model = model;
        this.modelYear = modelYear;
        this.originalPrice = Math.max(0.0, originalPrice);
        this.odometerKm = Math.max(0.0, odometerKm);
    }

    // Computes total depreciation combining vehicle age and distance driven
    public double calculateDepreciation() {
        int currentYear = Year.now().getValue();
        int ageYears = Math.max(0, currentYear - modelYear);

        // Apply 8% per year age depreciation plus 1% for every 10,000 km driven
        double ageRate = ageYears * 0.08;
        double mileageRate = (odometerKm / 10_000.0) * 0.01;
        double cappedRate = Math.min(0.85, ageRate + mileageRate);

        return originalPrice * cappedRate;
    }

    // Returns estimated current resale value after subtracting depreciation
    public double calculateResaleValue() {
        return originalPrice - calculateDepreciation();
    }

    // Prints a complete vehicle valuation card
    public void displayVehicleCard() {
        double depreciation = calculateDepreciation();
        double resalePrice = calculateResaleValue();

        System.out.println("\n===== Dealership Inventory Record =====");
        System.out.println("Stock ID       : " + stockId);
        System.out.println("Vehicle        : " + modelYear + " " + make + " " + model);
        System.out.printf("Odometer       : %.1f km%n", odometerKm);
        System.out.printf("Original Price : Rs. %.2f%n", originalPrice);
        System.out.printf("Depreciation   : Rs. %.2f%n", depreciation);
        System.out.printf("Est. Valuation : Rs. %.2f%n", resalePrice);
        System.out.println("=======================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Collect vehicle data from the dealership operator
        System.out.print("Enter Car Stock ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Car Make (e.g., Honda, Hyundai): ");
        String make = scanner.nextLine().trim();

        System.out.print("Enter Car Model (e.g., City, Creta): ");
        String model = scanner.nextLine().trim();

        System.out.print("Enter Manufacturing Year: ");
        int year = scanner.nextInt();

        System.out.print("Enter Original Price (Rs.): ");
        double price = scanner.nextDouble();

        System.out.print("Enter Mileage Driven (km): ");
        double mileage = scanner.nextDouble();

        // Instantiate CarInventory object and output valuation details
        CarInventory car = new CarInventory(id, make, model, year, price, mileage);
        car.displayVehicleCard();

        scanner.close();
    }
}
