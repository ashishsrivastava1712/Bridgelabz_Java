/*
 * Program     : Kilometers To Mile
 * Description : Implements Kilometers To Mile as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines KilometerToMile class logic and operations
class KilometerToMile {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        double km;
        double milesPerKm = 1.6;
        System.out.print("Enter distance in kilometers: ");
        km = scanner.nextDouble();
        double miles = km / milesPerKm;
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        // Release input/resource stream
        scanner.close();
    }
}
