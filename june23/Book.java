package Assignment4.june23;

public class Book {
    // Instance variables
    String title;
    int price;

    // Constructor using 'this' to resolve naming conflict
    public Book(String title, int price) {
        this.title = title;
        this.price = price;
    }

    // Method to set or update details using 'this'
    public void setDetails(String title, int price) {
        this.title = title;
        this.price = price;
    }

    // Method to display book details
    public void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: ₹" + price);
    }
}
