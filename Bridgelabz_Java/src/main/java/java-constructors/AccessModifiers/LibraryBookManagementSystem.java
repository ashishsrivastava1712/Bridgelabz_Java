/*
 * Program     : Library Book Management with Access Modifiers
 * Description : Demonstrates encapsulation and Java access modifiers (public, protected,
 *               private) for library catalog entries, supporting validated author updates,
 *               digital e-book extension, and structured book reporting.
 * Author      : Ashish Srivastava
 * Date        : 04/10/2026
 */
package main.java.javaconstructor.accessmodifiers;

import java.util.Scanner;

public class LibraryBookManagementSystem {

    // Base book record applying public, protected, and private visibility rules
    static class LibraryVolume {
        public final String isbn;          // Public catalog identifier
        protected String bookTitle;        // Protected title accessible to specialized book types
        private String authorName;         // Private author name protected behind accessor methods
        private boolean checkedOut;

        // Parameterized constructor initializing volume metadata
        public LibraryVolume(String isbn, String bookTitle, String authorName) {
            this.isbn = isbn;
            this.bookTitle = bookTitle;
            setAuthorName(authorName);
            this.checkedOut = false;
        }

        public String getAuthorName() {
            return authorName;
        }

        // Prevents storing an empty author name inside the private field
        public void setAuthorName(String authorName) {
            if (authorName != null && !authorName.trim().isEmpty()) {
                this.authorName = authorName.trim();
            } else {
                this.authorName = "Unknown Author";
            }
        }

        public boolean isCheckedOut() {
            return checkedOut;
        }

        // Toggles checkout state when borrowing a book
        public void borrowVolume() {
            if (checkedOut) {
                System.out.println("Volume \"" + bookTitle + "\" is already borrowed.");
                return;
            }
            checkedOut = true;
            System.out.println("Volume \"" + bookTitle + "\" checked out successfully.");
        }

        // Prints formatted catalog entry
        public void displayCatalogEntry() {
            System.out.println("\n========= LIBRARY VOLUME DETAILS =========");
            System.out.println("ISBN   : " + isbn);
            System.out.println("Title  : " + bookTitle);
            System.out.println("Author : " + authorName);
            System.out.println("Status : " + (checkedOut ? "Borrowed" : "Available"));
            System.out.println("==========================================");
        }
    }

    // Subclass showcasing access to inherited public ISBN and protected title
    static class DigitalEBook extends LibraryVolume {
        private final double fileSizeMb;

        public DigitalEBook(String isbn, String bookTitle, String authorName, double fileSizeMb) {
            super(isbn, bookTitle, authorName);
            this.fileSizeMb = Math.max(fileSizeMb, 0.1);
        }

        @Override
        public void displayCatalogEntry() {
            System.out.println("\n========== DIGITAL E-BOOK ENTRY ==========");
            System.out.println("ISBN      : " + isbn);
            System.out.println("Title     : " + bookTitle);
            System.out.println("Author    : " + getAuthorName());
            System.out.printf("File Size : %.2f MB%n", fileSizeMb);
            System.out.println("Status    : " + (isCheckedOut() ? "Active Loan" : "Available"));
            System.out.println("==========================================");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Library Catalog Management (Access Modifiers) ===");
        // Gather book details from the user
        System.out.print("Enter ISBN Code: ");
        String isbn = scanner.nextLine().trim();

        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine().trim();

        System.out.print("Is this an E-Book? (yes/no): ");
        String formatChoice = scanner.nextLine().trim();

        LibraryVolume volume;
        if (formatChoice.equalsIgnoreCase("yes") || formatChoice.equalsIgnoreCase("y")) {
            System.out.print("Enter E-Book File Size (MB): ");
            double sizeMb = scanner.nextDouble();
            scanner.nextLine();
            volume = new DigitalEBook(isbn, title, author, sizeMb);
        } else {
            volume = new LibraryVolume(isbn, title, author);
        }

        volume.displayCatalogEntry();

        // Offer user option to update author or borrow the volume
        System.out.print("\nBorrow this book now? (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            volume.borrowVolume();
            volume.displayCatalogEntry();
        }

        scanner.close();
    }
}
