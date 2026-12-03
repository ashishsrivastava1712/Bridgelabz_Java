/*
 * Program     : Student Marks
 * Description : Problem 8 - GCR Java Arrays Level 2
 *               Create a program to take input marks of students in 3 subjects physics, chemistry, and maths. Compute the percentage and then calculate the grade  as per the following guidelines
 *               Hint =>
 *               Take input for the number of students
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

// Defines StudentMarks class logic and operations
public class StudentMarks {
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
        double physics[] = new double[number];
        double chemistry[] = new double[number];
        double maths[] = new double[number];
        double percentage[] = new double[number];
        String grade[] = new String[number];
        // Take marks input
        for (int i = 0; i < number; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.print("Enter Physics marks: ");
            physics[i] = scanner.nextDouble();
            System.out.print("Enter Chemistry marks: ");
            chemistry[i] = scanner.nextDouble();
            System.out.print("Enter Maths marks: ");
            maths[i] = scanner.nextDouble();
            // Validate condition and branch execution accordingly
            if (physics[i] < 0 || chemistry[i] < 0 || maths[i] < 0) {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
            }
        }
        // Calculate percentage and grade
        for (int i = 0; i < number; i++) {
            percentage[i] =
                    (physics[i] + chemistry[i] + maths[i]) / 3;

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
                    physics[i] + "\t" +
                    chemistry[i] + "\t\t" +
                    maths[i] + "\t" +
                    percentage[i] + "\t\t" +
                    grade[i]
            );
        }

        // Release input/resource stream
        scanner.close();
    }
}
