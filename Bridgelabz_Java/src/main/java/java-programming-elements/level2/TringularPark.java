/*
 * Program     : Tringular Park
 * Description : Implements Tringular Park as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines TriangularPark class logic and operations
class TriangularPark {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner input = new Scanner(System.in);
        System.out.print("Enter side1 in meters: ");
        double side1 = input.nextDouble();
        System.out.print("Enter side2 in meters: ");
        double side2 = input.nextDouble();
        System.out.print("Enter side3 in meters: ");
        double side3 = input.nextDouble();
        double perimeter = side1 + side2 + side3;
        double totaldistance = 5000;
        double rounds = totaldistance / perimeter;
        System.out.println("The total number of rounds the athlete "
                + "will run is " + rounds
                + " to complete 5 km");
        // Release input/resource stream
        input.close();
    }
}
