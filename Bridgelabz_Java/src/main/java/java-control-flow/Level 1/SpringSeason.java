/*
 * Program     : Spring Season
 * Description : Problem 7 - GCR Control Flow Level 1
 *               Write a program SpringSeason that takes two int values month and day from the command line and prints “Its a Spring Season” otherwise prints “Not a Spring Season”.
 *               Hint =>
 *               Spring Season is from March 20 to June 20
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines SpringSeason class logic and operations
class SpringSeason {
    // Entry point of the program
    public static void main(String args[]){
        // Initialize scanner to read user input from console
        Scanner scanner= new Scanner(System.in);
        System.out.print("Enter month: ");
        int month = scanner.nextInt();
        System.out.print("Enter day: ");
        int day = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if ((month == 3 && day >= 20) || (month == 4) || (month == 5) || (month == 6 && day <= 20)) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
        // Release input/resource stream
        scanner.close();
    }
}
