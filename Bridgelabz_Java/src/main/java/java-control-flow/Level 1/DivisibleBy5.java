/*
 * Program     : Divisible By5
 * Description : Problem 1 - GCR Control Flow Level 1
 *               Write a program to check if a number is divisible by 5
 *               I/P => number
 *               O/P => Is the number ___ divisible by 5? ___
 * Author      : Ashish Srivastava
 * Date        : 25/09/2026
 */
import java.util.Scanner;

// Defines DivisibleBy5 class logic and operations
class DivisibleBy5{
    // Entry point of the program
    public static void main(String args[]){
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        // Validate condition and branch execution accordingly
        if(number%5==0){
            System.out.println("The number " + number + " is divisible by 5");
        }else{
            System.out.println("The number " + number + " is not divisible by 5");
        }
        // Release input/resource stream
        scanner.close();
    }
}
