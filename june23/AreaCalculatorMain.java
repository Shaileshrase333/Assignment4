package Assignment4.june23;

public class AreaCalculatorMain {
    public static void main(String[] args) {
        AraeCalculator ac = new AraeCalculator();

        System.out.println("Area of Square: " + ac.calculateArea(5.0));
        System.out.println("Area of Rectangle: " + ac.calculateArea(4.0, 6.0));
        System.out.println("Area of Circle: " + ac.calculateArea(3.5f));
    }
}
