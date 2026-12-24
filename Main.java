package LibraryManagementSystem;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryService service = new LibraryService();

        int choice = 0;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Search Book by Name");
            System.out.println("9. View Available Books");
            System.out.println("10. Exit");

            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = 0;
                continue;
            }

            switch (choice) {

            case 1:

                try {
                    System.out.print("Enter Book ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Book Price: ");
                    double price = Double.parseDouble(sc.nextLine());

                    Book book = new Book(id, title, author, price);

                    service.addBook(book);

                    System.out.println("Book added successfully!");

                } catch (BookAlreadyExistsException
                        | IllegalArgumentException e) {

                    System.out.println("Error: " + e.getMessage());
                }

                break;

            case 2:

                List<Book> allBooks = service.viewBooks();

                if (allBooks.isEmpty()) {
                    System.out.println("No books available.");
                } else {
                    for (Book b : allBooks) {
                        b.displayDetails();
                    }
                }

                break;

            case 3:

                try {
                    System.out.print("Enter Book ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    Book b = service.searchById(id);

                    System.out.println("Book Found:");
                    b.displayDetails();

                } catch (BookNotFoundException
                        | NumberFormatException e) {

                    System.out.println("Error: " + e.getMessage());
                }

                break;

            case 4:

                try {
                    System.out.print("Enter Book ID to update: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter New Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter New Price: ");
                    double price = Double.parseDouble(sc.nextLine());

                    service.updateBook(id, title, author, price);

                    System.out.println("Book updated successfully!");

                } catch (BookNotFoundException
                        | IllegalArgumentException e) {

                    System.out.println("Error: " + e.getMessage());
                }

                break;

            case 5:

                try {
                    System.out.print("Enter Book ID to delete: ");
                    int id = Integer.parseInt(sc.nextLine());

                    service.deleteBook(id);

                    System.out.println("Book deleted successfully!");

                } catch (BookNotFoundException
                        | IllegalArgumentException e) {

                    System.out.println("Error: " + e.getMessage());
                }

                break;

            case 6:

                try {
                    System.out.print("Enter Book ID to issue: ");
                    int id = Integer.parseInt(sc.nextLine());

                    service.issueBook(id);

                    System.out.println("Book issued successfully!");

                } catch (BookNotFoundException
                        | BookNotAvailableException
                        | NumberFormatException e) {

                    System.out.println("Error: " + e.getMessage());
                }

                break;

            case 7:

                try {
                    System.out.print("Enter Book ID to return: ");
                    int id = Integer.parseInt(sc.nextLine());

                    service.returnBook(id);

                    System.out.println("Book returned successfully!");

                } catch (BookNotFoundException
                        | NumberFormatException
                        | IllegalArgumentException e) {

                    System.out.println("Error: " + e.getMessage());
                }

                break;

            case 8:

                System.out.print("Enter Book Title to search: ");
                String name = sc.nextLine();

                List<Book> result = service.searchByName(name);

                if (result.isEmpty()) {
                    System.out.println("No matching books found.");
                } else {
                    for (Book b : result) {
                        b.displayDetails();
                    }
                }

                break;

            case 9:

                List<Book> available = service.viewAvailableBooks();

                if (available.isEmpty()) {
                    System.out.println("No available books.");
                } else {
                    for (Book b : available) {
                        b.displayDetails();
                    }
                }

                break;

            case 10:

                System.out.println(
                        "Thank you for using Library Management System!");

                break;

            default:

                System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 10);

        sc.close();
    }
}