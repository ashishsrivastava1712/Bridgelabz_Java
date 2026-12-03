/*
 * Program     : Dynamic Product Discount Engine
 * Description : Applies festive e-commerce discounts, coupon deductions, and GST pricing
 *               using Function, UnaryOperator, BinaryOperator, BiFunction, and a custom
 *               DiscountPolicy functional interface with user-entered cart products.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ProductDiscountEngine {

    // Static nested model representing a product in a festive sale shopping cart
    static class Product {
        private final String sku;
        private final String productName;
        private final String category;
        private final double mrpPrice;
        private final int quantity;

        Product(String sku, String productName, String category, double mrpPrice, int quantity) {
            this.sku = sku;
            this.productName = productName;
            this.category = category;
            this.mrpPrice = mrpPrice;
            this.quantity = quantity;
        }

        String getSku() {
            return sku;
        }

        String getProductName() {
            return productName;
        }

        String getCategory() {
            return category;
        }

        double getMrpPrice() {
            return mrpPrice;
        }

        int getQuantity() {
            return quantity;
        }

        double getLineGrossAmount() {
            return mrpPrice * quantity;
        }
    }

    // Custom functional interface computing discounted line price for a product
    @FunctionalInterface
    interface DiscountPolicy {
        double applyDiscount(Product product);
    }

    // Reads one product entry interactively from console input
    private static Product readProduct(Scanner scanner, int index) {
        System.out.println("\n--- Cart Item #" + index + " ---");
        System.out.print("Product SKU (e.g., SKU-101): ");
        String sku = scanner.nextLine().trim();

        System.out.print("Product Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Category (ELECTRONICS / FASHION / GROCERY / HOME): ");
        String category = scanner.nextLine().trim().toUpperCase();

        System.out.print("Unit MRP Price (INR): ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine().trim());

        return new Product(sku, name, category, price, qty);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== E-Commerce Festive Dynamic Product Discount Engine ===");
        System.out.print("Enter Festive Coupon Code (FESTIVE10 / VIP20 / NONE): ");
        String couponCode = scanner.nextLine().trim().toUpperCase();

        System.out.print("Enter number of products in shopping cart: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<Product> cart = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            cart.add(readProduct(scanner, i));
        }

        // Function determining base festive category discount percentage
        Function<String, Double> categoryRateResolver = category -> {
            switch (category.toUpperCase()) {
                case "ELECTRONICS":
                    return 0.15;
                case "FASHION":
                    return 0.25;
                case "HOME":
                    return 0.18;
                case "GROCERY":
                    return 0.08;
                default:
                    return 0.10;
            }
        };

        // Custom DiscountPolicy applying category sale rate plus 5% bulk bonus for qty >= 3
        DiscountPolicy festiveCategoryPolicy = product -> {
            double rate = categoryRateResolver.apply(product.getCategory());
            if (product.getQuantity() >= 3) {
                rate += 0.05;
            }
            return product.getLineGrossAmount() * (1.0 - Math.min(0.45, rate));
        };

        // BiFunction applying optional promo coupon discount on top of sale price
        BiFunction<Double, String, Double> couponApplicator = (price, code) -> {
            if (code.equals("VIP20")) {
                return price * 0.80;
            } else if (code.equals("FESTIVE10")) {
                return price * 0.90;
            }
            return price;
        };

        // UnaryOperator adding 12% GST and rounding cleanly to 2 decimal places
        UnaryOperator<Double> addGstTax = netPrice -> netPrice * 1.12;
        UnaryOperator<Double> roundCurrency = amount -> Math.round(amount * 100.0) / 100.0;
        Function<Double, Double> taxAndRoundPipeline = addGstTax.andThen(roundCurrency);

        // BinaryOperator accumulating cart totals
        BinaryOperator<Double> amountAccumulator = Double::sum;

        System.out.println("\n================ FESTIVE SALE INVOICE ================");
        System.out.println("Applied Coupon: " + couponCode);
        System.out.println("------------------------------------------------------");

        double totalGross = 0.0;
        double totalAfterDiscount = 0.0;
        double totalPayableWithTax = 0.0;

        for (Product product : cart) {
            double gross = product.getLineGrossAmount();
            double afterCategorySale = festiveCategoryPolicy.applyDiscount(product);
            double afterCoupon = couponApplicator.apply(afterCategorySale, couponCode);
            double finalPayable = taxAndRoundPipeline.apply(afterCoupon);

            totalGross = amountAccumulator.apply(totalGross, gross);
            totalAfterDiscount = amountAccumulator.apply(totalAfterDiscount, afterCoupon);
            totalPayableWithTax = amountAccumulator.apply(totalPayableWithTax, finalPayable);

            System.out.printf("[%s] %-16s (x%d) | Gross: %8.2f | Disc: %8.2f | Final(+GST): %8.2f%n",
                    product.getSku(),
                    product.getProductName(),
                    product.getQuantity(),
                    gross,
                    afterCoupon,
                    finalPayable);
        }

        double totalSavings = totalGross - totalAfterDiscount;
        System.out.println("------------------------------------------------------");
        System.out.printf("Cart Gross MRP          : INR %.2f%n", totalGross);
        System.out.printf("Total Festive Savings   : INR %.2f%n", totalSavings);
        System.out.printf("Net Subtotal            : INR %.2f%n", totalAfterDiscount);
        System.out.printf("Grand Total (incl. GST) : INR %.2f%n", totalPayableWithTax);
        System.out.println("======================================================");

        scanner.close();
    }
}
