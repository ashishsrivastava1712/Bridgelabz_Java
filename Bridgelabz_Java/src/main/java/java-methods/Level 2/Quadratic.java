/*
 * Program     : Quadratic
 * Description : Problem 11 - GCR Array Method Level 2
 *               Write a program Quadratic to find the roots of the equation ax2+ bx + c. Use Math functions Math.pow() and Math.sqrt()
 *               Hint =>
 *               Take a, b, and c as input values to find the roots of x.
 * Author      : Ashish Srivastava
 * Date        : 27/09/2026
 */
import java.util.Scanner;

// Defines Quadratic class logic and operations
public class Quadratic {
    // Performs find roots logic
    public double[] findRoots(double a, double b, double c) {
        double delta = Math.pow(b, 2) - 4 * a * c;
        // Validate condition and branch execution accordingly
        if (delta >= 0) {
            double[] roots = new double[2];
            roots[0] = (-b + Math.sqrt(delta)) / (2 * a);
            roots[1] = (-b - Math.sqrt(delta)) / (2 * a);
            return roots;
        } else {
            return new double[0]; //return empty array if delta is negative
        }
    }
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = scanner.nextDouble();
        System.out.print("Enter b: ");
        double b = scanner.nextDouble();
        System.out.print("Enter c: ");
        double c = scanner.nextDouble();
        Quadratic obj = new Quadratic();
        double[] roots = obj.findRoots(a, b, c);
        // Validate condition and branch execution accordingly
        if (roots.length == 0) {
            System.out.println("No real roots found");
        } else if (roots.length == 1) {
            System.out.println("Only one root found: " + roots[0]);
        } else {
            System.out.println("Two roots found: " + roots[0] + " and " + roots[1]);
        }
        // Release input/resource stream
        scanner.close();
    }
}
