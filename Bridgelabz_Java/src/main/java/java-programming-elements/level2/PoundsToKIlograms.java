/*
 * Program     : Pounds To K Ilograms
 * Description : Implements Pounds To K Ilograms as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines PoundsToKilograms class logic and operations
class PoundsToKilograms {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter weight in pounds: ");
        double weightInPounds = scanner.nextDouble();
        double kilogramsPerPound = 2.2;
        double weightInKg = weightInPounds / kilogramsPerPound;
        System.out.println("The weight of the person in pound is "
                + weightInPounds + " and in kg is "
                + weightInKg);
        // Release input/resource stream
        scanner.close();
    }
}
