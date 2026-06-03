import java.util.TreeSet;

public class LibraryManager {

    private TreeSet<String> books;

    // Constructor
    public LibraryManager() {
        books = new TreeSet<>();
    }

    // Add a new book title
    public void addBook(String title) {
        if (books.add(title)) {
            System.out.println("\"" + title + "\" added successfully.");
        } else {
            System.out.println("\"" + title + "\" already exists.");
        }
    }

    // Remove a book title
    public void removeBook(String title) {
        if (books.remove(title)) {
            System.out.println("\"" + title + "\" removed successfully.");
        } else {
            System.out.println("\"" + title + "\" not found.");
        }
    }

    // Check if a book is available
    public boolean isBookAvailable(String title) {
        return books.contains(title);
    }

    // Display all books in sorted order
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("Library Books:");
        for (String book : books) {
            System.out.println(book);
        }
    }

    // Find books starting with a specific letter
    public void findBooksByLetter(char letter) {
        boolean found = false;

        System.out.println("Books starting with '" + letter + "':");

        for (String book : books) {
            if (!book.isEmpty() &&
                    Character.toLowerCase(book.charAt(0)) ==
                            Character.toLowerCase(letter)) {

                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found.");
        }
    }

    // Main method for testing
    public static void main(String[] args) {
        LibraryManager library = new LibraryManager();

        library.addBook("Harry Potter");
        library.addBook("The Hobbit");
        library.addBook("Animal Farm");
        library.addBook("Harry Potter"); // Duplicate

        System.out.println("\nAvailable? " +
                library.isBookAvailable("The Hobbit"));

        System.out.println();
        library.displayAllBooks();

        System.out.println();
        library.findBooksByLetter('H');

        System.out.println();
        library.removeBook("Animal Farm");

        System.out.println();
        library.displayAllBooks();
    }
}