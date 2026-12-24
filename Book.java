package LibraryManagementSystem;

public class Book extends LibraryItem {

    private String author;
    private double price;
    private boolean available;

    public Book() {
        super();
        this.available = true;
    }

    public Book(int id, String title, String author, double price) {
        super(id, title);
        this.author = author;
        this.price = price;
        this.available = true;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public void displayDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Book ID: " + getId()
                + " | Title: " + getTitle()
                + " | Author: " + author
                + " | Price: Rs." + price
                + " | Status: "
                + (available ? "Available" : "Issued");
    }
}
