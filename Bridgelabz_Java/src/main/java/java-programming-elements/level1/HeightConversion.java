/*
 * Program     : Height Conversion
 * Description : Implements Height Conversion as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines HeightConversion class logic and operations
class HeightConversion {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your height in centimeters: ");
        double heightInCm = scanner.nextDouble();
        double inchesPerFoot = 12;
        double cmPerInch = 2.54;
        double totalInches = heightInCm / cmPerInch;
        double feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches % inchesPerFoot;
        System.out.println("Your Height in cm is " + heightInCm + " while in feet is " + feet + " and inches is " + remainingInches);
        // Release input/resource stream
        scanner.close();
    }
}
