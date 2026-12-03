/*
 * Program     : Student Marks2 D
 * Description : Problem 9 - GCR Java Arrays Level 2
 *               Rewrite the  program 8 to store the marks of the students in physics, chemistry, and maths in a 2D array and then compute the percentage and grade
 *               Hint =>
 *               All the steps are the same as the problem 8 except the marks are stored in a 2D array
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

// Defines StudentMarks2D class logic and operations
public class StudentMarks2D {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number <= 0) {
            System.out.println("Invalid number of students.");
            return;
        }
        double marks[][] = new double[number][3];
        double percentage[] = new double[number];
        String grade[] = new String[number];
        // Take marks input
        for (int i = 0; i < number; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.print("Enter Physics marks: ");
            marks[i][0] = scanner.nextDouble();
            System.out.print("Enter Chemistry marks: ");
            marks[i][1] = scanner.nextDouble();
            System.out.print("Enter Maths marks: ");
            marks[i][2] = scanner.nextDouble();
            // Validate condition and branch execution accordingly
            if (marks[i][0] < 0 || marks[i][1] < 0 || marks[i][2] < 0) {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
            }
        }
        // Calculate percentage and grade
        for (int i = 0; i < number; i++) {
            percentage[i] =
                    (marks[i][0] + marks[i][1] + marks[i][2]) / 3;

            // Validate condition and branch execution accordingly
            if (percentage[i] >= 90) {
                grade[i] = "A";
            } else if (percentage[i] >= 80) {
                grade[i] = "B";
            } else if (percentage[i] >= 70) {
                grade[i] = "C";
            } else if (percentage[i] >= 60) {
                grade[i] = "D";
            } else if (percentage[i] >= 50) {
                grade[i] = "E";
            } else {
                grade[i] = "F";
            }
        }
        // Display results
        System.out.println("\nPhysics\tChemistry\tMaths\tPercentage\tGrade");
        // Iterate through elements to execute core computation
        for (int i = 0; i < number; i++) {
            System.out.println(
                    marks[i][0] + "\t" +
                    marks[i][1] + "\t\t" +
                    marks[i][2] + "\t" +
                    percentage[i] + "\t\t" +
                    grade[i]
            );
        }
        // Release input/resource stream
        scanner.close();
    }
}
