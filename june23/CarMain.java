package Assignment4.june23;

public class CarMain {
    public static void main(String[] args) {


        // Using default constructor
        Car car1 = new Car();
        System.out.println("Default Constructor:");
        car1.display();

        // Using constructor with one parameter
        Car car2 = new Car("Toyota");
        System.out.println("\nOne-Parameter Constructor:");
        car2.display();

        // Using constructor with two parameters
        Car car3 = new Car("Honda", 2022);
        System.out.println("\nTwo-Parameter Constructor:");
        car3.display();
    }
}
