/*
 * Program     : UC3 Email
 * Description : As a User need to
 *               enter a valid email - E.g. abc.xyz@bl.co.in - Email has 3 mandatory parts (abc, bl
 *               & co) and 2 optional (xyz & in) with
 *               precise @ and . positions
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface EmailValidator {
    boolean validate(String email);
}

// Defines UC3Email class logic and operations
public class UC3Email {
    // Entry point of the program
    public static void main(String[] args) {
        EmailValidator email =
                mail -> mail != null &&
                        mail.matches("^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+(\\.[a-zA-Z]{2,}){1,2}$");

        System.out.println(email.validate("abc.xyz@bl.co.in"));
        System.out.println(email.validate("abc@"));
    }
}
