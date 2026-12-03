/*
 * Program     : School Management System
 * Description : Models an academic institution hierarchy with a base SchoolPerson
 *               class extended by Teacher, Student, and Staff subclasses, each
 *               defining specialized attributes and overriding role descriptions.
 * Author      : Ashish Srivastava
 * Date        : 06/10/2026
 */
package main.java.inheritance.assistedproblems;

import java.util.Scanner;

public class SchoolManagementSystem {

    // Base class capturing identity details common to everyone at school
    static class SchoolPerson {
        protected String personId;
        protected String fullName;
        protected int age;

        // Constructor initializing shared school directory fields
        public SchoolPerson(String personId, String fullName, int age) {
            this.personId = personId;
            this.fullName = fullName;
            this.age = Math.max(1, age);
        }

        // Returns campus responsibility summary (overridden by subclasses)
        public String getCampusRole() {
            return "General school community member.";
        }

        // Displays formatted identity card
        public void displayProfile() {
            System.out.println("ID Number   : " + personId);
            System.out.println("Full Name   : " + fullName);
            System.out.println("Age         : " + age);
            System.out.println("Campus Role : " + getCampusRole());
        }
    }

    // Derived class representing teaching faculty
    static class Teacher extends SchoolPerson {
        private String subject;
        private int experienceYears;

        public Teacher(String personId, String fullName, int age, String subject, int experienceYears) {
            super(personId, fullName, age);
            this.subject = subject;
            this.experienceYears = Math.max(0, experienceYears);
        }

        @Override
        public String getCampusRole() {
            return "Conducts " + subject + " classes, designs assessments, and mentors students.";
        }

        @Override
        public void displayProfile() {
            System.out.println("\n--- School Directory [Teacher] ---");
            super.displayProfile();
            System.out.println("Subject     : " + subject);
            System.out.println("Experience  : " + experienceYears + " year(s)");
        }
    }

    // Derived class representing enrolled students
    static class Student extends SchoolPerson {
        private String gradeLevel;
        private double attendancePct;

        public Student(String personId, String fullName, int age, String gradeLevel, double attendancePct) {
            super(personId, fullName, age);
            this.gradeLevel = gradeLevel;
            this.attendancePct = Math.max(0.0, Math.min(100.0, attendancePct));
        }

        @Override
        public String getCampusRole() {
            return "Attends " + gradeLevel + " coursework, labs, and co-curricular clubs.";
        }

        // Checks whether student meets the 75% exam eligibility requirement
        public boolean isEligibleForExams() {
            return attendancePct >= 75.0;
        }

        @Override
        public void displayProfile() {
            System.out.println("\n--- School Directory [Student] ---");
            super.displayProfile();
            System.out.println("Grade Level : " + gradeLevel);
            System.out.printf("Attendance  : %.1f%% (%s)%n",
                    attendancePct, isEligibleForExams() ? "Exam Eligible" : "Short Attendance");
        }
    }

    // Derived class representing administrative and support staff
    static class Staff extends SchoolPerson {
        private String department;
        private String shiftTiming;

        public Staff(String personId, String fullName, int age, String department, String shiftTiming) {
            super(personId, fullName, age);
            this.department = department;
            this.shiftTiming = shiftTiming;
        }

        @Override
        public String getCampusRole() {
            return "Manages daily operations in the " + department + " department (" + shiftTiming + " shift).";
        }

        @Override
        public void displayProfile() {
            System.out.println("\n--- School Directory [Staff] ---");
            super.displayProfile();
            System.out.println("Department  : " + department);
            System.out.println("Shift       : " + shiftTiming);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for the type of school profile to register
        System.out.println("=== School Directory Registration ===");
        System.out.println("1. Teacher");
        System.out.println("2. Student");
        System.out.println("3. Staff");
        System.out.print("Select role (1-3): ");
        int roleChoice = scanner.nextInt();
        scanner.nextLine(); // Consume trailing newline

        System.out.print("Enter ID Number: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        // Create matching subclass instance via parent reference
        SchoolPerson person;
        switch (roleChoice) {
            case 1:
                System.out.print("Enter Subject Taught: ");
                String subject = scanner.nextLine().trim();
                System.out.print("Enter Years of Teaching Experience: ");
                int exp = scanner.nextInt();
                person = new Teacher(id, name, age, subject, exp);
                break;
            case 2:
                System.out.print("Enter Grade / Class (e.g., Grade 10-B): ");
                String grade = scanner.nextLine().trim();
                System.out.print("Enter Attendance Percentage (0-100): ");
                double attendance = scanner.nextDouble();
                person = new Student(id, name, age, grade, attendance);
                break;
            case 3:
                System.out.print("Enter Department (e.g., Administration, Library): ");
                String dept = scanner.nextLine().trim();
                System.out.print("Enter Shift Timing (Morning / Afternoon): ");
                String shift = scanner.nextLine().trim();
                person = new Staff(id, name, age, dept, shift);
                break;
            default:
                System.out.println("Invalid role selected. Creating general directory entry.");
                person = new SchoolPerson(id, name, age);
                break;
        }

        // Polymorphically display person profile
        person.displayProfile();

        scanner.close();
    }
}
