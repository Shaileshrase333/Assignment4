package Assignment4.june23;

public class RectangleMain {

    public static void main(String[] args) {
        // Using default constructor
        Rectangle rect1 = new Rectangle();
        System.out.println("Default Constructor:");
        rect1.display();

        // Using parameterized constructor
        Rectangle rect2 = new Rectangle(20, 15);
        System.out.println("\nParameterized Constructor:");
        rect2.display();
    }

}

