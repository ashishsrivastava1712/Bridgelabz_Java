/*
 * Program     : Handshakes
 * Description : Problem 2 - GCR Array Method Level 1
 *               Create a program to find the maximum number of handshakes among N number of students.
 *               Hint =>
 *               Get integer input for number of students
 * Author      : Ashish Srivastava
 * Date        : 27/09/2026
 */
import java.util.Scanner;

// Defines Handshakes class logic and operations
class Handshakes {
    // Performs calculate handshakes logic
    public int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2; //calculating the number of handshakes
    }
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n = scanner.nextInt(); //asking the user to enter the number of students
        Handshakes obj = new Handshakes();
        int handshakes = obj.calculateHandshakes(n); //calling the method to calculate the number of handshakes
        System.out.println("Maximum number of handshakes: " + handshakes); 
        // Release input/resource stream
        scanner.close();
    }
}
