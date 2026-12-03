/*
 * Program     : Online E-Commerce Order Management
 * Description : Models an online shopping order using an encapsulated WebOrder class with
 *               order ID, customer email, product name, quantity, unit price, discount
 *               percentage application, and final payable bill computation.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class OnlineOrderManagement {

    // Encapsulated representation of an e-commerce checkout order
    static class WebOrder {
        private final String orderNumber;
        private final String buyerEmail;
        private final String productTitle;
        private final int itemQuantity;
        private final double unitPrice;
        private double discountPercent;

        // Initializes an online order with zero initial discount
        public WebOrder(String orderNumber, String buyerEmail, String productTitle,
                        int itemQuantity, double unitPrice) {
            this.orderNumber = orderNumber;
            this.buyerEmail = buyerEmail;
            this.productTitle = productTitle;
            this.itemQuantity = Math.max(itemQuantity, 1);
            this.unitPrice = Math.max(unitPrice, 0.0);
            this.discountPercent = 0.0;
        }

        public String getOrderNumber() {
            return orderNumber;
        }

        public String getBuyerEmail() {
            return buyerEmail;
        }

        public String getProductTitle() {
            return productTitle;
        }

        public int getItemQuantity() {
            return itemQuantity;
        }

        public double getUnitPrice() {
            return unitPrice;
        }

        public double getDiscountPercent() {
            return discountPercent;
        }

        // Calculates subtotal before applying promotional discount
        public double computeGrossAmount() {
            return itemQuantity * unitPrice;
        }

        // Applies a bounded promotional discount percentage (0% to 90%)
        public void applyPromotionalDiscount(double percent) {
            if (percent < 0.0 || percent > 90.0) {
                System.out.println("Invalid discount! Discount must be between 0% and 90%.");
                return;
            }
            this.discountPercent = percent;
            System.out.printf("Applied %.2f%% discount to order %s.%n", discountPercent, orderNumber);
        }

        // Computes monetary savings produced by the active discount
        public double computeDiscountAmount() {
            return computeGrossAmount() * (discountPercent / 100.0);
        }

        // Computes final net amount payable after deducting discount
        public double computeFinalPayable() {
            return computeGrossAmount() - computeDiscountAmount();
        }

        // Prints itemized e-commerce invoice summary
        public void printInvoice() {
            System.out.println("\n========= ONLINE ORDER INVOICE =========");
            System.out.println("Order ID       : " + orderNumber);
            System.out.println("Customer Email : " + buyerEmail);
            System.out.println("Product        : " + productTitle);
            System.out.println("Quantity       : " + itemQuantity);
            System.out.printf("Unit Price     : INR %.2f%n", unitPrice);
            System.out.printf("Gross Subtotal : INR %.2f%n", computeGrossAmount());
            System.out.printf("Discount (%.1f%%): -INR %.2f%n", discountPercent, computeDiscountAmount());
            System.out.printf("Net Payable    : INR %.2f%n", computeFinalPayable());
            System.out.println("========================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Online Store Checkout Calculator ===");
        // Collect order parameters from the user
        System.out.print("Enter Order ID (e.g., ORD-7812): ");
        String orderId = scanner.nextLine().trim();

        System.out.print("Enter Customer Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Product Name: ");
        String product = scanner.nextLine().trim();

        System.out.print("Enter Quantity: ");
        int qty = scanner.nextInt();

        System.out.print("Enter Unit Price (INR): ");
        double price = scanner.nextDouble();

        WebOrder order = new WebOrder(orderId, email, product, qty, price);

        // Prompt for optional promotional discount
        System.out.print("Enter Discount Percentage (0 if none): ");
        double discount = scanner.nextDouble();
        if (discount > 0.0) {
            order.applyPromotionalDiscount(discount);
        }

        // Render full itemized checkout invoice
        order.printInvoice();
        scanner.close();
    }
}
