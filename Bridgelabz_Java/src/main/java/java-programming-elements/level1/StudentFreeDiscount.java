/*
 * Program     : Student Free Discount
 * Description : Implements Student Free Discount as part of JavaProgrammingElements practice exercises.
 *               The program reads input values from the user, processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
import java.util.Scanner;

// Defines StudentFeeDiscount class logic and operations
class StudentFeeDiscount {
    // Entry point of the program
    public static void main(String[] args) {
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student fee: ");
        double fee = scanner.nextDouble();
        System.out.print("Enter discount percentage: ");
        double discountPercent = scanner.nextDouble();
        double discount = (fee * discountPercent) / 100;
        double finalFee = fee - discount;
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
        // Release input/resource stream
        scanner.close();
    }
}
