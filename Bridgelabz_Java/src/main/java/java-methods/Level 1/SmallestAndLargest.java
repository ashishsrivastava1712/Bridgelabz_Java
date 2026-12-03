/*
 * Program     : Smallest And Largest
 * Description : Problem 8 - GCR Array Method Level 1
 *               Write a program to find the smallest and the largest of the 3 numbers.
 *               Hint =>
 *               Take user input for 3 numbers
 * Author      : Ashish Srivastava
 * Date        : 27/09/2026
 */
import java.util.Scanner;

// Defines SmallestAndLargest class logic and operations
class SmallestAndLargest {
    // Performs find smallest and largest logic
    public int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = number1;
        int largest = number1;
        // Validate condition and branch execution accordingly
        if (number2 < smallest) {
            smallest = number2;
        }
        // Validate condition and branch execution accordingly
        if (number3 < smallest) {
            smallest = number3;
        }
        // Validate condition and branch execution accordingly
        if (number2 > largest) {
            largest = number2;
        }
        // Validate condition and branch execution accordingly
        if (number3 > largest) {
            largest = number3;
        }
        return new int[]{smallest, largest};
    }
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number 1:");
        int number1 = scanner.nextInt();
        System.out.print("Enter number 2:");
        int number2 = scanner.nextInt();
        System.out.print("Enter number 3:");
        int number3 = scanner.nextInt();
        SmallestAndLargest obj = new SmallestAndLargest();
        int[] result = obj.findSmallestAndLargest(number1, number2, number3);
        System.out.println("Smallest: " + result[0]);
        System.out.println("Largest: " + result[1]);
        // Release input/resource stream
        scanner.close();
    }
}
