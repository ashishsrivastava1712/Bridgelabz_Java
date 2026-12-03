/*
 * Program     : Upper Case
 * Description : Problem 9 - Java String Level 1
 *               Write a program to convert the complete text to uppercase and compare the results
 *               Hint =>
 *               Take user input using the  Scanner nextLine() method to take the complete text into a String variable
 * Author      : Ashish Srivastava
 * Date        : 29/09/2026
 */
import java.util.Scanner;

class UpperCaseComparison {
    public static String convertToUpperCase(String text) { //method to convert text to uppercase
        String upperCaseText = ""; 
        for (int i = 0; i < text.length(); i++) { 
            char character = text.charAt(i);
            if (character >= 'a' && character <= 'z') { //checking if the character is lowercase
                character = (char) (character - 32); //converting to uppercase
            }
            upperCaseText += character; //adding the character to the uppercase text
        }
        return upperCaseText;
    }
    public static boolean compareStrings(String firstText, String secondText) {
        if (firstText.length() != secondText.length()) { //checking if the length of the strings are same
            return false;
        }
        for (int i = 0; i < firstText.length(); i++) { //looping through the strings
            if (firstText.charAt(i) != secondText.charAt(i)) { //checking if the characters are same
                return false;
            }
        }
        return true; //returning true if the strings are same
    }
    public static void main(String[] args) { //main method
        Scanner scanner = new Scanner(System.in); //creating a scanner object
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        String userDefinedUpperCase = convertToUpperCase(text);
        String builtInUpperCase = text.toUpperCase();
        boolean result = compareStrings(userDefinedUpperCase, builtInUpperCase);
        System.out.println("Uppercase using charAt(): " + userDefinedUpperCase);
        System.out.println("Uppercase using toUpperCase(): " + builtInUpperCase);
        System.out.println("Both results are same: " + result);
        scanner.close();
    }
}
