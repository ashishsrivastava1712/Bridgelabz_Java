/*
 * Program     : Restaurant Menu Management System
 * Description : Implements hierarchical inheritance with a base MenuItem class
 *               and Appetizer, MainCourse, and Dessert subclasses overriding
 *               final pricing logic, kitchen preparation time, and order display.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class RestaurantManagementSystem {

    // Base class representing any dish listed on the restaurant menu
    static class MenuItem {
        protected String dishCode;
        protected String dishName;
        protected double basePrice;

        // Constructor initializing shared menu item properties
        public MenuItem(String dishCode, String dishName, double basePrice) {
            this.dishCode = dishCode;
            this.dishName = dishName;
            this.basePrice = Math.max(0.0, basePrice);
        }

        // Calculates payable price including restaurant GST (overridden by subclasses)
        public double calculateFinalPrice() {
            return basePrice * 1.05;
        }

        // Estimates kitchen preparation time in minutes (overridden by subclasses)
        public int getPrepTimeMinutes() {
            return 15;
        }

        // Displays formatted menu order card
        public void printOrderTicket() {
            System.out.println("Dish Code     : " + dishCode);
            System.out.println("Dish Name     : " + dishName);
            System.out.printf("Menu Price    : Rs. %.2f%n", basePrice);
            System.out.printf("Final Price   : Rs. %.2f%n", calculateFinalPrice());
            System.out.println("Est. Prep Time: " + getPrepTimeMinutes() + " min");
        }
    }

    // Derived class for starters and small plates
    static class Appetizer extends MenuItem {
        private boolean servedHot;

        public Appetizer(String dishCode, String dishName, double basePrice, boolean servedHot) {
            super(dishCode, dishName, basePrice);
            this.servedHot = servedHot;
        }

        @Override
        public double calculateFinalPrice() {
            // 5% restaurant GST on appetizers
            return basePrice * 1.05;
        }

        @Override
        public int getPrepTimeMinutes() {
            return servedHot ? 12 : 7;
        }

        @Override
        public void printOrderTicket() {
            System.out.println("\n--- Kitchen Ticket [Appetizer] ---");
            super.printOrderTicket();
            System.out.println("Serving Temp  : " + (servedHot ? "Hot" : "Chilled"));
        }
    }

    // Derived class for main course entrees
    static class MainCourse extends MenuItem {
        private String spiceLevel;
        private boolean includesSideDish;

        public MainCourse(String dishCode, String dishName, double basePrice,
                          String spiceLevel, boolean includesSideDish) {
            super(dishCode, dishName, basePrice);
            this.spiceLevel = spiceLevel;
            this.includesSideDish = includesSideDish;
        }

        @Override
        public double calculateFinalPrice() {
            // Add Rs. 60 combo side charge if side dish is included, plus 5% GST
            double subtotal = basePrice + (includesSideDish ? 60.0 : 0.0);
            return subtotal * 1.05;
        }

        @Override
        public int getPrepTimeMinutes() {
            return includesSideDish ? 28 : 22;
        }

        @Override
        public void printOrderTicket() {
            System.out.println("\n--- Kitchen Ticket [Main Course] ---");
            super.printOrderTicket();
            System.out.println("Spice Level   : " + spiceLevel);
            System.out.println("Side Included : " + (includesSideDish ? "Yes (+Rs. 60)" : "No"));
        }
    }

    // Derived class for desserts and sweet courses
    static class Dessert extends MenuItem {
        private boolean sugarFree;

        public Dessert(String dishCode, String dishName, double basePrice, boolean sugarFree) {
            super(dishCode, dishName, basePrice);
            this.sugarFree = sugarFree;
        }

        @Override
        public double calculateFinalPrice() {
            // Specialty sugar-free preparation adds Rs. 30 before 5% GST
            double subtotal = basePrice + (sugarFree ? 30.0 : 0.0);
            return subtotal * 1.05;
        }

        @Override
        public int getPrepTimeMinutes() {
            return 10;
        }

        @Override
        public void printOrderTicket() {
            System.out.println("\n--- Kitchen Ticket [Dessert] ---");
            super.printOrderTicket();
            System.out.println("Sugar-Free    : " + (sugarFree ? "Yes" : "No"));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Present course choices to server
        System.out.println("=== Restaurant Order Entry ===");
        System.out.println("1. Appetizer");
        System.out.println("2. Main Course");
        System.out.println("3. Dessert");
        System.out.print("Select menu category (1-3): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear newline

        System.out.print("Enter Dish Code: ");
        String code = scanner.nextLine().trim();

        System.out.print("Enter Dish Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Base Price (Rs.): ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        // Construct appropriate subclass assigned to base MenuItem reference
        MenuItem orderedItem;
        switch (choice) {
            case 1:
                System.out.print("Is it served hot? (true/false): ");
                boolean hot = scanner.nextBoolean();
                orderedItem = new Appetizer(code, name, price, hot);
                break;
            case 2:
                System.out.print("Enter Spice Level (Mild / Medium / Spicy): ");
                String spice = scanner.nextLine().trim();
                System.out.print("Include side dish? (true/false): ");
                boolean side = scanner.nextBoolean();
                orderedItem = new MainCourse(code, name, price, spice, side);
                break;
            case 3:
                System.out.print("Sugar-free option? (true/false): ");
                boolean sugarFree = scanner.nextBoolean();
                orderedItem = new Dessert(code, name, price, sugarFree);
                break;
            default:
                System.out.println("Unknown course selected. Using standard menu item.");
                orderedItem = new MenuItem(code, name, price);
                break;
        }

        // Polymorphically print kitchen ticket and bill estimate
        orderedItem.printOrderTicket();

        scanner.close();
    }
}
