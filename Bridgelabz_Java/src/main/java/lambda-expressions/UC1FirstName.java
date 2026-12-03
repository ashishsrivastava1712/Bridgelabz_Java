/*
 * Program     : UC1 First Name
 * Description : First name starts with Cap and has
 *               minimum 3 characters
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface FirstNameValidator {
    boolean validate(String name);
}

// Defines UC1FirstName class logic and operations
public class UC1FirstName {
    // Entry point of the program
    public static void main(String[] args) {
        FirstNameValidator firstName = name -> name != null && name.matches("^[A-Z][a-zA-Z]{2,}$"); // Regex
        System.out.println(firstName.validate("Ashish"));
        System.out.println(firstName.validate("ut"));
    }
}
