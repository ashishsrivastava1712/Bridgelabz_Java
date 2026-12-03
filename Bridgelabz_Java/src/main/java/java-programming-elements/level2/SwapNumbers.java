/*
 * Program     : Swap Numbers
 * Description : Implements Swap Numbers as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines SwapNumbers class logic and operations
class SwapNumbers {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number1: ");
        int number1 = scanner.nextInt();
        System.out.print("Enter number2: ");
        int number2 = scanner.nextInt();
        int temporary = number1;
        number1 = number2;
        number2 = temporary;
        System.out.println("The swapped numbers are "
                + number1 + " and " + number2);
        // Release input/resource stream
        scanner.close();
    }
}
