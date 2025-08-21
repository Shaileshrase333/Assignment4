package Assignment4.june23;

public class Car {
    String model;
    int year;

    // Default constructor
    public Car() {
        model = "Unknown";
        year = 0;
    }

    // Constructor with one parameter
    public Car(String model) {
        this.model = model;
        year = 0;
    }

    // Constructor with two parameters
    public Car(String model, int year) {
        this.model = model;
        this.year = year;
    }

    // Method to display car details
    public void display() {
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}
