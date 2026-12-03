/*
 * Program     : Anagrams
 * Description : Problem 8 - Java Strings Level 3
 *               Write a program to check if two texts are anagrams and display the result
 *               Hint =>
 *               An anagram is a word or phrase formed by rearranging the same letters to form different words or phrases,
 * Author      : Ashish Srivastava
 * Date        : 30/09/2026
 */
import java.util.Scanner;

public class Anagrams {
    public static boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length()) { //checking if the length of both the strings are same or not
            return false;
        }

        int count[] = new int[256]; // Assuming ASCII
        // Count chars of s1
        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i)]++;
        }
        // Decrement for s2
        for (int i = 0; i < s2.length(); i++) {
            count[s2.charAt(i)]--;
            if (count[s2.charAt(i)] < 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = scanner.nextLine();
        System.out.print("Enter second string: ");
        String s2 = scanner.nextLine();
        if (areAnagrams(s1, s2)) { //checking if the strings are anagrams
            System.out.println("Anagrams");
        } else { //if the strings are not anagrams
            System.out.println("Not anagrams");
        }
        scanner.close();
    }
}
