/*
 * Program     : UC7 Password Rule3
 * Description : Rule3
 *               – Should have at least 1
 *               Number - NOTE – All rules must be passed
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface NumberValidator {
    boolean validate(String password);
}

// Defines UC7PasswordRule3 class logic and operations
public class UC7PasswordRule3 {
    // Entry point of the program
    public static void main(String[] args) {
        NumberValidator password =
                pass -> pass != null &&
                        pass.matches(".*[0-9].*");

        System.out.println(password.validate("abcd1234"));
        System.out.println(password.validate("abcdefgh"));
    }
}
