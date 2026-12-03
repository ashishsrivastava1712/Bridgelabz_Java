/*
 * Program     : Singly Linked List Contact Book
 * Description : Implements an address book backed by a custom singly linked list supporting
 *               insertion of new contacts, case-insensitive lookup by name, deletion of
 *               existing entries, and full directory listing.
 * Author      : Ashish Srivastava
 * Date        : 11/10/2026
 */
package main.java.linkedlist;

public class ContactBook {

    // Represents a single contact node stored in the singly linked list
    static class ContactNode {
        String fullName;
        String phoneNumber;
        String emailAddress;
        ContactNode next;

        ContactNode(String fullName, String phoneNumber, String emailAddress) {
            this.fullName = fullName;
            this.phoneNumber = phoneNumber;
            this.emailAddress = emailAddress;
            this.next = null;
        }
    }

    // Points to the first contact in the directory
    private ContactNode head;

    // Appends a new contact entry at the tail of the linked list
    public void addContact(String fullName, String phoneNumber, String emailAddress) {
        ContactNode freshEntry = new ContactNode(fullName, phoneNumber, emailAddress);

        // If the directory is empty, make the new contact the head
        if (head == null) {
            head = freshEntry;
            return;
        }

        // Traverse to the final node and attach the new entry
        ContactNode cursor = head;
        while (cursor.next != null) {
            cursor = cursor.next;
        }
        cursor.next = freshEntry;
    }

    // Searches for a contact by full name (case-insensitive) and returns the matching node
    public ContactNode findByName(String targetName) {
        ContactNode cursor = head;
        while (cursor != null) {
            if (cursor.fullName.equalsIgnoreCase(targetName)) {
                return cursor;
            }
            cursor = cursor.next;
        }
        return null;
    }

    // Removes the first contact matching the given name and returns true if deleted
    public boolean removeByName(String targetName) {
        if (head == null) {
            return false;
        }

        // Handle deletion when the target is at the head node
        if (head.fullName.equalsIgnoreCase(targetName)) {
            head = head.next;
            return true;
        }

        // Locate the node immediately preceding the target contact
        ContactNode previous = head;
        while (previous.next != null) {
            if (previous.next.fullName.equalsIgnoreCase(targetName)) {
                previous.next = previous.next.next;
                return true;
            }
            previous = previous.next;
        }
        return false;
    }

    // Prints all contacts currently stored in the linked list
    public void printDirectory() {
        if (head == null) {
            System.out.println("Contact directory is empty.");
            return;
        }

        ContactNode cursor = head;
        int serial = 1;
        while (cursor != null) {
            System.out.println(serial + ". " + cursor.fullName + " | Phone: " + cursor.phoneNumber + " | Email: " + cursor.emailAddress);
            cursor = cursor.next;
            serial++;
        }
    }

    public static void main(String[] args) {
        ContactBook directory = new ContactBook();

        // Insert sample contacts into the directory
        directory.addContact("Ashish Srivastava", "9876543210", "ashish.s@example.com");
        directory.addContact("Priya Nair", "9123456780", "priya.nair@example.com");
        directory.addContact("Rohan Verma", "9988776655", "rohan.v@example.com");
        directory.addContact("Sneha Kulkarni", "9012345678", "sneha.k@example.com");

        System.out.println("=== Initial Contact Directory ===");
        directory.printDirectory();

        // Demonstrate contact lookup
        String query = "Priya Nair";
        ContactNode match = directory.findByName(query);
        System.out.println("\nSearch for '" + query + "': " + (match != null ? match.phoneNumber : "Not found"));

        // Demonstrate deleting a contact and redisplaying the directory
        boolean removed = directory.removeByName("Rohan Verma");
        System.out.println("Removed 'Rohan Verma': " + removed);

        System.out.println("\n=== Updated Contact Directory ===");
        directory.printDirectory();
    }
}
