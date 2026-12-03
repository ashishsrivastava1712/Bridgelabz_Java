/*
 * Program     : Friend Comparison
 * Description : Problem 8 - GCR Control Flow Level 2
 *               Create a program to find the youngest friends among 3 Amar, Akbar, and Anthony based on their ages and the tallest among the friends based on their heights
 *               Hint =>
 *               Take user input for the age and height of the 3 friends and store it in a variable
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines FriendComparison class logic and operations
class FriendComparison {
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Amar's age:");
        int amarage = scanner.nextInt();
        System.out.print("Enter Akbar's age:");
        int akbarage = scanner.nextInt();
        System.out.print("Enter Anthony's age:");
        int anthonyage = scanner.nextInt();
        System.out.print("Enter Amar's height in cm:");
        double amarheight = scanner.nextDouble();
        System.out.print("Enter Akbar's height in cm:");
        double akbarheight = scanner.nextDouble();
        System.out.print("Enter Anthony's height in cm:");
        double anthonyheight = scanner.nextDouble();
        String youngestfriend;
        // Validate condition and branch execution accordingly
        if (amarage <= akbarage && amarage <= anthonyage) {
            youngestfriend = "Amar";
        } else if (akbarage <= amarage && akbarage <= anthonyage) {
            youngestfriend = "Akbar";
        } else {
            youngestfriend = "Anthony";
        }
        String tallestfriend;
        // Validate condition and branch execution accordingly
        if (amarheight >= akbarheight && amarheight >= anthonyheight) {
            tallestfriend = "Amar";
        } else if (akbarheight >= amarheight
                && akbarheight >= anthonyheight) {
            tallestfriend = "Akbar";
        } else {
            tallestfriend = "Anthony";
        }
        System.out.println("The youngest friend is " + youngestfriend);
        System.out.println("The tallest friend is " + tallestfriend);
        // Release input/resource stream
        scanner.close();
    }
}
