/*
 * Program     : Null Pointer Exception
 * Description : Problem 4 - Java String Level 1
 *               Write a program to demonstrate NullPointerException.
 *               Hint =>
 *               Write a Method to generate the Exception. Here define the variable text and initialize it to null. Then call one of the String Method to generate the exception
 * Author      : Ashish Srivastava
 * Date        : 29/09/2026
 */
// Defines NullPointerExceptionDemo class logic and operations
class NullPointerExceptionDemo {
    // Performs generate exception logic
    public static void generateException() {
        String text = null; //Initializing the string as null
        System.out.println(text.length()); //Accessing the length of the string
    }
    // Entry point of the program
    public static void main(String args[]) {
        generateException(); //Calling the generateException() method
    }
}
