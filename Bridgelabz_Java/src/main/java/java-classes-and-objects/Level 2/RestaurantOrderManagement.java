/*
 * Program     : Restaurant Order Billing Management
 * Description : Manages restaurant dining orders through an encapsulated DiningTicket class
 *               holding order ID, guest name, dish name, serving quantity, and price per
 *               dish, computing total bill including GST and displaying a receipt.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class RestaurantOrderManagement {

    // Encapsulated model class representing a single restaurant food order
    static class DiningTicket {
        private static final double GST_RATE = 0.05; // 5% standard restaurant GST

        private final String ticketId;
        private final String guestName;
        private final String dishName;
        private final int servings;
        private final double pricePerServing;

        // Initializes a restaurant ticket with basic input bounds
        public DiningTicket(String ticketId, String guestName, String dishName,
                            int servings, double pricePerServing) {
            this.ticketId = ticketId;
            this.guestName = guestName;
            this.dishName = dishName;
            this.servings = Math.max(servings, 1);
            this.pricePerServing = Math.max(pricePerServing, 0.0);
        }

        public String getTicketId() {
            return ticketId;
        }

        public String getGuestName() {
            return guestName;
        }

        public String getDishName() {
            return dishName;
        }

        public int getServings() {
            return servings;
        }

        public double getPricePerServing() {
            return pricePerServing;
        }

        // Calculates base food cost before taxes
        public double computeFoodSubtotal() {
            return servings * pricePerServing;
        }

        // Computes GST tax component on the food subtotal
        public double computeTaxAmount() {
            return computeFoodSubtotal() * GST_RATE;
        }

        // Computes final total payable by the guest
        public double computeGrandTotal() {
            return computeFoodSubtotal() + computeTaxAmount();
        }

        // Displays a formatted restaurant receipt
        public void printReceipt() {
            System.out.println("\n========= RESTAURANT BILL RECEIPT =========");
            System.out.println("Order ID       : " + ticketId);
            System.out.println("Customer Name  : " + guestName);
            System.out.println("Dish Ordered   : " + dishName);
            System.out.println("Quantity       : " + servings);
            System.out.printf("Price / Item   : INR %.2f%n", pricePerServing);
            System.out.printf("Food Subtotal  : INR %.2f%n", computeFoodSubtotal());
            System.out.printf("GST (5.0%%)     : INR %.2f%n", computeTaxAmount());
            System.out.printf("Grand Total    : INR %.2f%n", computeGrandTotal());
            System.out.println("===========================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Restaurant Point-of-Sale Order Entry ===");
        // Gather order inputs interactively from console
        System.out.print("Enter Order ID (e.g., RST-109): ");
        String orderId = scanner.nextLine().trim();

        System.out.print("Enter Customer Name: ");
        String customer = scanner.nextLine().trim();

        System.out.print("Enter Dish / Item Name: ");
        String item = scanner.nextLine().trim();

        System.out.print("Enter Quantity Ordered: ");
        int quantity = scanner.nextInt();

        System.out.print("Enter Price per Item (INR): ");
        double itemPrice = scanner.nextDouble();

        // Create DiningTicket and render formatted bill
        DiningTicket ticket = new DiningTicket(orderId, customer, item, quantity, itemPrice);
        ticket.printReceipt();

        scanner.close();
    }
}
