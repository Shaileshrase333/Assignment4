package Assignment4.june23;

public class EmployeeMain {
    public static void main(String[] args) {
        // Using constructor with id and name
        Employee emp1 = new Employee(101, "abhi");
        System.out.println("Constructor with ID and Name:");
        emp1.display();

        // Using constructor with id, name, and salary
        Employee emp2 = new Employee(102, "Shailu", 50000);
        System.out.println("\nConstructor with ID, Name, and Salary:");
        emp2.display();
    }
}
