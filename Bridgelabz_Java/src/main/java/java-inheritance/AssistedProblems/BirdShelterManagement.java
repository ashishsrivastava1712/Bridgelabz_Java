/*
 * Program     : Bird Sanctuary Management System
 * Description : Models an aviary sanctuary hierarchy with a base SanctuaryBird
 *               class and Parrot, Eagle, and Penguin subclasses overriding
 *               flight capability and specialized habitat care routines.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class BirdShelterManagement {

    // Parent class storing attributes shared by all sanctuary birds
    static class SanctuaryBird {
        protected String tagId;
        protected String name;
        protected double weightKg;

        // Constructor initializing common bird metadata
        public SanctuaryBird(String tagId, String name, double weightKg) {
            this.tagId = tagId;
            this.name = name;
            this.weightKg = Math.max(0.0, weightKg);
        }

        // Describes flight capability (overridden by subclasses)
        public String describeFlightAbility() {
            return "Capable of moderate flight within sanctuary boundaries.";
        }

        // Describes enclosure and dietary care (overridden by subclasses)
        public String describeCareNeeds() {
            return "Clean aviary perch, fresh water, and routine avian checkups.";
        }

        // Prints complete sanctuary bird card
        public void showBirdProfile() {
            System.out.println("Tag ID         : " + tagId);
            System.out.println("Bird Name      : " + name);
            System.out.printf("Weight         : %.2f kg%n", weightKg);
            System.out.println("Flight Ability : " + describeFlightAbility());
            System.out.println("Care Protocol  : " + describeCareNeeds());
        }
    }

    // Subclass representing parrots with mimicry capability
    static class Parrot extends SanctuaryBird {
        private int vocabularyCount;

        public Parrot(String tagId, String name, double weightKg, int vocabularyCount) {
            super(tagId, name, weightKg);
            this.vocabularyCount = Math.max(0, vocabularyCount);
        }

        @Override
        public String describeFlightAbility() {
            return "Agile short-to-medium canopy flyer with strong maneuvering skills.";
        }

        @Override
        public String describeCareNeeds() {
            return "Tropical warm aviary, nuts/fruits diet, and interactive foraging toys.";
        }

        @Override
        public void showBirdProfile() {
            System.out.println("\n--- Sanctuary Bird [Parrot] ---");
            super.showBirdProfile();
            System.out.println("Mimicked Words : " + vocabularyCount);
        }
    }

    // Subclass representing eagles with high-altitude soaring ability
    static class Eagle extends SanctuaryBird {
        private double maxAltitudeMeters;

        public Eagle(String tagId, String name, double weightKg, double maxAltitudeMeters) {
            super(tagId, name, weightKg);
            this.maxAltitudeMeters = Math.max(0.0, maxAltitudeMeters);
        }

        @Override
        public String describeFlightAbility() {
            return String.format("Powerful high-altitude raptor soaring up to %.0f meters.", maxAltitudeMeters);
        }

        @Override
        public String describeCareNeeds() {
            return "Large open-air flight dome, fresh lean protein diet, and high cliff perches.";
        }

        @Override
        public void showBirdProfile() {
            System.out.println("\n--- Sanctuary Bird [Eagle] ---");
            super.showBirdProfile();
            System.out.printf("Max Altitude   : %.0f m%n", maxAltitudeMeters);
        }
    }

    // Subclass representing flightless swimming penguins
    static class Penguin extends SanctuaryBird {
        private double swimSpeedKmph;

        public Penguin(String tagId, String name, double weightKg, double swimSpeedKmph) {
            super(tagId, name, weightKg);
            this.swimSpeedKmph = Math.max(0.0, swimSpeedKmph);
        }

        @Override
        public String describeFlightAbility() {
            return String.format("Flightless on land, but excels underwater at %.1f km/h.", swimSpeedKmph);
        }

        @Override
        public String describeCareNeeds() {
            return "Chilled aquatic habitat with filtered saltwater pool and fresh fish diet.";
        }

        @Override
        public void showBirdProfile() {
            System.out.println("\n--- Sanctuary Bird [Penguin] ---");
            super.showBirdProfile();
            System.out.printf("Swim Speed     : %.1f km/h%n", swimSpeedKmph);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display menu of bird species managed in the sanctuary
        System.out.println("=== Bird Sanctuary Registry ===");
        System.out.println("1. Parrot");
        System.out.println("2. Eagle");
        System.out.println("3. Penguin");
        System.out.print("Choose bird species (1-3): ");
        int option = scanner.nextInt();
        scanner.nextLine(); // Clear input buffer

        System.out.print("Enter Sanctuary Tag ID: ");
        String tag = scanner.nextLine().trim();

        System.out.print("Enter Bird Name: ");
        String birdName = scanner.nextLine().trim();

        System.out.print("Enter Weight (kg): ");
        double weight = scanner.nextDouble();

        // Construct appropriate subclass through base reference
        SanctuaryBird bird;
        switch (option) {
            case 1:
                System.out.print("Enter Learned Vocabulary Count: ");
                int words = scanner.nextInt();
                bird = new Parrot(tag, birdName, weight, words);
                break;
            case 2:
                System.out.print("Enter Max Soaring Altitude (meters): ");
                double altitude = scanner.nextDouble();
                bird = new Eagle(tag, birdName, weight, altitude);
                break;
            case 3:
                System.out.print("Enter Swimming Speed (km/h): ");
                double speed = scanner.nextDouble();
                bird = new Penguin(tag, birdName, weight, speed);
                break;
            default:
                System.out.println("Unrecognized species. Recording as general sanctuary bird.");
                bird = new SanctuaryBird(tag, birdName, weight);
                break;
        }

        // Polymorphically display species details
        bird.showBirdProfile();

        scanner.close();
    }
}
