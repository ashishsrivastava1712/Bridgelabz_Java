/*
 * Program     : Contact
 * Description : Implements Contact as part of Streams practice exercises.
 *               Demonstrates core Java logic and prints the computed results to the console.
 * Author      : Ashish Srivastava
 * Date        : 21/10/2026
 */
package main.java.streams;

import java.util.Objects;

// Defines Contact class logic and operations
public class Contact {
    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phoneNumber;
    private String email;

    public Contact(String firstName, String lastName, String address,
                   String city, String state, String zip,
                   String phoneNumber, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getZip() { return zip; }

    // Performs get full name logic
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // UC7: Duplicate check based on person's name.
    @Override
    public boolean equals(Object obj) {
        // Validate condition and branch execution accordingly
        if (this == obj) return true;
        // Validate condition and branch execution accordingly
        if (!(obj instanceof Contact)) return false;

        Contact other = (Contact) obj;

        return firstName.equalsIgnoreCase(other.firstName)
                && lastName.equalsIgnoreCase(other.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                firstName.toLowerCase(java.util.Locale.ROOT),
                lastName.toLowerCase(java.util.Locale.ROOT));
    }

    @Override
    public String toString() {
        return getFullName() + " | " + city + " | "
                + state + " | " + zip;
    }
}
