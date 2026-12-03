/*
 * Program     : Student Grade
 * Description : Write a program to input marks and 3 subjects physics, chemistry and maths. Compute the percentage and then calculate the grade as per the following guidelines
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines StudentGrade class logic and operations
class StudentGrade {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Physics marks:");
        double physicsMarks = scanner.nextDouble();
        System.out.print("Enter Chemistry marks:");
        double chemistryMarks = scanner.nextDouble();
        System.out.print("Enter Maths marks:");
        double mathsMarks = scanner.nextDouble();
        double totalMarks = physicsMarks + chemistryMarks + mathsMarks;
        double averageMarks = totalMarks / 3;
        String grade;
        String remarks;
        // Validate condition and branch execution accordingly
        if (averageMarks >= 90) {
            grade = "A";
            remarks = "Excellent";
        } else if (averageMarks >= 80) {
            grade = "B";
            remarks = "Very Good";
        } else if (averageMarks >= 70) {
            grade = "C";
            remarks = "Good";
        } else if (averageMarks >= 60) {
            grade = "D";
            remarks = "Average";
        } else {
            grade = "F";
            remarks = "Needs Improvement";
        }
        System.out.println("Average Mark: " + averageMarks);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
        // Release input/resource stream
        scanner.close();
    }
}
