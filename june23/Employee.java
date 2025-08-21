package Assignment4.june23;

public class Employee {
    // Fields
    int id;
    String name;
    double salary;

    // Constructor to initialize only id and name
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
        this.salary = 0.0; // default salary
    }

    // Constructor to initialize id, name, and salary
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Method to display employee details
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
