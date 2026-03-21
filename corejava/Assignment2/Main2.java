import java.util.Scanner;
class Book {

    int bookId;
    double price;
    int quantity;
    static double totalAmount = 0;

    // Parameterized Constructor
    Book(int bookId, double price, int quantity) {
        this.bookId = bookId;
        this.price = price;
        this.quantity = quantity;

        // Update totalAmount
        totalAmount += calculateTotalCost();
    }

    // Method to calculate total cost of one book
    double calculateTotalCost() {
        return price * quantity;
    }

    // Display method
    void displayDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + calculateTotalCost());
        System.out.println("----------------------------");
    }
}
public class Main2 {
    public static void main(String[] args) {

        Book b1 = new Book(101, 500, 2);
        Book b2 = new Book(102, 300, 1);
        Book b3 = new Book(103, 450, 3);
        Book b4 = new Book(104, 250, 4);
        Book b5 = new Book(105, 600, 2);

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();
        b4.displayDetails();
        b5.displayDetails();

        System.out.println("Total Amount Spent on All Books: " + Book.totalAmount);
    }
}