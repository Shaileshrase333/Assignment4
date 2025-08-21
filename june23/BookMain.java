package Assignment4.june23;

public class BookMain {
    public static void main(String[] args) {
        // Creating a book object with initial values
        Book book1 = new Book("Java Basics", 250);
        System.out.println("Initial Book Details:");
        book1.display();

        // Updating details using setDetails method
        book1.setDetails("Advanced Java", 450);
        System.out.println("\nUpdated Book Details:");
        book1.display();
    }
}

