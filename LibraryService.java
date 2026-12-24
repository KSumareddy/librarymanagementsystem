package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private ArrayList<Book> books = new ArrayList<>();

    // Add book
    public void addBook(Book book)
            throws BookAlreadyExistsException {

        if (book.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Book ID must be positive.");
        }

        if (book.getTitle() == null
                || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Book title cannot be empty.");
        }

        if (book.getAuthor() == null
                || book.getAuthor().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Author name cannot be empty.");
        }

        if (book.getPrice() < 0) {
            throw new IllegalArgumentException(
                    "Book price cannot be negative.");
        }

        for (Book b : books) {
            if (b.getId() == book.getId()) {
                throw new BookAlreadyExistsException(
                        "Book ID already exists!");
            }
        }

        books.add(book);
    }

    // View all books
    public List<Book> viewBooks() {
        return new ArrayList<>(books);
    }

    // Search book by ID
    public Book searchById(int id)
            throws BookNotFoundException {

        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }

        throw new BookNotFoundException(
                "Book not found!");
    }

    // Update book
    public void updateBook(int id, String title,
            String author, double price)
            throws BookNotFoundException {

        Book b = searchById(id);

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Book title cannot be empty.");
        }

        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Author name cannot be empty.");
        }

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative.");
        }

        b.setTitle(title);
        b.setAuthor(author);
        b.setPrice(price);
    }

    // Delete book
    public void deleteBook(int id)
            throws BookNotFoundException {

        Book b = searchById(id);

        if (!b.isAvailable()) {
            throw new IllegalArgumentException(
                    "Cannot delete an issued book.");
        }

        books.remove(b);
    }

    // Search by book name
    public List<Book> searchByName(String name) {

        List<Book> result = new ArrayList<>();

        for (Book b : books) {
            if (b.getTitle().toLowerCase()
                    .contains(name.toLowerCase())) {
                result.add(b);
            }
        }

        return result;
    }

    // Issue book
    public void issueBook(int id)
            throws BookNotFoundException,
            BookNotAvailableException {

        Book b = searchById(id);

        if (!b.isAvailable()) {
            throw new BookNotAvailableException(
                    "Book is already issued!");
        }

        b.setAvailable(false);
    }

    // Return book
    public void returnBook(int id)
            throws BookNotFoundException {

        Book b = searchById(id);

        if (b.isAvailable()) {
            throw new IllegalArgumentException(
                    "This book has not been issued.");
        }

        b.setAvailable(true);
    }

    // View available books
    public List<Book> viewAvailableBooks() {

        List<Book> availableBooks = new ArrayList<>();

        for (Book b : books) {
            if (b.isAvailable()) {
                availableBooks.add(b);
            }
        }

        return availableBooks;
    }
}
