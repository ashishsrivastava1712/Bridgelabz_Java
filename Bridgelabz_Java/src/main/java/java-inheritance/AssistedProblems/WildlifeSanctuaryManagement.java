/*
 * Program     : Wildlife Sanctuary Management System
 * Description : Demonstrates inheritance and method overriding using a base
 *               SanctuaryAnimal class extended by Lion, Tiger, and Bear classes,
 *               detailing feeding quotas, enclosure care, and conservation logs.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class WildlifeSanctuaryManagement {

    // Base class representing any conserved mammal inside the wildlife sanctuary
    static class SanctuaryAnimal {
        protected String chipId;
        protected String name;
        protected int ageYears;
        protected String sectorName;

        // Constructor initializing common sanctuary tracking data
        public SanctuaryAnimal(String chipId, String name, int ageYears, String sectorName) {
            this.chipId = chipId;
            this.name = name;
            this.ageYears = Math.max(0, ageYears);
            this.sectorName = sectorName;
        }

        // Base feeding schedule overridden by specific mammal subclasses
        public String getFeedingSchedule() {
            return "Natural sanctuary forage supplemented by ranger nutrition monitoring.";
        }

        // Base habitat care plan overridden by specific mammal subclasses
        public String getHabitatManagement() {
            return "Daily perimeter patrol and clean watering hole maintenance.";
        }

        // Prints formatted sanctuary conservation sheet
        public void displayConservationLog() {
            System.out.println("Microchip ID : " + chipId);
            System.out.println("Animal Name  : " + name);
            System.out.println("Age          : " + ageYears + " year(s)");
            System.out.println("Reserve Zone : " + sectorName);
            System.out.println("Feeding Plan : " + getFeedingSchedule());
            System.out.println("Habitat Care : " + getHabitatManagement());
        }
    }

    // Derived class representing sanctuary lions
    static class Lion extends SanctuaryAnimal {
        private int prideSize;

        public Lion(String chipId, String name, int ageYears, String sectorName, int prideSize) {
            super(chipId, name, ageYears, sectorName);
            this.prideSize = Math.max(1, prideSize);
        }

        @Override
        public String getFeedingSchedule() {
            return "6-8 kg lean meat portions every alternate day with calcium-vitamin supplements.";
        }

        @Override
        public String getHabitatManagement() {
            return "Open grassland savanna enclosure with rocky basking ledges and shaded dens.";
        }

        @Override
        public void displayConservationLog() {
            System.out.println("\n--- Sanctuary Conservation Log [Lion] ---");
            super.displayConservationLog();
            System.out.println("Pride Size   : " + prideSize + " member(s)");
        }
    }

    // Derived class representing sanctuary tigers
    static class Tiger extends SanctuaryAnimal {
        private String stripePatternCode;

        public Tiger(String chipId, String name, int ageYears, String sectorName, String stripePatternCode) {
            super(chipId, name, ageYears, sectorName);
            this.stripePatternCode = stripePatternCode;
        }

        @Override
        public String getFeedingSchedule() {
            return "7-9 kg fresh meat diet with enrichment puzzle feeders and weekly fasting day.";
        }

        @Override
        public String getHabitatManagement() {
            return "Dense bamboo forest habitat featuring deep cooling swim pools and solitary territory.";
        }

        @Override
        public void displayConservationLog() {
            System.out.println("\n--- Sanctuary Conservation Log [Tiger] ---");
            super.displayConservationLog();
            System.out.println("Stripe ID    : " + stripePatternCode);
        }
    }

    // Derived class representing sanctuary bears
    static class Bear extends SanctuaryAnimal {
        private String bearSpecies;

        public Bear(String chipId, String name, int ageYears, String sectorName, String bearSpecies) {
            super(chipId, name, ageYears, sectorName);
            this.bearSpecies = bearSpecies;
        }

        @Override
        public String getFeedingSchedule() {
            return "Seasonal fruits, leafy greens, nuts, oats, and protein treats scattered for foraging.";
        }

        @Override
        public String getHabitatManagement() {
            return "Wooded hill slope with climbing logs, natural digging earth, and cool den caves.";
        }

        @Override
        public void displayConservationLog() {
            System.out.println("\n--- Sanctuary Conservation Log [Bear] ---");
            super.displayConservationLog();
            System.out.println("Sub-Species  : " + bearSpecies);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display menu for sanctuary ranger input
        System.out.println("=== Wildlife Sanctuary Registry ===");
        System.out.println("1. Lion");
        System.out.println("2. Tiger");
        System.out.println("3. Bear");
        System.out.print("Select animal species (1-3): ");
        int option = scanner.nextInt();
        scanner.nextLine(); // Clear input buffer

        System.out.print("Enter Microchip ID: ");
        String chip = scanner.nextLine().trim();

        System.out.print("Enter Animal Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age (years): ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Reserve Sector Name: ");
        String sector = scanner.nextLine().trim();

        // Polymorphic base reference holding selected subclass object
        SanctuaryAnimal resident;
        switch (option) {
            case 1:
                System.out.print("Enter Pride Size: ");
                int pride = scanner.nextInt();
                resident = new Lion(chip, name, age, sector, pride);
                break;
            case 2:
                System.out.print("Enter Stripe Pattern Code (e.g., STR-204): ");
                String stripes = scanner.nextLine().trim();
                resident = new Tiger(chip, name, age, sector, stripes);
                break;
            case 3:
                System.out.print("Enter Bear Species (e.g., Sloth Bear, Himalayan Black Bear): ");
                String species = scanner.nextLine().trim();
                resident = new Bear(chip, name, age, sector, species);
                break;
            default:
                System.out.println("Unrecognized choice. Recording as generic sanctuary animal.");
                resident = new SanctuaryAnimal(chip, name, age, sector);
                break;
        }

        // Invoke overridden display method via runtime polymorphism
        resident.displayConservationLog();

        scanner.close();
    }
}
