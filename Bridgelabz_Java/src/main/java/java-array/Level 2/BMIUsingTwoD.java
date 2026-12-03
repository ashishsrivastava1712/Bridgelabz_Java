/*
 * Program     : BMI Using Two D
 * Description : Problem 7 - GCR Java Arrays Level 2
 *               Rewrite the above program using multi-dimensional array to store height, weight, and BMI in 2D array for all the persons
 *               Hint =>
 *               Take input for a number of persons
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

// Defines BMIUsingTwoD class logic and operations
public class BMIUsingTwoD {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = scanner.nextInt();

        // Validate condition and branch execution accordingly
        if (number <= 0) {
            System.out.println("Invalid number of persons.");
            return;
        }
        double personData[][] = new double[number][3];
        String weightStatus[] = new String[number];
        // Iterate through elements to execute core computation
        for (int i = 0; i < number; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.print("Enter weight in kg: ");
            personData[i][0] = scanner.nextDouble();
            System.out.print("Enter height in meters: ");
            personData[i][1] = scanner.nextDouble();
            // Validate condition and branch execution accordingly
            if (personData[i][0] <= 0 || personData[i][1] <= 0) {
                System.out.println("Invalid input. Please enter positive values.");
                i--;
            }
        }
        // Calculate BMI and status
        for (int i = 0; i < number; i++) {
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
            // Validate condition and branch execution accordingly
            if (personData[i][2] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] < 25) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display results
        System.out.println("\nWeight\tHeight\tBMI\tStatus");

        // Iterate through elements to execute core computation
        for (int i = 0; i < number; i++) {
            System.out.println(
                    personData[i][0] + "\t" +
                    personData[i][1] + "\t" +
                    personData[i][2] + "\t" +
                    weightStatus[i]
            );
        }

        // Release input/resource stream
        scanner.close();
    }
}
