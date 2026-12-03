/*
 * Program     : BMI Calculator
 * Description : Problem 7 - GCR Control Flow Level 2
 *               Create a program to find the BMI of a person
 *               Hint =>
 *               Take user input in double for the weight (in kg) of the person and height (in cm) for the person and store it in the corresponding variable.
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines BMICalculator class logic and operations
class BMICalculator {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter weight in kg:");
        double weight = scanner.nextDouble();
        System.out.print("Enter height in cm:");
        double heightInCm = scanner.nextDouble();
        double heightInMeter = heightInCm / 100;
        double bmi = weight / (heightInMeter * heightInMeter);
        String status;
        // Validate condition and branch execution accordingly
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal weight";
        } else if (bmi < 30) {
            status = "Overweight";
        } else {
            status = "Obese";
        }
        System.out.println("BMI is" + bmi);
        System.out.println("Weight status:" + status);
        // Release input/resource stream
        scanner.close();
    }
}
