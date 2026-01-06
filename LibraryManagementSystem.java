import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private boolean available;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author +
                ", Available: " + (available ? "Yes" : "No");
    }
}

class Library {
    private ArrayList<Book> books;
    private ArrayList<String> borrowingHistory;

    public Library() {
        books = new ArrayList<>();
        borrowingHistory = new ArrayList<>();
        // Sample books
        books.add(new Book("Java Basics", "John Doe"));
        books.add(new Book("OOP Concepts", "Jane Smith"));
        books.add(new Book("Data Structures", "Bob Wilson"));
    }

    public void addBook(String title, String author) {
        books.add(new Book(title, author));
        System.out.println("Book added: " + title);
    }

    public void searchBook(String searchTerm) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(searchTerm.toLowerCase()) ||
                    book.getAuthor().toLowerCase().contains(searchTerm.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("Book not found.");
    }

    public void showAllBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void borrowBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    borrowingHistory.add("Borrowed: " + title);
                    System.out.println("Book borrowed successfully.");
                } else {
                    System.out.println("Book not available.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    borrowingHistory.add("Returned: " + title);
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void showHistory() {
        System.out.println("Borrowing History:");
        for (String entry : borrowingHistory) {
            System.out.println(entry);
        }
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("=== Library Management System ===");

        do {
            System.out.println("\n1. Add Book\n2. Search Book\n3. Show All Books\n4. Borrow Book\n5. Return Book\n6. Show History\n7. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    library.addBook(title, author);
                    break;
                case 2:
                    System.out.print("Search: ");
                    library.searchBook(scanner.nextLine());
                    break;
                case 3:
                    library.showAllBooks();
                    break;
                case 4:
                    System.out.print("Borrow title: ");
                    library.borrowBook(scanner.nextLine());
                    break;
                case 5:
                    System.out.print("Return title: ");
                    library.returnBook(scanner.nextLine());
                    break;
                case 6:
                    library.showHistory();
                    break;
                case 7:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);

        scanner.close();
    }
}
