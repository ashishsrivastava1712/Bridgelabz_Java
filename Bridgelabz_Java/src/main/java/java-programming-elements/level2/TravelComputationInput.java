/*
 * Program     : Travel Computation Input
 * Description : Implements Travel Computation Input as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines TravelComputationInput class logic and operations
class TravelComputationInput {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter starting city: ");
        String fromCity = scanner.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = scanner.nextLine();
        System.out.print("Enter final city: ");
        String toCity = scanner.nextLine();
        System.out.print("Enter distance from " + fromCity
                + " to " + viaCity + ": ");
        double distanceFromToVia = scanner.nextDouble();
        System.out.print("Enter distance from " + viaCity
                + " to " + toCity + ": ");
        double distanceViaToFinalCity = scanner.nextDouble();
        System.out.print("Enter time from " + fromCity
                + " to " + viaCity + " in minutes: ");
        int timeFromToVia = scanner.nextInt();
        System.out.print("Enter time from " + viaCity
                + " to " + toCity + " in minutes: ");
        int timeViaToFinalCity = scanner.nextInt();
        double totalDistance = distanceFromToVia
                + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;
        System.out.println("The Total Distance travelled by " + name
                + " from " + fromCity + " to " + toCity
                + " via " + viaCity + " is " + totalDistance
                + " km and the Total Time taken is "
                + totalTime + " minutes");

        // Release input/resource stream
        scanner.close();
    }
}
