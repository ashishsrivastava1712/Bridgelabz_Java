/*
 * Program     : Shopping Cart
 * Description : Program to Simulate a Shopping Cart
 *               Problem Statement: Create a CartItem class with attributes itemName, price, and quantity. Add methods to:
 *               Add an item to the cart.
 *               Remove an item from the cart.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */
import java.util.Scanner;

// Defines CartItem class logic and operations
class CartItem {
    String itemName;
    double price;
    int quantity;
    void addItem(String itemName, double price, int quantity) { // Method to add items to the cart
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }
    void removeItem() { //Method to remove items from the cart
        this.itemName = null;
        this.price = 0;
        this.quantity = 0;
    }
    void displayTotalCost() { //Method to display the total cost of the items in the cart
        System.out.println("Total cost: " + (price * quantity));
    }
}
// Defines ShoppingCart class logic and operations
public class ShoppingCart {
    // Entry point of the program
    public static void main(String[] args) {
        CartItem cartItem = new CartItem();
        // Initialize scanner to read user input from console
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the item name: ");
        cartItem.itemName = scanner.nextLine();
        System.out.print("Enter the price: ");
        cartItem.price = scanner.nextDouble();
        System.out.print("Enter the quantity: ");
        cartItem.quantity = scanner.nextInt();
        cartItem.displayTotalCost();
        // Release input/resource stream
        scanner.close();
    }
}
