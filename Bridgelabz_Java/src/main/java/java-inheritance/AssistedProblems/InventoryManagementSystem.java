/*
 * Program     : Warehouse Inventory Management System
 * Description : Implements hierarchical inheritance with a base WarehouseItem
 *               class and Electronics, Clothing, and Grocery subclasses that
 *               override tax/discount pricing logic and item summaries.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class InventoryManagementSystem {

    // Base class representing any inventory item stored in the warehouse
    static class WarehouseItem {
        protected String sku;
        protected String itemName;
        protected double basePrice;
        protected int stockQty;

        // Constructor initializing shared inventory properties
        public WarehouseItem(String sku, String itemName, double basePrice, int stockQty) {
            this.sku = sku;
            this.itemName = itemName;
            this.basePrice = Math.max(0.0, basePrice);
            this.stockQty = Math.max(0, stockQty);
        }

        // Default pricing method overridden by category-specific subclasses
        public double calculateFinalUnitPrice() {
            return basePrice;
        }

        // Calculates total inventory valuation for this SKU
        public double calculateStockValuation() {
            return calculateFinalUnitPrice() * stockQty;
        }

        // Prints base inventory details
        public void printInventoryReport() {
            System.out.println("SKU Code        : " + sku);
            System.out.println("Item Name       : " + itemName);
            System.out.println("Stock Quantity  : " + stockQty);
            System.out.printf("Base Unit Price : Rs. %.2f%n", basePrice);
            System.out.printf("Final Unit Price: Rs. %.2f%n", calculateFinalUnitPrice());
            System.out.printf("Total Valuation : Rs. %.2f%n", calculateStockValuation());
        }
    }

    // Derived class for electronics with GST and warranty period
    static class Electronics extends WarehouseItem {
        private int warrantyMonths;

        public Electronics(String sku, String itemName, double basePrice, int stockQty, int warrantyMonths) {
            super(sku, itemName, basePrice, stockQty);
            this.warrantyMonths = Math.max(0, warrantyMonths);
        }

        // Electronics include 18% GST in the final unit price
        @Override
        public double calculateFinalUnitPrice() {
            return basePrice * 1.18;
        }

        @Override
        public void printInventoryReport() {
            System.out.println("\n--- Inventory Report [Electronics] ---");
            super.printInventoryReport();
            System.out.println("Warranty Period : " + warrantyMonths + " month(s)");
            System.out.println("Pricing Rule    : Includes 18% Electronics GST");
        }
    }

    // Derived class for apparel with size and seasonal discount
    static class Clothing extends WarehouseItem {
        private String sizeLabel;
        private double seasonalDiscountPct;

        public Clothing(String sku, String itemName, double basePrice, int stockQty,
                        String sizeLabel, double seasonalDiscountPct) {
            super(sku, itemName, basePrice, stockQty);
            this.sizeLabel = sizeLabel;
            this.seasonalDiscountPct = Math.max(0.0, Math.min(80.0, seasonalDiscountPct));
        }

        // Clothing applies seasonal discount plus 5% textile GST
        @Override
        public double calculateFinalUnitPrice() {
            double discounted = basePrice * (1.0 - seasonalDiscountPct / 100.0);
            return discounted * 1.05;
        }

        @Override
        public void printInventoryReport() {
            System.out.println("\n--- Inventory Report [Clothing] ---");
            super.printInventoryReport();
            System.out.println("Size Label      : " + sizeLabel);
            System.out.printf("Seasonal Off    : %.1f%%%n", seasonalDiscountPct);
            System.out.println("Pricing Rule    : Seasonal discount + 5% Textile GST");
        }
    }

    // Derived class for perishable grocery items with shelf-life markdown
    static class Grocery extends WarehouseItem {
        private int daysToExpiry;

        public Grocery(String sku, String itemName, double basePrice, int stockQty, int daysToExpiry) {
            super(sku, itemName, basePrice, stockQty);
            this.daysToExpiry = Math.max(0, daysToExpiry);
        }

        // Near-expiry groceries (<= 3 days) receive a 20% clearance markdown
        @Override
        public double calculateFinalUnitPrice() {
            return daysToExpiry <= 3 ? basePrice * 0.80 : basePrice;
        }

        @Override
        public void printInventoryReport() {
            System.out.println("\n--- Inventory Report [Grocery] ---");
            super.printInventoryReport();
            System.out.println("Days to Expiry  : " + daysToExpiry + " day(s)");
            System.out.println("Pricing Rule    : " + (daysToExpiry <= 3 ? "20% Clearance Markdown" : "Standard MRP (0% GST)"));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Present category choices to warehouse manager
        System.out.println("=== Warehouse Inventory Entry ===");
        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Grocery");
        System.out.print("Select item category (1-3): ");
        int category = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter SKU Code: ");
        String sku = scanner.nextLine().trim();

        System.out.print("Enter Item Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Base Unit Price (Rs.): ");
        double price = scanner.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int qty = scanner.nextInt();
        scanner.nextLine();

        // Instantiate appropriate subclass polymorphically
        WarehouseItem item;
        switch (category) {
            case 1:
                System.out.print("Enter Warranty Duration (months): ");
                int warranty = scanner.nextInt();
                item = new Electronics(sku, name, price, qty, warranty);
                break;
            case 2:
                System.out.print("Enter Size Label (S / M / L / XL): ");
                String size = scanner.nextLine().trim();
                System.out.print("Enter Seasonal Discount (%): ");
                double discount = scanner.nextDouble();
                item = new Clothing(sku, name, price, qty, size, discount);
                break;
            case 3:
                System.out.print("Enter Days Until Expiry: ");
                int expiry = scanner.nextInt();
                item = new Grocery(sku, name, price, qty, expiry);
                break;
            default:
                System.out.println("Unknown category. Storing as generic warehouse item.");
                item = new WarehouseItem(sku, name, price, qty);
                break;
        }

        // Display final inventory valuation report
        item.printInventoryReport();

        scanner.close();
    }
}
