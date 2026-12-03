/*
 * Program     : Multi-Level Supplier Contact Resolution
 * Description : Supply-chain contact resolver that selects the highest-priority active contact
 *               (Primary -> Escalation -> Emergency -> Procurement Helpdesk fallback) for a
 *               raw-material supplier using Optional, flatMap(), map(), filter(), or(), and orElseGet().
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class MultiLevelSupplierContactResolution {

    // Represents an individual point of contact registered under a supplier
    static class SupplierContact {
        private final String contactName;
        private final String roleTier; // PRIMARY, ESCALATION, EMERGENCY
        private final String phone;
        private final String email;
        private final boolean active;
        private final int priorityRank; // Lower number means higher priority (1 = Primary)

        public SupplierContact(String contactName, String roleTier, String phone,
                               String email, boolean active, int priorityRank) {
            this.contactName = contactName;
            this.roleTier = roleTier;
            this.phone = phone;
            this.email = email;
            this.active = active;
            this.priorityRank = priorityRank;
        }

        public String getContactName() {
            return contactName;
        }

        public String getRoleTier() {
            return roleTier;
        }

        public Optional<String> getPhone() {
            return Optional.ofNullable(phone).filter(p -> !p.isBlank());
        }

        public Optional<String> getEmail() {
            return Optional.ofNullable(email).filter(e -> !e.isBlank());
        }

        public boolean isActive() {
            return active;
        }

        public int getPriorityRank() {
            return priorityRank;
        }

        // Ensures the contact is active and has at least one reachable channel
        public boolean isReachable() {
            return active && (getPhone().isPresent() || getEmail().isPresent());
        }

        @Override
        public String toString() {
            String phoneLabel = getPhone().orElse("No Phone");
            String emailLabel = getEmail().orElse("No Email");
            return String.format("%s [%s] | Phone: %s | Email: %s",
                    contactName, roleTier, phoneLabel, emailLabel);
        }
    }

    // Represents a raw-material supplier with multiple registered contacts
    static class MaterialVendor {
        private final String supplierCode;
        private final String companyName;
        private final String materialCategory;
        private final List<SupplierContact> contacts = new ArrayList<>();

        public MaterialVendor(String supplierCode, String companyName, String materialCategory) {
            this.supplierCode = supplierCode;
            this.companyName = companyName;
            this.materialCategory = materialCategory;
        }

        public void addContact(SupplierContact contact) {
            if (contact != null) {
                contacts.add(contact);
            }
        }

        public String getSupplierCode() {
            return supplierCode;
        }

        public String getCompanyName() {
            return companyName;
        }

        public String getMaterialCategory() {
            return materialCategory;
        }

        public List<SupplierContact> getContacts() {
            return contacts;
        }

        // Finds an active reachable contact matching a specific escalation tier
        public Optional<SupplierContact> findActiveByTier(String tier) {
            return contacts.stream()
                    .filter(SupplierContact::isReachable)
                    .filter(c -> c.getRoleTier().equalsIgnoreCase(tier))
                    .min(Comparator.comparingInt(SupplierContact::getPriorityRank));
        }

        // Finds the highest-priority active reachable contact across all tiers
        public Optional<SupplierContact> findAnyActiveContact() {
            return contacts.stream()
                    .filter(SupplierContact::isReachable)
                    .min(Comparator.comparingInt(SupplierContact::getPriorityRank));
        }
    }

    // Stores suppliers and executes multi-level contact resolution pipelines
    static class VendorDirectory {
        private final Map<String, MaterialVendor> vendors = new HashMap<>();

        public void registerVendor(MaterialVendor vendor) {
            if (vendor != null && vendor.getSupplierCode() != null) {
                vendors.put(vendor.getSupplierCode().trim().toUpperCase(), vendor);
            }
        }

        public Optional<MaterialVendor> findVendor(String supplierCode) {
            if (supplierCode == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(vendors.get(supplierCode.trim().toUpperCase()));
        }

        // Resolves best contact in order: PRIMARY -> ESCALATION -> EMERGENCY -> any active contact
        public Optional<SupplierContact> resolveBestContact(String supplierCode) {
            Optional<MaterialVendor> vendorOpt = findVendor(supplierCode);

            return vendorOpt.flatMap(v -> v.findActiveByTier("PRIMARY"))
                    .or(() -> vendorOpt.flatMap(v -> v.findActiveByTier("ESCALATION")))
                    .or(() -> vendorOpt.flatMap(v -> v.findActiveByTier("EMERGENCY")))
                    .or(() -> vendorOpt.flatMap(MaterialVendor::findAnyActiveContact));
        }

        // Formats the final urgent procurement contact or falls back to central helpdesk
        public String resolveUrgentProcurementChannel(String supplierCode) {
            return resolveBestContact(supplierCode)
                    .map(contact -> "Active Supplier Contact -> " + contact)
                    .orElseGet(() -> buildCentralHelpdeskFallback(supplierCode));
        }

        // Lazily builds a fallback helpdesk contact when no active supplier contact exists
        private String buildCentralHelpdeskFallback(String supplierCode) {
            String vendorName = findVendor(supplierCode)
                    .map(MaterialVendor::getCompanyName)
                    .orElse("Unknown Supplier (" + supplierCode + ")");
            return "FALLBACK -> Central Procurement Desk (procurement-desk@plantops.com | +91-1800-440-900) for "
                    + vendorName;
        }
    }

    // Maps role tier name to a numeric priority rank
    private static int rankForTier(String tier) {
        if ("PRIMARY".equalsIgnoreCase(tier)) {
            return 1;
        }
        if ("ESCALATION".equalsIgnoreCase(tier)) {
            return 2;
        }
        if ("EMERGENCY".equalsIgnoreCase(tier)) {
            return 3;
        }
        return 4;
    }

    // Seeds suppliers with varied active/inactive contact configurations
    private static void seedVendors(VendorDirectory directory) {
        MaterialVendor steelVendor = new MaterialVendor("SUP-101", "Bharat Alloy Works", "Industrial Steel");
        steelVendor.addContact(new SupplierContact("Sanjay Mishra", "PRIMARY", "9810011223", "sanjay@bharatalloy.in", false, 1));
        steelVendor.addContact(new SupplierContact("Kavita Rao", "ESCALATION", "9810044556", "kavita@bharatalloy.in", true, 2));
        steelVendor.addContact(new SupplierContact("Deepak Nair", "EMERGENCY", "9810077889", "", true, 3));
        directory.registerVendor(steelVendor);

        MaterialVendor polymerVendor = new MaterialVendor("SUP-102", "Deccan Polymer Tech", "Resins & Polymers");
        polymerVendor.addContact(new SupplierContact("Rohan Mehta", "PRIMARY", "9822011990", "rohan@deccanpoly.in", false, 1));
        polymerVendor.addContact(new SupplierContact("Priya Menon", "ESCALATION", "", "", true, 2)); // No reachable channel
        directory.registerVendor(polymerVendor);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VendorDirectory directory = new VendorDirectory();
        seedVendors(directory);

        System.out.println("=== Multi-Level Supplier Contact Resolution ===");
        System.out.print("How many new suppliers do you want to register? ");
        int vendorCount = Integer.parseInt(scanner.nextLine().trim());

        // Capture new suppliers and their multi-level contacts
        for (int i = 1; i <= vendorCount; i++) {
            System.out.println("\n--- Supplier #" + i + " ---");
            System.out.print("Supplier Code     : ");
            String code = scanner.nextLine().trim();
            System.out.print("Company Name      : ");
            String company = scanner.nextLine().trim();
            System.out.print("Material Category : ");
            String category = scanner.nextLine().trim();

            MaterialVendor vendor = new MaterialVendor(code, company, category);
            System.out.print("Number of contacts for " + company + ": ");
            int contactCount = Integer.parseInt(scanner.nextLine().trim());

            for (int j = 1; j <= contactCount; j++) {
                System.out.println("  -- Contact #" + j + " --");
                System.out.print("  Name                         : ");
                String name = scanner.nextLine().trim();
                System.out.print("  Tier (PRIMARY/ESCALATION/EMERGENCY): ");
                String tier = scanner.nextLine().trim().toUpperCase();
                System.out.print("  Phone (or blank)             : ");
                String phone = scanner.nextLine().trim();
                System.out.print("  Email (or blank)             : ");
                String email = scanner.nextLine().trim();
                System.out.print("  Is Active? (true/false)      : ");
                boolean active = Boolean.parseBoolean(scanner.nextLine().trim());

                vendor.addContact(new SupplierContact(name, tier, phone, email, active, rankForTier(tier)));
            }
            directory.registerVendor(vendor);
        }

        // Resolve the best contact for urgent procurement
        System.out.print("\nEnter Supplier Code for urgent procurement (e.g., SUP-101, SUP-102): ");
        String queryCode = scanner.nextLine().trim();

        System.out.println("\n--- Contact Resolution Outcome ---");
        directory.findVendor(queryCode).ifPresentOrElse(
                v -> System.out.println("Supplier : " + v.getCompanyName() + " (" + v.getMaterialCategory() + ")"),
                () -> System.out.println("Supplier : Code '" + queryCode + "' is not registered."));

        System.out.println(directory.resolveUrgentProcurementChannel(queryCode));

        scanner.close();
    }
}
