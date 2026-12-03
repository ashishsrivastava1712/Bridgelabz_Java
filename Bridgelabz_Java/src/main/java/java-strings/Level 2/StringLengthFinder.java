/*
 * Program     : String Length Finder
 * Description : Problem 1 - Java String Level 2
 *               Write a program to find and return the length of a string without using the length() method
 *               Hint =>
 *               Take user input using the Scanner next() method
 * Author      : Ashish Srivastava
 * Date        : 29/09/2026
 */
import java.util.Scanner;

class StringLengthFinder {
    public static int findStringLength(String text) { //Method to find the length of the string
        int count = 0; 
        while (true) { //Infinite loop to count each character
            try { //Try block to handle the exception
                text.charAt(count); //Accessing each character of the string
                count++; 
            } catch (StringIndexOutOfBoundsException exception) { //Catching the exception
                break;
            }
        }

        return count;
    }
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = scanner.next();
        int userDefinedLength = findStringLength(text);
        int builtInLength = text.length();
        System.out.println("Length using user-defined method: " + userDefinedLength);
        System.out.println("Length using length(): " + builtInLength);
        scanner.close();
    }
}
