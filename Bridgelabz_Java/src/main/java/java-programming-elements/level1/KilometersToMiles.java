/*
 * Program     : Kilometers To Miles
 * Description : Implements Kilometers To Miles as part of JavaProgrammingElements practice exercises.
 *               The program processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
// Defines KilometersToMiles class logic and operations
class KilometersToMiles {
    // Entry point of the program
    public static void main(String[] args) {
        double distanceInKm = 10.8;
        double milesPerKm = 1.6;
        double distanceInMiles = distanceInKm * milesPerKm;
        System.out.println("The distance " + distanceInKm
                + " km in miles is " + distanceInMiles);
    }
}
