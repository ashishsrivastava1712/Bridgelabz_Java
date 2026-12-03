/*
 * Program     : Movie Management System
 * Description : Doubly Linked List: Movie Management System
 *               Problem Statement: Implement a movie management system using a doubly linked list. Each node will represent a movie and contain Movie Title, Director, Year of Release, and Rating. Implement the following functionalities:
 *               Add a movie record at the beginning, end, or at a specific position.
 *               Remove a movie record by Movie Title.
 * Author      : Ashish Srivastava
 * Date        : 10/10/2026
 */
package main.java.linkedlist;

// Defines Movie class logic and operations
class Movie {
    String title;
    String director;
    int year;
    double rating;
    Movie next;
    Movie prev;
    public Movie(String title, String director, int year, double rating) { // Constructor to initialize a movie record
        this.title = title;
        this.director = director;
        this.year = year;
        this.rating = rating;
    }
}
public class MovieManagementSystem { // Class to manage movie records
    private Movie head;
    private Movie tail;
    // Performs add movie at beginning logic
    public void addMovieAtBeginning(String title, String director, int year, double rating) {
        Movie newMovie = new Movie(title, director, year, rating);
        newMovie.next = head;
        // Validate condition and branch execution accordingly
        if (head != null) {
            head.prev = newMovie;
        }
        head = newMovie;
        // Validate condition and branch execution accordingly
        if (tail == null) {
            tail = newMovie;
        }
        System.out.println("Movie added at the beginning.");
    }
    // Performs add movie at end logic
    public void addMovieAtEnd(String title, String director, int year, double rating) {
        Movie newMovie = new Movie(title, director, year, rating);
        // Validate condition and branch execution accordingly
        if (tail == null) {
            head = newMovie;
            tail = newMovie;
        } else {
            tail.next = newMovie;
            newMovie.prev = tail;
            tail = newMovie;
        }
        System.out.println("Movie added at the end.");
    }
    // Performs add movie at specific position logic
    public void addMovieAtSpecificPosition(int position, String title, String director, int year, double rating) {
        // Validate condition and branch execution accordingly
        if (position == 1) {
            addMovieAtBeginning(title, director, year, rating);
            return;
        }
        Movie newMovie = new Movie(title, director, year, rating);
        Movie temp = head;
        // Iterate through elements to execute core computation
        for (int i = 1; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }
        // Validate condition and branch execution accordingly
        if (temp == null) {
            System.out.println("Position is out of bounds.");
            return;
        }
        newMovie.next = temp.next;
        // Validate condition and branch execution accordingly
        if (temp.next != null) {
            temp.next.prev = newMovie;
        } else {
            tail = newMovie;
        }
        temp.next = newMovie;
        newMovie.prev = temp;
        System.out.println("Movie added at the specific position.");
    }
    // Performs remove movie by title logic
    public void removeMovieByTitle(String title) {
        // Validate condition and branch execution accordingly
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        // Validate condition and branch execution accordingly
        if (head.title.equals(title)) {
            head = head.next;
            // Validate condition and branch execution accordingly
            if (head != null) {
                head.prev = null;
            } else {
                tail = null;
            }
            System.out.println("Movie with title " + title + " deleted.");
            return;
        }
        Movie temp = head;
        // Repeat processing while the loop condition holds true
        while (temp != null && !temp.title.equals(title)) {
            temp = temp.next;
        }
        // Validate condition and branch execution accordingly
        if (temp == null) {
            System.out.println("Movie with title " + title + " not found.");
            return;
        }
        // Validate condition and branch execution accordingly
        if (temp == tail) {
            tail = temp.prev;
            tail.next = null;
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
        System.out.println("Movie with title " + title + " deleted.");
    }
    // Performs search by director logic
    public void searchByDirector(String director) {
        Movie temp = head;
        boolean found = false;
        System.out.println("Movies by director " + director + ":");
        // Repeat processing while the loop condition holds true
        while (temp != null) {
            // Validate condition and branch execution accordingly
            if (temp.director.equals(director)) {
                System.out.println("Title: " + temp.title + ", Year: " + temp.year + ", Rating: " + temp.rating);
                found = true;
            }
            temp = temp.next;
        }
        // Validate condition and branch execution accordingly
        if (!found) {
            System.out.println("No movies found by director " + director);
        }
    }
    // Performs search by rating logic
    public void searchByRating(double rating) {
        Movie temp = head;
        boolean found = false;
        System.out.println("Movies with rating " + rating + ":");
        // Repeat processing while the loop condition holds true
        while (temp != null) {
            // Validate condition and branch execution accordingly
            if (temp.rating == rating) {
                System.out.println("Title: " + temp.title + ", Director: " + temp.director + ", Year: " + temp.year);
                found = true;
            }
            temp = temp.next;
        }
        // Validate condition and branch execution accordingly
        if (!found) {
            System.out.println("No movies found with rating " + rating);
        }
    }
    // Performs display all movies forward logic
    public void displayAllMoviesForward() {
        // Validate condition and branch execution accordingly
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Movie temp = head;
        System.out.println("Movie records (Forward):");
        // Repeat processing while the loop condition holds true
        while (temp != null) {
            System.out.println("Title: " + temp.title + ", Director: " + temp.director + ", Year: " + temp.year + ", Rating: " + temp.rating);
            temp = temp.next;
        }
    }
    // Performs display all movies backward logic
    public void displayAllMoviesBackward() {
        // Validate condition and branch execution accordingly
        if (tail == null) {
            System.out.println("List is empty.");
            return;
        }
        Movie temp = tail;
        System.out.println("Movie records (Backward):");
        // Repeat processing while the loop condition holds true
        while (temp != null) {
            System.out.println("Title: " + temp.title + ", Director: " + temp.director + ", Year: " + temp.year + ", Rating: " + temp.rating);
            temp = temp.prev;
        }
    }
    // Performs update rating logic
    public void updateRating(String title, double rating) {
        Movie movie = head;
        // Repeat processing while the loop condition holds true
        while (movie != null) {
            // Validate condition and branch execution accordingly
            if (movie.title.equals(title)) {
                movie.rating = rating;
                System.out.println("Rating updated for movie " + title);
                return;
            }
            movie = movie.next;
        }
        System.out.println("Movie with title " + title + " not found.");
    }
    // Entry point of the program
    public static void main(String[] args) {
        MovieManagementSystem movieManagementSystem = new MovieManagementSystem();
        movieManagementSystem.addMovieAtEnd("The Shawshank Redemption", "Frank Darabont", 1994, 9.3);
        movieManagementSystem.addMovieAtEnd("The Godfather", "Francis Ford Coppola", 1972, 9.2);
        movieManagementSystem.addMovieAtEnd("The Dark Knight", "Christopher Nolan", 2008, 9.0);
        movieManagementSystem.addMovieAtEnd("The Lord of the Rings: The Return of the King", "Peter Jackson", 2003, 8.9);
        movieManagementSystem.addMovieAtEnd("Pulp Fiction", "Quentin Tarantino", 1994, 8.9);
        movieManagementSystem.displayAllMoviesForward();
        movieManagementSystem.searchByDirector("Christopher Nolan");
        movieManagementSystem.searchByRating(9.2);
        movieManagementSystem.updateRating("The Shawshank Redemption", 9.4);
        movieManagementSystem.removeMovieByTitle("The Godfather");
        movieManagementSystem.displayAllMoviesBackward();
    }
}
