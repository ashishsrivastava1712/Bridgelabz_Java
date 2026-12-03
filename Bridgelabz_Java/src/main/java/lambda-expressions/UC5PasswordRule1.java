/*
 * Program     : UC5 Password Rule1
 * Description : As a User need to follow pre-defined
 *               Mobile Format - E.g. 91 9919819801 - Country code follow by space and 10
 *               digit number
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface PasswordLengthValidator {
    boolean validate(String password);
}

// Defines UC5PasswordRule1 class logic and operations
public class UC5PasswordRule1 {
    // Entry point of the program
    public static void main(String[] args) {
        PasswordLengthValidator password =
                pass -> pass != null && pass.length() >= 8;

        System.out.println(password.validate("abcd1234"));
        System.out.println(password.validate("abc123"));
    }
}
