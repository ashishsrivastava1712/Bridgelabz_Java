/*
 * Program     : Dynamic Largest Second Largest
 * Description : Problem 4 - GCR Java Arrays Level 2
 *               Rework the program 2, especially the Hint f where if index equals maxDigit, we break from the loop. Here we want to modify to Increase the size of the array i,e maxDigit by 10 if the index is equal to maxDigit. This is done to consider all digits to find the largest and second-largest number
 *               Hint =>
 *               In Hint f inside the loop if the index is equal to maxDigit, increase maxDigit and make digits array to store more elements.
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

// Defines DynamicLargestSecondLargest class logic and operations
public class DynamicLargestSecondLargest {
    // Entry point of the program
    public static void main(String args[]) {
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
        // Repeat processing while the loop condition holds true
        while (number != 0) {
            // Validate condition and branch execution accordingly
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                // Iterate through elements to execute core computation
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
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
