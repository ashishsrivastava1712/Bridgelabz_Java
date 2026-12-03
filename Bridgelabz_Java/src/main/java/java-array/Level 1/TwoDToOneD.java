/*
 * Program     : Two D To One D
 * Description : Problem 9 - GCR Java Arrays Level 1
 *               Working with Multi-Dimensional Arrays. Write a Java program to create a 2D Array and Copy the 2D Array into a single dimension array
 *               Hint =>
 *               Take user input for rows and columns, create a 2D array (Matrix), and take the user input
 * Author      : Ashish Srivastava
 * Date        : 26/09/2026
 */
import java.util.Scanner;

public class TwoDToOneD {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of rows: "); 
        int rows = scanner.nextInt(); // Taking User Input for rows
        System.out.print("Enter number of columns: ");
        int columns = scanner.nextInt(); // Taking User Input for columns
        int matrix[][] = new int[rows][columns]; //Initializing the matrix with number of rows and columns
        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = scanner.nextInt(); // Taking User Input for matrix elements
            }
        }
        int array[] = new int[rows * columns]; //Initializing the 1D array with size equal to the product of rows and columns
        int index = 0; 
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[index] = matrix[i][j]; // Assigning the elements of the 2D array to the 1D array
                index++; // Incrementing the index
            }
        }
        System.out.println("1D Array:"); // Printing the 1D array
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        scanner.close();
    }
}
