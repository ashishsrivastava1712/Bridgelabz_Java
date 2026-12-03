/*
 * Program     : Wildlife Rescue Center Management
 * Description : Models wildlife rehabilitation using a RescuedAnimal parent
 *               class and Bear, Wolf, and Deer subclasses that override species-
 *               specific veterinary care and wild-release rehabilitation plans.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class WildlifeRescueCenter {

    // Base class representing any wild animal admitted to the rescue center
    static class RescuedAnimal {
        protected String caseNumber;
        protected String name;
        protected String rescueZone;
        protected String injuryNote;

        // Constructor initializing shared wildlife rescue record fields
        public RescuedAnimal(String caseNumber, String name, String rescueZone, String injuryNote) {
            this.caseNumber = caseNumber;
            this.name = name;
            this.rescueZone = rescueZone;
            this.injuryNote = injuryNote;
        }

        // Returns daily nutrition and care instructions (overridden by subclasses)
        public String getCareProtocol() {
            return "Quarantine observation, hydration therapy, and veterinary monitoring.";
        }

        // Returns rehabilitation and release strategy (overridden by subclasses)
        public String getRehabPlan() {
            return "Gradual strength recovery followed by supervised release into native zone.";
        }

        // Prints complete rescue admission dossier
        public void displayRescueDossier() {
            System.out.println("Case Number  : " + caseNumber);
            System.out.println("Identifier   : " + name);
            System.out.println("Rescue Zone  : " + rescueZone);
            System.out.println("Condition    : " + injuryNote);
            System.out.println("Care Protocol: " + getCareProtocol());
            System.out.println("Rehab Plan   : " + getRehabPlan());
        }
    }

    // Derived class for rescued bears
    static class Bear extends RescuedAnimal {
        private double weightKg;

        public Bear(String caseNumber, String name, String rescueZone, String injuryNote, double weightKg) {
            super(caseNumber, name, rescueZone, injuryNote);
            this.weightKg = Math.max(1.0, weightKg);
        }

        @Override
        public String getCareProtocol() {
            return "Omnivorous diet of berries, honey, fish, and roots inside reinforced forest pen.";
        }

        @Override
        public String getRehabPlan() {
            return "Foraging skill conditioning and minimal human contact prior to highland release.";
        }

        @Override
        public void displayRescueDossier() {
            System.out.println("\n--- Rescue Dossier [Bear] ---");
            super.displayRescueDossier();
            System.out.printf("Body Weight  : %.1f kg%n", weightKg);
        }
    }

    // Derived class for rescued wolves
    static class Wolf extends RescuedAnimal {
        private String packOrigin;

        public Wolf(String caseNumber, String name, String rescueZone, String injuryNote, String packOrigin) {
            super(caseNumber, name, rescueZone, injuryNote);
            this.packOrigin = packOrigin;
        }

        @Override
        public String getCareProtocol() {
            return "High-protein carnivore meals, limb mobility checks, and shaded wooded enclosure.";
        }

        @Override
        public String getRehabPlan() {
            return "Stamina endurance training and radio-collar tracking to reunite near " + packOrigin + ".";
        }

        @Override
        public void displayRescueDossier() {
            System.out.println("\n--- Rescue Dossier [Wolf] ---");
            super.displayRescueDossier();
            System.out.println("Pack Region  : " + packOrigin);
        }
    }

    // Derived class for rescued deer
    static class Deer extends RescuedAnimal {
        private boolean hasAntlers;

        public Deer(String caseNumber, String name, String rescueZone, String injuryNote, boolean hasAntlers) {
            super(caseNumber, name, rescueZone, injuryNote);
            this.hasAntlers = hasAntlers;
        }

        @Override
        public String getCareProtocol() {
            return "Quiet meadow paddock with fresh browse, tender grass, and mineral salt licks.";
        }

        @Override
        public String getRehabPlan() {
            return "Stress-free predator-awareness recovery and soft release at dawn into woodland edge.";
        }

        @Override
        public void displayRescueDossier() {
            System.out.println("\n--- Rescue Dossier [Deer] ---");
            super.displayRescueDossier();
            System.out.println("Antlers      : " + (hasAntlers ? "Present" : "Absent"));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt wildlife rescuer to pick admitted species
        System.out.println("=== Wildlife Rescue Center Intake ===");
        System.out.println("1. Bear");
        System.out.println("2. Wolf");
        System.out.println("3. Deer");
        System.out.print("Select rescued species (1-3): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear newline

        System.out.print("Enter Rescue Case Number: ");
        String caseNo = scanner.nextLine().trim();

        System.out.print("Enter Animal Name / Tag: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Rescue Location / Zone: ");
        String zone = scanner.nextLine().trim();

        System.out.print("Enter Injury / Health Note: ");
        String note = scanner.nextLine().trim();

        // Construct subclass instance through polymorphic parent reference
        RescuedAnimal animal;
        switch (choice) {
            case 1:
                System.out.print("Enter Bear Weight (kg): ");
                double weight = scanner.nextDouble();
                animal = new Bear(caseNo, name, zone, note, weight);
                break;
            case 2:
                System.out.print("Enter Known Pack Territory: ");
                String pack = scanner.nextLine().trim();
                animal = new Wolf(caseNo, name, zone, note, pack);
                break;
            case 3:
                System.out.print("Does the deer have antlers? (true/false): ");
                boolean antlers = scanner.nextBoolean();
                animal = new Deer(caseNo, name, zone, note, antlers);
                break;
            default:
                System.out.println("Unknown species option. Creating general wildlife dossier.");
                animal = new RescuedAnimal(caseNo, name, zone, note);
                break;
        }

        // Print polymorphic rehabilitation dossier
        animal.displayRescueDossier();

        scanner.close();
    }
}
