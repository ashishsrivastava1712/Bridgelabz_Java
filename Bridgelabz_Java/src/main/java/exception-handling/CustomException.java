/*
 * Program     : Custom Exception
 * Description : Custom Exception (User-defined Exception)
 *               Problem Statement:
 *               Create a custom exception called InvalidAgeException.
 *               Write a method validateAge(int age) that throws InvalidAgeException if the age is below 18.
 * Author      : Ashish Srivastava
 * Date        : 23/10/2026
 */
package main.java.exceptionhandling;

public class CustomException {
    public static void main(String[] args) {
        try {
            validateAge(20); //validating the age
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage()); //printing the error message
        }
    }
    
    // Custom exception class
    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message); //passing the message to the exception
        }
    }
    // Method to validate age
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above"); //throwing the exception
        } else {
            System.out.println("Access granted!"); //printing the access granted message
        }
    }
}
