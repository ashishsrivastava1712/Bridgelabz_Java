/*
 * Program     : Area Of Circle
 * Description : Problem 2 : Java Class And Object Level 1
 *               Program to Compute Area of a Circle
 *               Problem Statement: Write a program to create a Circle class with an attribute radius. Add methods to calculate and display the area and circumference of the circle.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */
import java.util.Scanner;

// Defines Circle class logic and operations
class Circle {
    double radius; 
    // Performs area logic
    double area() { 
        return 3.14 * radius * radius; 
    }
    double circumference() { //Method to calculate the circumference of the circle
        return 2 * 3.14 * radius; 
    }
    void display() { //Method to display the area and circumference of the circle
        System.out.println("Area: " + area());
        System.out.println("Circumference: " + circumference()); 
    }
}
// Defines AreaOfCircle class logic and operations
public class AreaOfCircle {
    public static void main(String args[]) { //Main method to test the class
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        Circle c = new Circle(); 
        c.radius = scanner.nextDouble(); 
        c.display(); 
        // Release input/resource stream
        scanner.close();
    }
}
