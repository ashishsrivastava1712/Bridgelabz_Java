/*
 * Program     : Remove Occurences
 * Description : Problem 10
 *               Remove a Specific Character from a String
 *               Write a Java program to remove all occurrences of a specific character from a string.
 *               Example Input:
 * Author      : Ashish Srivastava
 * Date        : 02/10/2026
 */
import java.util.*;

public class RemoveOccurences {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();
        System.out.print("Enter the character to remove: ");
        char charToRemove = scanner.next().charAt(0);
        RemoveOccurences obj = new RemoveOccurences();
        obj.removeOccurences(str, charToRemove);
        scanner.close();
    }
    public void removeOccurences(String str, char charToRemove) {
        String result = "";
        for (int i = 0; i < str.length(); i++) { //looping through the string
            if (str.charAt(i) != charToRemove) { //checking if the character is not equal to the character to remove
                result += str.charAt(i); //adding the character to the result string
            }
        }
        System.out.println("Modified String: " + result); //printing the result string
    }
}
