/*
 * Program     : BMI Calculator
 * Description : Problem 6 - GCR Java Arrays Level 2
 *               An organization took up an exercise to find the Body Mass Index (BMI) of all the persons in the team. For this create a program to find the BMI and display the height, weight, BMI and status of each individual
 *               Hint =>
 *               Take input for a number of persons
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

// Defines BMICalculator class logic and operations
public class BMICalculator {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number <= 0) {
            System.out.println("Invalid number of persons.");
            return;
        }
        double weight[] = new double[number];
        double height[] = new double[number];
        double bmi[] = new double[number];
        String weightStatus[] = new String[number];
        // Take input for weight and height
        for (int i = 0; i < number; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.print("Enter weight in kg: ");
            weight[i] = scanner.nextDouble();
            System.out.print("Enter height in meters: ");
            height[i] = scanner.nextDouble();
            // Validate condition and branch execution accordingly
            if (weight[i] <= 0 || height[i] <= 0) {
                System.out.println("Invalid input. Please enter positive values.");
                i--;
            }
        }
        // Calculate BMI and weight status
        for (int i = 0; i < number; i++) {
            bmi[i] = weight[i] / (height[i] * height[i]);
            // Validate condition and branch execution accordingly
            if (bmi[i] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] < 25) {
                weightStatus[i] = "Normal";
            } else if (bmi[i] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }
        // Display results
        System.out.println("\nHeight\tWeight\tBMI\tStatus");
        // Iterate through elements to execute core computation
        for (int i = 0; i < number; i++) {
            System.out.println(height[i] + "\t" + weight[i] + "\t" + bmi[i] + "\t" + weightStatus[i]
            );
        }
        // Release input/resource stream
        scanner.close();
    }
}
