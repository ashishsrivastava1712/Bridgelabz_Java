/*
 * Program     : Animal Shelter Management System
 * Description : Demonstrates inheritance and runtime polymorphism using a base
 *               ShelterAnimal class extended by Cat, Dog, and Bird classes, each
 *               overriding feeding schedules and daily care requirements.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class AnimalShelterManagement {

    // Base class representing any rescued animal in the shelter
    static class ShelterAnimal {
        protected String name;
        protected int ageYears;
        protected String healthStatus;

        // Constructor initializing shared animal fields
        public ShelterAnimal(String name, int ageYears, String healthStatus) {
            this.name = name;
            this.ageYears = Math.max(0, ageYears);
            this.healthStatus = healthStatus;
        }

        // Base feeding routine overridden by specific animal subclasses
        public String getFeedingPlan() {
            return "Standard balanced shelter diet twice daily.";
        }

        // Base care routine overridden by specific animal subclasses
        public String getCareRoutine() {
            return "Routine wellness check and clean bedding.";
        }

        // Displays common animal information along with polymorphic care details
        public void displayShelterRecord() {
            System.out.println("Name          : " + name);
            System.out.println("Age           : " + ageYears + " year(s)");
            System.out.println("Health Status : " + healthStatus);
            System.out.println("Feeding Plan  : " + getFeedingPlan());
            System.out.println("Care Routine  : " + getCareRoutine());
        }
    }

    // Derived class for rescued cats
    static class Cat extends ShelterAnimal {
        private boolean indoorPreferred;

        public Cat(String name, int ageYears, String healthStatus, boolean indoorPreferred) {
            super(name, ageYears, healthStatus);
            this.indoorPreferred = indoorPreferred;
        }

        @Override
        public String getFeedingPlan() {
            return "Protein-rich wet & dry feline kibble twice a day with fresh water.";
        }

        @Override
        public String getCareRoutine() {
            String spaceNote = indoorPreferred ? "quiet indoor climbing enclosure" : "supervised patio access";
            return "Daily litter sanitation, gentle brushing, and " + spaceNote + ".";
        }

        @Override
        public void displayShelterRecord() {
            System.out.println("\n--- Shelter Profile [Cat] ---");
            super.displayShelterRecord();
            System.out.println("Indoor Pref.  : " + (indoorPreferred ? "Yes" : "No"));
        }
    }

    // Derived class for rescued dogs
    static class Dog extends ShelterAnimal {
        private String breed;

        public Dog(String name, int ageYears, String healthStatus, String breed) {
            super(name, ageYears, healthStatus);
            this.breed = breed;
        }

        @Override
        public String getFeedingPlan() {
            return "Measured canine kibble and boiled vegetables split into morning and evening meals.";
        }

        @Override
        public String getCareRoutine() {
            return "Two 30-minute leash walks daily, obedience socialization, and coat grooming.";
        }

        @Override
        public void displayShelterRecord() {
            System.out.println("\n--- Shelter Profile [Dog] ---");
            super.displayShelterRecord();
            System.out.println("Breed         : " + breed);
        }
    }

    // Derived class for rescued birds
    static class Bird extends ShelterAnimal {
        private double wingSpanCm;

        public Bird(String name, int ageYears, String healthStatus, double wingSpanCm) {
            super(name, ageYears, healthStatus);
            this.wingSpanCm = Math.max(0.0, wingSpanCm);
        }

        @Override
        public String getFeedingPlan() {
            return "Fresh seed mix, chopped seasonal fruits, and mineral grit daily.";
        }

        @Override
        public String getCareRoutine() {
            return "Spacious flight aviary with natural wooden perches and daily water misting.";
        }

        @Override
        public void displayShelterRecord() {
            System.out.println("\n--- Shelter Profile [Bird] ---");
            super.displayShelterRecord();
            System.out.printf("Wingspan      : %.1f cm%n", wingSpanCm);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt shelter volunteer to choose an animal category
        System.out.println("=== Animal Shelter Intake ===");
        System.out.println("1. Cat");
        System.out.println("2. Dog");
        System.out.println("3. Bird");
        System.out.print("Select animal type (1-3): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume trailing newline

        System.out.print("Enter Animal Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age (years): ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Health Status (e.g., Healthy, Recovering): ");
        String health = scanner.nextLine().trim();

        // Polymorphic reference pointing to the chosen subclass instance
        ShelterAnimal animal;
        switch (choice) {
            case 1:
                System.out.print("Prefers indoor space? (true/false): ");
                boolean indoor = scanner.nextBoolean();
                animal = new Cat(name, age, health, indoor);
                break;
            case 2:
                System.out.print("Enter Dog Breed: ");
                String breed = scanner.nextLine().trim();
                animal = new Dog(name, age, health, breed);
                break;
            case 3:
                System.out.print("Enter Wingspan (cm): ");
                double wingspan = scanner.nextDouble();
                animal = new Bird(name, age, health, wingspan);
                break;
            default:
                System.out.println("Invalid option selected. Creating generic shelter animal profile.");
                animal = new ShelterAnimal(name, age, health);
                break;
        }

        // Dynamic dispatch invokes overridden methods for the actual object type
        animal.displayShelterRecord();

        scanner.close();
    }
}
