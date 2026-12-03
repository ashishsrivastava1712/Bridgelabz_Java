/*
 * Program     : String Index Out Of Bounds Exception Demo
 * Description : Problem 5 - Java String Level 1
 *               Write a program to demonstrate StringIndexOutOfBoundsException
 *               Hint =>
 *               Define a variable of type String and take user input to assign a value
 * Author      : Ashish Srivastava
 * Date        : 29/09/2026
 */
public class StringIndexOutOfBoundsExceptionDemo {
    public static void generateException() {
        String text = "hello"; //Creating a string
        System.out.println(text.charAt(5)); //Accessing index beyond the length of the string
    }
    public static void handleException() {
        String text = "hello"; //Creating a string
        try {
            System.out.println(text.charAt(5)); //Accessing index beyond the length of the string
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("StringIndexOutOfBoundsException handled."); //Printing the exception
        }
    }
    public static void main(String args[]) {
        generateException();
        handleException();
    }
}
