/*
 * Program     : UC13 User Registration
 * Description : User Registration System - UC13
 *               Use Functional Interface and Lambda Expression
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface UserValidator {
    boolean validate(String input);
}

// Defines UC13UserRegistration class logic and operations
public class UC13UserRegistration {
    // Entry point of the program
    public static void main(String[] args) {

        UserValidator firstName =
                name -> name != null &&
                        name.matches("^[A-Z][a-zA-Z]{2,}$");

        UserValidator lastName =
                name -> name != null &&
                        name.matches("^[A-Z][a-zA-Z]{2,}$");

        UserValidator email =
                mail -> mail != null &&
                        mail.matches("^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+(\\.[a-zA-Z]{2,}){1,2}$");

        UserValidator mobile =
                number -> number != null &&
                        number.matches("^[0-9]{2} [0-9]{10}$");

        UserValidator password =
                pass -> pass != null &&
                        pass.matches("^(?=.*[A-Z])(?=.*[0-9])[^\\s]{8,}$") &&
                        pass.replaceAll("[a-zA-Z0-9]", "").length() == 1;

        System.out.println("First Name: " +
                firstName.validate("Ashish"));

        System.out.println("Last Name: " +
                lastName.validate("Srivastava"));

        System.out.println("Email: " +
                email.validate("abc.xyz@bl.co.in"));

        System.out.println("Mobile: " +
                mobile.validate("91 9919819801"));

        System.out.println("Password: " +
                password.validate("Abcd123@"));
    }
}
