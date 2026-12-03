/*
 * Program     : Euclidean
 * Description : Problem 9 - Euclidean distance between two points and the equation of the line
 *               Write a program Euclidean distance between two points as well as the equation of the line using those two points. Use Math functions Math.pow() and Math.sqrt()
 *               Hint =>
 *               Take inputs for 2 points x1, y1, and x2, y2
 * Author      : Ashish Srivastava
 * Date        : 28/09/2026
 */
import java.util.*;

// Defines Euclidean class logic and operations
class Euclidean {
    // Performs distance logic
    public static double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)); //Calculates the Euclidean distance between two points
    }
    // Performs line equation logic
    public static double[] lineEquation(double x1, double y1, double x2, double y2) {
        double equation[] = new double[2];
        equation[0] = (y2 - y1) / (x2 - x1); // slope
        equation[1] = y1 - equation[0] * x1; // y-intercept
        return equation;
    }
    // Entry point of the program
    public static void main(String args[]) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter x1:");
        double x1 = scanner.nextDouble();
        System.out.print("Enter y1:");
        double y1 = scanner.nextDouble();
        System.out.print("Enter x2:");
        double x2 = scanner.nextDouble();
        System.out.print("Enter y2:");
        double y2 = scanner.nextDouble();
        double distance = distance(x1, y1, x2, y2);
        double equation[] = lineEquation(x1, y1, x2, y2);
        System.out.println("Euclidean distance: " + distance);
        System.out.println("Equation of the line: y = " + equation[0] + "*x + " + equation[1]);
        // Release input/resource stream
        scanner.close();
    }
}
