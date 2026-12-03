/*
 * Program     : Veterinary Pet Care Management
 * Description : Demonstrates inheritance and method overriding for a veterinary
 *               clinic with a base ClinicPet class extended by Dog, Cat, and
 *               Bird classes defining custom feeding and medical care plans.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class PetCareManagement {

    // Parent class capturing shared patient details at a pet care clinic
    static class ClinicPet {
        protected String petName;
        protected String ownerName;
        protected int ageYears;

        // Constructor initializing general pet patient attributes
        public ClinicPet(String petName, String ownerName, int ageYears) {
            this.petName = petName;
            this.ownerName = ownerName;
            this.ageYears = Math.max(0, ageYears);
        }

        // Default feeding instructions overridden by each pet species
        public String recommendDiet() {
            return "Age-appropriate balanced pet nutrition with clean drinking water.";
        }

        // Default clinic care instructions overridden by each pet species
        public String recommendVetCare() {
            return "Annual wellness examination and parasite prevention.";
        }

        // Prints formatted veterinary care sheet
        public void printCareSheet() {
            System.out.println("Pet Name      : " + petName);
            System.out.println("Owner Name    : " + ownerName);
            System.out.println("Age           : " + ageYears + " year(s)");
            System.out.println("Diet Advice   : " + recommendDiet());
            System.out.println("Vet Protocol  : " + recommendVetCare());
        }
    }

    // Subclass representing canine patients
    static class Dog extends ClinicPet {
        private double weightKg;

        public Dog(String petName, String ownerName, int ageYears, double weightKg) {
            super(petName, ownerName, ageYears);
            this.weightKg = Math.max(0.5, weightKg);
        }

        @Override
        public String recommendDiet() {
            double gramsPerMeal = weightKg * 15.0;
            return String.format("Approx. %.0f g high-protein dog food per meal (2 meals/day).", gramsPerMeal);
        }

        @Override
        public String recommendVetCare() {
            return "Annual rabies & DHPP booster, dental check, and monthly tick/flea control.";
        }

        @Override
        public void printCareSheet() {
            System.out.println("\n--- Veterinary Care Card [Dog] ---");
            super.printCareSheet();
            System.out.printf("Body Weight   : %.1f kg%n", weightKg);
        }
    }

    // Subclass representing feline patients
    static class Cat extends ClinicPet {
        private boolean vaccinated;

        public Cat(String petName, String ownerName, int ageYears, boolean vaccinated) {
            super(petName, ownerName, ageYears);
            this.vaccinated = vaccinated;
        }

        @Override
        public String recommendDiet() {
            return "Taurine-enriched feline formula served in small portions with hydration fountain.";
        }

        @Override
        public String recommendVetCare() {
            String vaccineNote = vaccinated
                    ? "Up to date; schedule annual FVRCP booster."
                    : "Immediate core FVRCP and rabies vaccination recommended.";
            return "Kidney health screening and hairball care. " + vaccineNote;
        }

        @Override
        public void printCareSheet() {
            System.out.println("\n--- Veterinary Care Card [Cat] ---");
            super.printCareSheet();
            System.out.println("Vaccinated    : " + (vaccinated ? "Yes" : "No"));
        }
    }

    // Subclass representing avian patients
    static class Bird extends ClinicPet {
        private String featherColor;

        public Bird(String petName, String ownerName, int ageYears, String featherColor) {
            super(petName, ownerName, ageYears);
            this.featherColor = featherColor;
        }

        @Override
        public String recommendDiet() {
            return "Fortified avian pellets, leafy greens, and fresh fruit bites daily.";
        }

        @Override
        public String recommendVetCare() {
            return "Beak and claw trim every 3 months, draft-free cage placement, and avian checkup.";
        }

        @Override
        public void printCareSheet() {
            System.out.println("\n--- Veterinary Care Card [Bird] ---");
            super.printCareSheet();
            System.out.println("Plumage Color : " + featherColor);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display pet selection menu at clinic reception
        System.out.println("=== Veterinary Pet Care Desk ===");
        System.out.println("1. Dog");
        System.out.println("2. Cat");
        System.out.println("3. Bird");
        System.out.print("Select pet species (1-3): ");
        int type = scanner.nextInt();
        scanner.nextLine(); // Clear newline

        System.out.print("Enter Pet Name: ");
        String petName = scanner.nextLine().trim();

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine().trim();

        System.out.print("Enter Pet Age (years): ");
        int age = scanner.nextInt();
        scanner.nextLine();

        // Build subclass object assigned to base ClinicPet reference
        ClinicPet patient;
        switch (type) {
            case 1:
                System.out.print("Enter Dog Weight (kg): ");
                double weight = scanner.nextDouble();
                patient = new Dog(petName, ownerName, age, weight);
                break;
            case 2:
                System.out.print("Is the cat vaccinated? (true/false): ");
                boolean vaccinated = scanner.nextBoolean();
                patient = new Cat(petName, ownerName, age, vaccinated);
                break;
            case 3:
                System.out.print("Enter Feather Color: ");
                String color = scanner.nextLine().trim();
                patient = new Bird(petName, ownerName, age, color);
                break;
            default:
                System.out.println("Invalid species choice. Registering generic pet.");
                patient = new ClinicPet(petName, ownerName, age);
                break;
        }

        // Invoke polymorphic care sheet printer
        patient.printCareSheet();

        scanner.close();
    }
}
