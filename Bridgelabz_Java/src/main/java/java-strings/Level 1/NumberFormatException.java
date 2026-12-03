/*
 * Program     : Number Format Exception
 * Description : Problem 7 - Java String Level 1
 *               Write a program to demonstrate NumberFormatException
 *               Hint =>
 *               Define a variable to take user input as a String
 * Author      : Ashish Srivastava
 * Date        : 29/09/2026
 */
import java.util.Scanner;

class NumberFormatExceptionDemo {
    public static void generateException(String text) { //method to generate NumberFormatException
        int number = Integer.parseInt(text); //Converting string to integer
        System.out.println("Number: " + number); //Printing the number
    }
    public static void handleException(String text) {
        try {
            int number = Integer.parseInt(text); //Converting string to integer
            System.out.println("Number: " + number); //Printing the number
        } catch (NumberFormatException exception) {
            System.out.println("NumberFormatException handled: " + exception.getMessage()); //Catching the NumberFormatException
        } catch (RuntimeException exception) {
            System.out.println("RuntimeException handled: " + exception.getMessage()); //Catching the RuntimeException
        }
    }
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number as text:");
        String text = scanner.next();
        try {
            generateException(text);
        } catch (NumberFormatException exception) {
            System.out.println("Exception generated: " + exception.getMessage());
        }
        handleException(text);
        scanner.close();
    }
}
