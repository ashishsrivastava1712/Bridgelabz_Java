/*
 * Program     : Product Catalog Management
 * Description : Manages retail catalog items using an encapsulated StoreItem class with
 *               product ID, name, unit price, and stock count, supporting restocking,
 *               dispatching, and inventory valuation calculations.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class ProductCatalogManagement {

    // Encapsulated representation of a catalog item in stock
    static class StoreItem {
        private final String itemCode;
        private final String itemName;
        private double unitPrice;
        private int stockCount;

        // Initializes product details with basic validation
        public StoreItem(String itemCode, String itemName, double unitPrice, int stockCount) {
            this.itemCode = itemCode;
            this.itemName = itemName;
            this.unitPrice = Math.max(unitPrice, 0.0);
            this.stockCount = Math.max(stockCount, 0);
        }

        public String getItemCode() {
            return itemCode;
        }

        public String getItemName() {
            return itemName;
        }

        public double getUnitPrice() {
            return unitPrice;
        }

        public int getStockCount() {
            return stockCount;
        }

        // Updates inventory quantity by a positive (restock) or negative (sale) delta
        public void adjustStock(int delta) {
            if (stockCount + delta < 0) {
                System.out.println("Insufficient stock! Available units: " + stockCount);
                return;
            }
            stockCount += delta;
            System.out.println("Stock updated successfully. Current quantity: " + stockCount);
        }

        // Computes total monetary value of all units currently on hand
        public double computeInventoryValuation() {
            return unitPrice * stockCount;
        }

        // Prints structured summary of product details and valuation
        public void displayItemSummary() {
            System.out.println("\n========= PRODUCT SUMMARY =========");
            System.out.println("Product ID      : " + itemCode);
            System.out.println("Product Name    : " + itemName);
            System.out.printf("Unit Price      : INR %.2f%n", unitPrice);
            System.out.println("Units in Stock  : " + stockCount);
            System.out.printf("Inventory Value : INR %.2f%n", computeInventoryValuation());
            System.out.println("===================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Retail Product Catalog Entry ===");
        // Collect product details from user
        System.out.print("Enter Product ID (e.g., SKU-208): ");
        String code = scanner.nextLine().trim();

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Unit Price (INR): ");
        double price = scanner.nextDouble();

        System.out.print("Enter Initial Stock Quantity: ");
        int quantity = scanner.nextInt();

        StoreItem product = new StoreItem(code, name, price, quantity);
        product.displayItemSummary();

        // Allow user to restock or deduct items interactively
        System.out.print("\nEnter stock adjustment (+ to add, - to remove, 0 to skip): ");
        int stockChange = scanner.nextInt();
        if (stockChange != 0) {
            product.adjustStock(stockChange);
            product.displayItemSummary();
        }

        scanner.close();
    }
}
