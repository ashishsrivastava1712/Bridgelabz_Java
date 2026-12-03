/*
 * Program     : Library Book Management System
 * Description : Models a library book with title, author, ISBN, and availability status,
 *               supporting interactive borrow (issue) and return operations with proper
 *               state validation and status reporting.
 * Author      : Ashish Srivastava
 * Date        : 03/10/2026
 */

import java.util.Scanner;

public class LibraryBookManagement {

    // Encapsulated class tracking metadata and lending state of a library book
    static class CatalogBook {
        private final String title;
        private final String author;
        private final String isbnCode;
        private boolean available;

        // Initializes a newly cataloged book as available on shelf
        public CatalogBook(String title, String author, String isbnCode) {
            this.title = title;
            this.author = author;
            this.isbnCode = isbnCode;
            this.available = true;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public String getIsbnCode() {
            return isbnCode;
        }

        public boolean isAvailable() {
            return available;
        }

        // Attempts to issue the book to a borrower if currently on the shelf
        public boolean issueBook() {
            if (!available) {
                System.out.println("Cannot issue \"" + title + "\": book is already checked out.");
                return false;
            }
            available = false;
            System.out.println("Success: \"" + title + "\" has been issued.");
            return true;
        }

        // Marks a borrowed book as returned back to the library
        public boolean returnBook() {
            if (available) {
                System.out.println("Notice: \"" + title + "\" is already available in the library.");
                return false;
            }
            available = true;
            System.out.println("Success: \"" + title + "\" has been returned to the catalog.");
            return true;
        }

        // Displays formatted metadata and current shelf status
        public void printBookStatus() {
            System.out.println("\n---------- BOOK DETAILS ----------");
            System.out.println("Title        : " + title);
            System.out.println("Author       : " + author);
            System.out.println("ISBN         : " + isbnCode);
            System.out.println("Availability : " + (available ? "Available" : "Checked Out"));
            System.out.println("----------------------------------");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Library Book Catalog Setup ===");
        // Gather book details from the librarian
        System.out.print("Enter Book Title: ");
        String bookTitle = scanner.nextLine().trim();

        System.out.print("Enter Author Name: ");
        String bookAuthor = scanner.nextLine().trim();

        System.out.print("Enter ISBN Number: ");
        String isbn = scanner.nextLine().trim();

        CatalogBook book = new CatalogBook(bookTitle, bookAuthor, isbn);
        book.printBookStatus();

        // Interactive menu loop to issue, return, or inspect the book
        boolean active = true;
        while (active) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. View Book Details");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    book.issueBook();
                    break;
                case 2:
                    book.returnBook();
                    break;
                case 3:
                    book.printBookStatus();
                    break;
                case 4:
                    active = false;
                    System.out.println("Exiting Library Book Management.");
                    break;
                default:
                    System.out.println("Invalid option. Please select between 1 and 4.");
            }
        }

        scanner.close();
    }
}
