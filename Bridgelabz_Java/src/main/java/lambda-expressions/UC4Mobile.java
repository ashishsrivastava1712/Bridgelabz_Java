/*
 * Program     : UC4 Mobile
 * Description : Implements UC4 Mobile as part of Lambda practice exercises.
 *               The program processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 21/10/2026
 */
package main.java.lambda;

@FunctionalInterface

interface MobileValidator {
    boolean validate(String mobile);
}

// Defines UC4Mobile class logic and operations
public class UC4Mobile {
    // Entry point of the program
    public static void main(String[] args) {
        MobileValidator mobile =
                number -> number != null &&
                        number.matches("^[0-9]{2} [0-9]{10}$");

        System.out.println(mobile.validate("91 9919819801"));
        System.out.println(mobile.validate("9919819801"));
    }
}
