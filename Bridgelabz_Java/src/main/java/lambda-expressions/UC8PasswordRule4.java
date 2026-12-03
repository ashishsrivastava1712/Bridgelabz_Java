/*
 * Program     : UC8 Password Rule4
 * Description : Rule4
 *               - Should have exactly one
 *               Special Character - NOTE – All rules must be passed
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface SpecialCharacterValidator {
    boolean validate(String password);
}

// Defines UC8PasswordRule4 class logic and operations
public class UC8PasswordRule4 {
    // Entry point of the program
    public static void main(String[] args) {
        SpecialCharacterValidator password =
                pass -> pass != null &&
                        pass.matches("^(?=.*[A-Z])(?=.*[0-9])[^\\s]+$") &&
                        pass.replaceAll("[a-zA-Z0-9]", "").length() == 1;

        System.out.println(password.validate("Abcd123@"));
        System.out.println(password.validate("Abcd12@@"));
    }
}
