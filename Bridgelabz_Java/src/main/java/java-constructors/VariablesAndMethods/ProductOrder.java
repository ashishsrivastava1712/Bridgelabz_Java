/*
 * Program     : E-Commerce Product Order Management
 * Description : Models a retail product order with order ID, product title,
 *               quantity, and unit price, offering instance methods to compute
 *               gross subtotal, tiered bulk discount, and final payable amount.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.variablesandmethods;

import java.util.Scanner;

public class ProductOrder {

    // Instance variables capturing order line-item details
    private String orderId;
    private String itemName;
    private int quantity;
    private double unitPrice;

    // Constructor initializing a product order
    public ProductOrder(String orderId, String itemName, int quantity, double unitPrice) {
        this.orderId = orderId;
        this.itemName = itemName;
        this.quantity = Math.max(1, quantity);
        this.unitPrice = Math.max(0.0, unitPrice);
    }

    // Returns gross order value before discounts
    public double calculateGrossAmount() {
        return quantity * unitPrice;
    }

    // Computes discount rate based on order quantity thresholds
    public double getDiscountPercentage() {
        if (quantity >= 20) {
            return 15.0;
        } else if (quantity >= 10) {
            return 10.0;
        } else if (quantity >= 5) {
            return 5.0;
        }
        return 0.0;
    }

    // Calculates discount amount in rupees
    public double calculateDiscountAmount() {
        return calculateGrossAmount() * (getDiscountPercentage() / 100.0);
    }

    // Calculates final order total after subtracting discount
    public double calculateNetPayable() {
        return calculateGrossAmount() - calculateDiscountAmount();
    }

    // Prints complete itemized order invoice
    public void printOrderSummary() {
        System.out.println("\n===== Product Order Invoice =====");
        System.out.println("Order ID       : " + orderId);
        System.out.println("Product Name   : " + itemName);
        System.out.println("Quantity       : " + quantity);
        System.out.printf("Unit Price     : Rs. %.2f%n", unitPrice);
        System.out.printf("Gross Subtotal : Rs. %.2f%n", calculateGrossAmount());
        System.out.printf("Discount (%.0f%%) : Rs. %.2f%n", getDiscountPercentage(), calculateDiscountAmount());
        System.out.printf("Net Payable    : Rs. %.2f%n", calculateNetPayable());
        System.out.println("=================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for order attributes
        System.out.print("Enter Order ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Product Name: ");
        String product = scanner.nextLine().trim();

        System.out.print("Enter Quantity: ");
        int qty = scanner.nextInt();

        System.out.print("Enter Unit Price (Rs.): ");
        double price = scanner.nextDouble();

        // Construct order instance and display invoice
        ProductOrder order = new ProductOrder(id, product, qty, price);
        order.printOrderSummary();

        scanner.close();
    }
}
