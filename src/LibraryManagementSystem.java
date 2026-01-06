import java.util.ArrayList;
import java.util.Scanner;

// This class represents a single book with title, author, and availability status
class Book {
    private String title;        // Book title
    private String author;      // Book author
    private boolean available;  // true = available, false = borrowed

    // Constructor to create a new book (starts as available)
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.available = true;  // New books are always available
    }

    // Getter methods to access private fields
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }

    // Setter to change availability status (called during borrow/return)
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // toString() method to display book info nicely
    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author +
                ", Available: " + (available ? "Yes" : "No");
    }
}

// This class manages all books and borrowing operations
class Library {
    private ArrayList<Book> books;           // List of all books in library
    private ArrayList<String> borrowingHistory;  // Tracks all borrow/return actions

    // Constructor initializes empty lists and adds 3 sample books
    public Library() {
        books = new ArrayList<>();
        borrowingHistory = new ArrayList<>();

        // Pre-load some sample books for testing
        books.add(new Book("Java Basics", "John Doe"));
        books.add(new Book("OOP Concepts", "Jane Smith"));
        books.add(new Book("Data Structures", "Bob Wilson"));
        System.out.println("Sample books loaded.");
    }

    // Adds a new book to the library collection
    public void addBook(String title, String author) {
        books.add(new Book(title, author));
        System.out.println("Book added: " + title);
    }

    // Searches books by title or author (case-insensitive)
    public void searchBook(String searchTerm) {
        boolean found = false;
        for (Book book : books) {
            // Check if search term exists in title OR author
            if (book.getTitle().toLowerCase().contains(searchTerm.toLowerCase()) ||
                    book.getAuthor().toLowerCase().contains(searchTerm.toLowerCase())) {
                System.out.println(book);  // Display matching book
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // Displays complete list of all books with their status
    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\n--- All Books ---");
        for (Book book : books) {
            System.out.println(book);  // Uses Book's toString()
        }
    }

    // Borrows a book if available
    public void borrowBook(String title) {
        // Find book by exact title match (case-insensitive)
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);           // Mark as borrowed
                    borrowingHistory.add("Borrowed: " + title);  // Log action
                    System.out.println("Book borrowed successfully.");
                } else {
                    System.out.println("Book not available.");
                }
                return;  // Exit after finding/handling the book
            }
        }
        System.out.println("Book not found.");
    }

    // Returns a borrowed book
    public void returnBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (!book.isAvailable()) {           // Was borrowed
                    book.setAvailable(true);         // Mark as available
                    borrowingHistory.add("Returned: " + title);  // Log action
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book was not borrowed.");
                }
                return;  // Exit after handling
            }
        }
        System.out.println("Book not found.");
    }

    // Shows complete borrowing history
    public void showHistory() {
        if (borrowingHistory.isEmpty()) {
            System.out.println("No borrowing history.");
            return;
        }
        System.out.println("\n--- Borrowing History ---");
        for (String entry : borrowingHistory) {
            System.out.println(entry);
        }
    }
}

// Main class with interactive menu system
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();     // Create library with sample books
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("=== Library Management System ===");

        // Menu loop - continues until user chooses Exit (7)
        do {
            // Display menu options
            System.out.println("\n1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Show All Books");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Show Borrowing History");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();  // Consume leftover newline after nextInt()

            // Handle user choice using switch statement
            switch (choice) {
                case 1:  // Add new book
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    library.addBook(title, author);
                    break;

                case 2:  // Search books
                    System.out.print("Enter search term: ");
                    library.searchBook(scanner.nextLine());
                    break;

                case 3:  // Show all books
                    library.showAllBooks();
                    break;

                case 4:  // Borrow book
                    System.out.print("Enter book title to borrow: ");
                    library.borrowBook(scanner.nextLine());
                    break;

                case 5:  // Return book
                    System.out.print("Enter book title to return: ");
                    library.returnBook(scanner.nextLine());
                    break;

                case 6:  // Show history
                    library.showHistory();
                    break;

                case 7:  // Exit
                    System.out.println("Thank you for using Library Management System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);  // Loop until user selects Exit

        scanner.close();  // Close scanner to prevent resource leak
    }
}
