/*
 * Program     : Largest Second Largest
 * Description : Problem 3 - GCR Java Arrays Level 2
 *               Create a program to store the digits of the number in an array and find the largest and second largest element of the array.
 *               Hint =>
 *               Create a number variable and Take user input.
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

// Defines LargestSecondLargest class logic and operations
public class LargestSecondLargest {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if (number < 0) {
            System.out.println("Invalid number.");
            return;
        }
        int maxDigit = 10;
        int digits[] = new int[maxDigit];
        int index = 0;
        // Store digits in array
        while (number != 0 && index < maxDigit) {
            digits[index] = number % 10;
            number /= 10;
            index++;
        }
        int largest = 0;
        int secondLargest = 0;
        // Find largest and second largest
        for (int i = 0; i < index; i++) {
            // Validate condition and branch execution accordingly
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        System.out.println("Largest digit = " + largest);
        System.out.println("Second largest digit = " + secondLargest);
        // Release input/resource stream
        scanner.close();
    }
}
