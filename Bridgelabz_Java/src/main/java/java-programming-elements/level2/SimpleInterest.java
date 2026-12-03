/*
 * Program     : Simple Interest
 * Description : Implements Simple Interest as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines SimpleInterest class logic and operations
class SimpleInterest {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter principal: ");
        double principal = scanner.nextDouble();
        System.out.print("Enter rate of interest: ");
        double rate = scanner.nextDouble();
        System.out.print("Enter time: ");
        double time = scanner.nextDouble();
        double simpleInterest =
                (principal * rate * time) / 100;
        System.out.println("The Simple Interest is "
                + simpleInterest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time);
        // Release input/resource stream
        scanner.close();
    }
}
