/*
 * Program     : Purchase Price
 * Description : Implements Purchase Price as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines PurchasePrice class logic and operations
class PurchasePrice {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter unit price: ");
        double unitPrice = scanner.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        double totalPrice = unitPrice * quantity;
        System.out.println("The total purchase price is INR " + totalPrice + " if the quantity " + quantity + " and unit price is INR " + unitPrice);
        // Release input/resource stream
        scanner.close();
    }
}
