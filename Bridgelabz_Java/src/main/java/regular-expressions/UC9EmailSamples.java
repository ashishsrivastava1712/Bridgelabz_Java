/*
 * Program     : UC9 Email Samples
 * Description : Implements UC9 Email Samples as part of Regex practice exercises.
 *               The program processes array/collection elements, applies iterative logic to compute the required result and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */
package main.java.regex;

import java.util.regex.Pattern;

// Defines UC9EmailSamples class logic and operations
public class UC9EmailSamples {
    // Entry point of the program
    public static void main(String[] args) {

        String regex =
                "^[A-Za-z0-9]+([._+-][A-Za-z0-9]+)*@"
                + "[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*\\."
                + "[A-Za-z]{2,}$";

        String[] emails = {
            "abc@yahoo.com",
            "abc-100@yahoo.com",
            "abc.100@yahoo.com",
            "abc111@abc.com",
            "abc-100@abc.net",
            "abc.100@abc.com.au",
            "abc@1.com",
            "abc@gmail.com.com",
            "abc+100@gmail.com",
            "abc",
            "abc@.com.my",
            "abc123@gmail.a",
            "abc123@.com",
            ".abc@abc.com",
            "abc()*@gmail.com",
            "abc@%*.com",
            "abc..2002@gmail.com",
            "abc.@gmail.com",
            "abc@abc@gmail.com",
            "abc@gmail.com.1a",
            "abc@gmail.com.aa.au"
        };

        // Iterate through elements to execute core computation
        for (String email : emails) {
            // Validate condition and branch execution accordingly
            if (Pattern.matches(regex, email)) {
                System.out.println(email + " -> Valid");
            } else {
                System.out.println(email + " -> Invalid");
            }
        }
    }
}
