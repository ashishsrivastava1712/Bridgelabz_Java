/*
 * Program     : UC10 Main
 * Description : Ability to get number
 *               of contact persons i.e.
 *               count by City or State
 *               - Search Result will show count by city and by
 * Author      : Ashish Srivastava
 * Date        : 19/10/2026
 */
package main.java.streams;

import java.util.*;
import java.util.stream.*;

// Defines UC10Main class logic and operations
public class UC10Main {
    // Entry point of the program
    public static void main(String[] args) {
        AddressBook book = new AddressBook("Friends");

        book.addContact(new Contact(
                "Ashish", "Srivastava", "Address 1",
                "Chennai", "Tamil Nadu", "600001",
                "9876543210", "u@example.com"));

        book.addContact(new Contact(
                "Rahul", "Sharma", "Address 2",
                "Chennai", "Tamil Nadu", "600002",
                "9876501234", "r@example.com"));

        book.addContact(new Contact(
                "Aman", "Verma", "Address 3",
                "Delhi", "Delhi", "110001",
                "9876500000", "a@example.com"));

        Map<String, Long> cityCount = //creating a map to store the contacts based on the city
                book.getContacts().stream()
                    .collect(Collectors.groupingBy(
                            Contact::getCity,
                            TreeMap::new,
                            Collectors.counting()));

        cityCount.forEach((city, count) -> //for each loop to print the contacts based on the city
                System.out.println(city + " : " + count)); //printing the contacts based on the city
    }
}
