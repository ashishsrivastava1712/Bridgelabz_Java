/*
 * Program     : UC7 Main
 * Description : Check for duplicates
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.streams;

public class UC7Main {
    public static void main(String[] args) {
        AddressBook book = new AddressBook("Friends"); //creating a address book

        Contact c1 = new Contact(
                "Ashish", "Srivastava", "Address 1",
                "Chennai", "Tamil Nadu", "600001",
                "9876543210", "u@example.com"); //creating a contact

        Contact c2 = new Contact(
                "Ashish", "Srivastava", "Address 2",
                "Delhi", "Delhi", "110001",
                "9999999999", "u2@example.com"); //creating a contact

        book.addContact(c1);
        book.addContact(c2);

        System.out.println("Total contacts: "
                + book.getContacts().size()); //printing the total contacts
    }
}
