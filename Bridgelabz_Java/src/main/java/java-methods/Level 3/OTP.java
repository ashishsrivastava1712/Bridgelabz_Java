/*
 * Program     : OTP
 * Description : Problem 7 - OTP Array Method Level 3
 *               Write a program to generate a six-digit OTP number using Math.random() method. Validate the numbers are unique by generating the OTP number 10 times and ensuring all the 10 OTPs are not the same
 *               Hint =>
 *               Write a method to Generate a 6-digit OTP number using Math.random()
 * Author      : Ashish Srivastava
 * Date        : 28/09/2026
 */
import java.util.*;

// Defines OTP class logic and operations
class OTP {
    // Performs generate otp logic
    public static int generateOTP() {
        return (int) (Math.random() * 900000) + 100000;
    }
    // Performs is unique logic
    public static boolean isUnique(int[] otpNumbers, int currentIndex, int otp) {
        // Iterate through elements to execute core computation
        for (int i = 0; i < currentIndex; i++) {
            // Validate condition and branch execution accordingly
            if (otpNumbers[i] == otp) {
                return false;
            }
        }
        return true;
    }
    // Entry point of the program
    public static void main(String args[]) {
        int otpNumbers[] = new int[10];
        // Iterate through elements to execute core computation
        for (int i = 0; i < otpNumbers.length; i++) {
            int otp;
            do {
                otp = generateOTP();
            } while (!isUnique(otpNumbers, i, otp));
            otpNumbers[i] = otp;
        }
        System.out.println("Generated OTPs:");
        // Iterate through elements to execute core computation
        for (int otp : otpNumbers) {
            System.out.println(otp);
        }
        System.out.println("All 10 OTPs are unique: true");
    }
}
