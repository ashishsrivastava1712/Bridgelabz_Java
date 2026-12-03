/*
 * Program     : Product Recommendation and Fallback Pricing
 * Description : E-commerce catalog engine that looks up products by ID, resolves optional
 *               promotional pricing using Optional.map(), flatMap(), filter(), and orElseGet(),
 *               and recommends an in-stock alternative when the requested item is unavailable.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class ProductRecommendationAndFallbackPricing {

    // Represents an e-commerce product with an optional promotional price
    static class CatalogItem {
        private final String productId;
        private final String title;
        private final String category;
        private final double basePrice;
        private final Double promoPrice; // Nullable when no promotion is active
        private final boolean inStock;

        public CatalogItem(String productId, String title, String category,
                           double basePrice, Double promoPrice, boolean inStock) {
            this.productId = productId;
            this.title = title;
            this.category = category;
            this.basePrice = basePrice;
            this.promoPrice = promoPrice;
            this.inStock = inStock;
        }

        public String getProductId() {
            return productId;
        }

        public String getTitle() {
            return title;
        }

        public String getCategory() {
            return category;
        }

        public double getBasePrice() {
            return basePrice;
        }

        // Exposes promotional price only when present and strictly lower than base price
        public Optional<Double> getValidPromoPrice() {
            return Optional.ofNullable(promoPrice)
                    .filter(price -> price > 0 && price < basePrice);
        }

        public boolean isInStock() {
            return inStock;
        }

        // Computes final selling price using promo price or falling back to standard price
        public double resolveFinalPrice() {
            return getValidPromoPrice()
                    .orElseGet(this::getBasePrice);
        }

        @Override
        public String toString() {
            String pricing = getValidPromoPrice()
                    .map(p -> String.format("Rs. %.2f (Promo! MRP Rs. %.2f)", p, basePrice))
                    .orElseGet(() -> String.format("Rs. %.2f (Standard Price)", basePrice));
            return String.format("[%s] %s | Category: %s | %s | Stock: %s",
                    productId, title, category, pricing, inStock ? "Available" : "Out of Stock");
        }
    }

    // Stores catalog items and supports Optional-driven pricing and fallback recommendations
    static class InventoryCatalog {
        private final Map<String, CatalogItem> itemStore = new HashMap<>();

        // Adds an item keyed by uppercase product ID
        public void addItem(CatalogItem item) {
            if (item != null && item.getProductId() != null) {
                itemStore.put(item.getProductId().trim().toUpperCase(), item);
            }
        }

        // Looks up an item regardless of stock status
        public Optional<CatalogItem> findById(String productId) {
            if (productId == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(itemStore.get(productId.trim().toUpperCase()));
        }

        // Resolves an available item or falls back to the lowest-priced in-stock peer in the same category
        public Optional<CatalogItem> resolveProductOrAlternative(String productId) {
            Optional<CatalogItem> requested = findById(productId);

            // First try returning the requested product if it is in stock
            Optional<CatalogItem> directMatch = requested.filter(CatalogItem::isInStock);
            if (directMatch.isPresent()) {
                return directMatch;
            }

            // Otherwise use flatMap() to look up the best in-stock alternative in the same category
            return requested.flatMap(missingItem -> findBestAlternativeInCategory(
                    missingItem.getCategory(), missingItem.getProductId()));
        }

        // Finds the most affordable in-stock product in a given category excluding the original ID
        private Optional<CatalogItem> findBestAlternativeInCategory(String category, String excludedId) {
            return itemStore.values().stream()
                    .filter(CatalogItem::isInStock)
                    .filter(item -> item.getCategory().equalsIgnoreCase(category))
                    .filter(item -> !item.getProductId().equalsIgnoreCase(excludedId))
                    .min(Comparator.comparingDouble(CatalogItem::resolveFinalPrice));
        }

        // Computes final selling price for an available product, or returns a fallback estimate
        public double computeEffectiveSellingPrice(String productId) {
            return resolveProductOrAlternative(productId)
                    .map(CatalogItem::resolveFinalPrice)
                    .orElseGet(() -> {
                        System.out.println("No purchasable product or category alternative found; defaulting price to 0.00.");
                        return 0.0;
                    });
        }
    }

    // Pre-populates sample e-commerce products across categories
    private static void seedCatalog(InventoryCatalog catalog) {
        catalog.addItem(new CatalogItem("PRD-201", "Noise-Cancelling Headphones", "Audio", 7999.0, 6499.0, true));
        catalog.addItem(new CatalogItem("PRD-202", "Studio Wireless Earbuds", "Audio", 5499.0, null, false));
        catalog.addItem(new CatalogItem("PRD-203", "Bluetooth Neckband Pro", "Audio", 2499.0, 1999.0, true));
        catalog.addItem(new CatalogItem("PRD-301", "Mechanical Keyboard", "Accessories", 4500.0, null, true));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryCatalog catalog = new InventoryCatalog();
        seedCatalog(catalog);

        System.out.println("=== Product Recommendation & Fallback Pricing ===");
        System.out.print("How many products do you want to add to the catalog? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        // Accept custom products from user input
        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Product #" + i + " ---");
            System.out.print("Product ID  : ");
            String id = scanner.nextLine().trim();
            System.out.print("Title       : ");
            String title = scanner.nextLine().trim();
            System.out.print("Category    : ");
            String category = scanner.nextLine().trim();
            System.out.print("Base Price  : ");
            double basePrice = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Promo Price (press Enter if none): ");
            String promoInput = scanner.nextLine().trim();
            Double promoPrice = promoInput.isEmpty() ? null : Double.parseDouble(promoInput);
            System.out.print("In Stock? (true/false): ");
            boolean inStock = Boolean.parseBoolean(scanner.nextLine().trim());

            catalog.addItem(new CatalogItem(id, title, category, basePrice, promoPrice, inStock));
        }

        // Query a product by ID and show direct or recommended fallback result
        System.out.print("\nEnter Product ID to search (e.g., PRD-201, PRD-202): ");
        String searchId = scanner.nextLine().trim();

        Optional<CatalogItem> direct = catalog.findById(searchId);
        Optional<CatalogItem> resolved = catalog.resolveProductOrAlternative(searchId);

        System.out.println("\n--- Search Outcome ---");
        direct.ifPresentOrElse(
                item -> System.out.println("Requested Item : " + item),
                () -> System.out.println("Requested Item : Product ID '" + searchId + "' does not exist."));

        resolved.ifPresent(item -> {
            boolean isFallback = !item.getProductId().equalsIgnoreCase(searchId);
            String label = isFallback ? "Recommended Fallback" : "Selected Product";
            System.out.println(label + " : " + item);
        });

        double payableAmount = catalog.computeEffectiveSellingPrice(searchId);
        System.out.printf("Final Selling Price  : Rs. %.2f%n", payableAmount);

        scanner.close();
    }
}
