/*
 * Program     : Product Inventory Management with Access Modifiers
 * Description : Demonstrates access control (public, protected, private) and constructors
 *               for retail inventory records, enforcing guarded stock and price updates
 *               alongside total asset valuation.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.accessmodifiers;

import java.util.Scanner;

public class ProductInventoryManagement {

    // Warehouse product entity showing layered field visibility and encapsulation
    static class WarehouseProduct {
        public final String skuCode;       // Public SKU identifier
        protected String productName;      // Protected metadata accessible to subclasses
        protected String category;
        private double unitCost;           // Private cost shielded by validation
        private int availableUnits;        // Private stock count modified via methods

        // Parameterized constructor initializing warehouse item state
        public WarehouseProduct(String skuCode, String productName, String category,
                                double unitCost, int availableUnits) {
            this.skuCode = skuCode;
            this.productName = productName;
            this.category = category;
            setUnitCost(unitCost);
            this.availableUnits = Math.max(availableUnits, 0);
        }

        public double getUnitCost() {
            return unitCost;
        }

        // Validates unit cost before updating private field
        public void setUnitCost(double unitCost) {
            if (unitCost >= 0.0) {
                this.unitCost = unitCost;
            } else {
                System.out.println("Unit cost cannot be negative; retaining prior value.");
            }
        }

        public int getAvailableUnits() {
            return availableUnits;
        }

        // Adds newly arrived units to warehouse inventory
        public void receiveShipment(int units) {
            if (units <= 0) {
                System.out.println("Shipment count must be positive.");
                return;
            }
            availableUnits += units;
            System.out.println("Added " + units + " unit(s). New stock level: " + availableUnits);
        }

        // Deducts units for outgoing customer orders with underflow check
        public void dispatchUnits(int units) {
            if (units <= 0 || units > availableUnits) {
                System.out.println("Dispatch rejected: requested " + units + ", available " + availableUnits + ".");
                return;
            }
            availableUnits -= units;
            System.out.println("Dispatched " + units + " unit(s). Remaining stock: " + availableUnits);
        }

        // Computes total monetary value of current stock
        public double getStockValuation() {
            return unitCost * availableUnits;
        }

        // Prints formatted warehouse product sheet
        public void printInventorySheet() {
            System.out.println("\n========= WAREHOUSE PRODUCT SHEET =========");
            System.out.println("SKU Code        : " + skuCode);
            System.out.println("Product Name    : " + productName);
            System.out.println("Category        : " + category);
            System.out.printf("Unit Cost       : INR %.2f%n", unitCost);
            System.out.println("Available Units : " + availableUnits);
            System.out.printf("Total Valuation : INR %.2f%n", getStockValuation());
            System.out.println("===========================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Product Inventory Access Control Demo ===");
        // Gather inventory inputs from user
        System.out.print("Enter Product SKU (e.g., PRD-904): ");
        String sku = scanner.nextLine().trim();

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();

        System.out.print("Enter Unit Price (INR): ");
        double cost = scanner.nextDouble();

        System.out.print("Enter Opening Stock Quantity: ");
        int qty = scanner.nextInt();

        WarehouseProduct item = new WarehouseProduct(sku, name, category, cost, qty);
        item.printInventorySheet();

        // Interactive shipment or dispatch adjustment
        System.out.print("\nChoose action (1 = Restock, 2 = Dispatch, 0 = Exit): ");
        int action = scanner.nextInt();
        if (action == 1) {
            System.out.print("Enter units to add: ");
            item.receiveShipment(scanner.nextInt());
            item.printInventorySheet();
        } else if (action == 2) {
            System.out.print("Enter units to dispatch: ");
            item.dispatchUnits(scanner.nextInt());
            item.printInventorySheet();
        }

        scanner.close();
    }
}
