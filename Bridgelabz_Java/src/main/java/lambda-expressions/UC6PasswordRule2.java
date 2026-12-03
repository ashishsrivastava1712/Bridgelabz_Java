/*
 * Program     : UC6 Password Rule2
 * Description : As a User need to follow pre defined Password rules.
 *               Rule1 – minimum 8 Characters
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface UppercaseValidator {
    boolean validate(String password);
}

// Defines UC6PasswordRule2 class logic and operations
public class UC6PasswordRule2 {
    // Entry point of the program
    public static void main(String[] args) {
        UppercaseValidator password =
                pass -> pass != null &&
                        pass.matches(".*[A-Z].*");

        System.out.println(password.validate("Abcd1234"));
        System.out.println(password.validate("abcd1234"));
    }
}
