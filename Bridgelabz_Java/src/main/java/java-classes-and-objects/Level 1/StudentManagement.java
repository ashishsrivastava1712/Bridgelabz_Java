/*
 * Program     : Student Grade and Record Management
 * Description : Encapsulates student academic records (name, roll number, score, and
 *               computed letter grade) in a LearnerRecord class and evaluates grades
 *               from user-entered percentage marks.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class StudentManagement {

    // Encapsulated model class storing student identity and evaluated grade
    static class LearnerRecord {
        private final String studentName;
        private final String rollNumber;
        private double marks;
        private String grade;

        // Constructs a student record and computes the corresponding grade
        public LearnerRecord(String studentName, String rollNumber, double marks) {
            this.studentName = studentName;
            this.rollNumber = rollNumber;
            setMarks(marks);
        }

        public String getStudentName() {
            return studentName;
        }

        public String getRollNumber() {
            return rollNumber;
        }

        public double getMarks() {
            return marks;
        }

        public String getGrade() {
            return grade;
        }

        // Clamps marks within 0..100 and recalculates letter grade immediately
        public void setMarks(double marks) {
            if (marks < 0.0) {
                this.marks = 0.0;
            } else if (marks > 100.0) {
                this.marks = 100.0;
            } else {
                this.marks = marks;
            }
            this.grade = evaluateGrade(this.marks);
        }

        // Maps numerical marks onto a standard academic grading scale
        private String evaluateGrade(double score) {
            if (score >= 90.0) {
                return "A+ (Outstanding)";
            } else if (score >= 80.0) {
                return "A (Excellent)";
            } else if (score >= 70.0) {
                return "B (Good)";
            } else if (score >= 60.0) {
                return "C (Satisfactory)";
            } else if (score >= 45.0) {
                return "D (Pass)";
            } else {
                return "F (Needs Improvement)";
            }
        }

        // Outputs formatted academic report card
        public void printReportCard() {
            System.out.println("\n========= STUDENT REPORT CARD =========");
            System.out.println("Name        : " + studentName);
            System.out.println("Roll Number : " + rollNumber);
            System.out.printf("Marks       : %.2f / 100.00%n", marks);
            System.out.println("Grade       : " + grade);
            System.out.println("=======================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Academic Record System ===");
        // Capture student details from user
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Roll Number: ");
        String roll = scanner.nextLine().trim();

        System.out.print("Enter Marks Obtained (0 - 100): ");
        double score = scanner.nextDouble();

        // Instantiate LearnerRecord and print computed report card
        LearnerRecord learner = new LearnerRecord(name, roll, score);
        learner.printReportCard();

        scanner.close();
    }
}
