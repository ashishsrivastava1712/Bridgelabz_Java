/*
 * Program     : Football Height
 * Description : Problem 6 - GCR Java Arrays Level 1
 *               Create a program to find the mean height of players present in a football team.
 *               Hint =>
 *               The formula to calculate the mean is: mean = sum of all elements / number of elements
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

public class FootballHeight {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        double heights[] = new double[11]; // Declaring an array of size 11 to store the heights
        double sum = 0; // Declaring a variable to store the sum of the heights
        for (int i = 0; i < heights.length; i++) { // Loop to take the heights of the players
            System.out.print("Enter height of player " + (i + 1) + ": "); 
            heights[i] = scanner.nextDouble(); // Taking the user input
        }
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }
        double mean = sum / 11;
        System.out.println("Mean height of the football team = " + mean);
        scanner.close();
    }
}
