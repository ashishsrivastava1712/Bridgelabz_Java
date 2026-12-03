/*
 * Program     : Pet Shop Management System
 * Description : Uses hierarchical inheritance and polymorphism with a StorePet
 *               parent class and Dog, Cat, Bird, and Fish subclasses detailing
 *               distinct feeding habits, habitat setup, and retail pricing.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class PetShopManagement {

    // Base class representing any companion pet listed in the store
    static class StorePet {
        protected String listingId;
        protected String name;
        protected double adoptionFee;

        // Constructor initializing common retail pet properties
        public StorePet(String listingId, String name, double adoptionFee) {
            this.listingId = listingId;
            this.name = name;
            this.adoptionFee = Math.max(0.0, adoptionFee);
        }

        // Default feeding guide overridden by subclasses
        public String getFeedingHabit() {
            return "Standard pet food twice daily.";
        }

        // Default care guide overridden by subclasses
        public String getHabitatCare() {
            return "Clean, safe living area with daily supervision.";
        }

        // Prints formatted pet shop listing
        public void displayListing() {
            System.out.println("Listing ID    : " + listingId);
            System.out.println("Pet Name      : " + name);
            System.out.printf("Price / Fee   : Rs. %.2f%n", adoptionFee);
            System.out.println("Feeding Habit : " + getFeedingHabit());
            System.out.println("Habitat Care  : " + getHabitatCare());
        }
    }

    // Derived class for dogs available at the pet shop
    static class Dog extends StorePet {
        private String coatType;

        public Dog(String listingId, String name, double adoptionFee, String coatType) {
            super(listingId, name, adoptionFee);
            this.coatType = coatType;
        }

        @Override
        public String getFeedingHabit() {
            return "Dry kibble and nutrient chews served morning and evening.";
        }

        @Override
        public String getHabitatCare() {
            return "Daily outdoor walks, cushioned sleeping mat, and regular coat brushing.";
        }

        @Override
        public void displayListing() {
            System.out.println("\n--- Pet Shop Listing [Dog] ---");
            super.displayListing();
            System.out.println("Coat Type     : " + coatType);
        }
    }

    // Derived class for cats available at the pet shop
    static class Cat extends StorePet {
        private String furPattern;

        public Cat(String listingId, String name, double adoptionFee, String furPattern) {
            super(listingId, name, adoptionFee);
            this.furPattern = furPattern;
        }

        @Override
        public String getFeedingHabit() {
            return "Small frequent meals of protein-rich wet and dry cat food.";
        }

        @Override
        public String getHabitatCare() {
            return "Scratching post, clean litter tray, and cozy sunlit resting spot.";
        }

        @Override
        public void displayListing() {
            System.out.println("\n--- Pet Shop Listing [Cat] ---");
            super.displayListing();
            System.out.println("Fur Pattern   : " + furPattern);
        }
    }

    // Derived class for pet birds
    static class Bird extends StorePet {
        private boolean canMimicSpeech;

        public Bird(String listingId, String name, double adoptionFee, boolean canMimicSpeech) {
            super(listingId, name, adoptionFee);
            this.canMimicSpeech = canMimicSpeech;
        }

        @Override
        public String getFeedingHabit() {
            return "Mixed seeds, millet sprays, and fresh diced fruits every morning.";
        }

        @Override
        public String getHabitatCare() {
            return "Well-ventilated cage with perches, cuttlebone, and weekly tray sanitization.";
        }

        @Override
        public void displayListing() {
            System.out.println("\n--- Pet Shop Listing [Bird] ---");
            super.displayListing();
            System.out.println("Speech Mimic  : " + (canMimicSpeech ? "Yes" : "No"));
        }
    }

    // Derived class for aquarium fish
    static class Fish extends StorePet {
        private String waterType;

        public Fish(String listingId, String name, double adoptionFee, String waterType) {
            super(listingId, name, adoptionFee);
            this.waterType = waterType;
        }

        @Override
        public String getFeedingHabit() {
            return "Pinch of floating flakes or sinking pellets once or twice daily (avoid overfeeding).";
        }

        @Override
        public String getHabitatCare() {
            return waterType + " filtered aquarium with temperature control and 25% weekly water change.";
        }

        @Override
        public void displayListing() {
            System.out.println("\n--- Pet Shop Listing [Fish] ---");
            super.displayListing();
            System.out.println("Water Type    : " + waterType);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt store associate to pick pet category
        System.out.println("=== Pet Shop Catalog Entry ===");
        System.out.println("1. Dog");
        System.out.println("2. Cat");
        System.out.println("3. Bird");
        System.out.println("4. Fish");
        System.out.print("Choose pet category (1-4): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter Listing ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Pet Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Price / Adoption Fee (Rs.): ");
        double fee = scanner.nextDouble();
        scanner.nextLine();

        // Instantiate specific subclass via base StorePet reference
        StorePet pet;
        switch (choice) {
            case 1:
                System.out.print("Enter Coat Type (Short / Medium / Long): ");
                String coat = scanner.nextLine().trim();
                pet = new Dog(id, name, fee, coat);
                break;
            case 2:
                System.out.print("Enter Fur Pattern (e.g., Tabby, Calico, Solid): ");
                String pattern = scanner.nextLine().trim();
                pet = new Cat(id, name, fee, pattern);
                break;
            case 3:
                System.out.print("Can mimic speech? (true/false): ");
                boolean mimic = scanner.nextBoolean();
                pet = new Bird(id, name, fee, mimic);
                break;
            case 4:
                System.out.print("Enter Water Type (Freshwater / Saltwater): ");
                String water = scanner.nextLine().trim();
                pet = new Fish(id, name, fee, water);
                break;
            default:
                System.out.println("Invalid selection. Creating generic pet listing.");
                pet = new StorePet(id, name, fee);
                break;
        }

        // Display polymorphic pet catalog details
        pet.displayListing();

        scanner.close();
    }
}
