/*
 * Program     : UC2 Last Name
 * Description : Last name starts with Cap and has
 *               minimum 3 characters
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface LastNameValidator {
    boolean validate(String name);
}

// Defines UC2LastName class logic and operations
public class UC2LastName {
    // Entry point of the program
    public static void main(String[] args) {
        LastNameValidator lastName =
                name -> name != null &&
                        name.matches("^[A-Z][a-zA-Z]{2,}$"); //

        System.out.println(lastName.validate("Srivastava"));
        System.out.println(lastName.validate("ja"));
    }
}
