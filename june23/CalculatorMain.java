package Assignment4.june23;

public class CalculatorMain {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Adding two integers
        System.out.println("Addition of two integers: " + calc.add(10, 20));

        // Adding three integers
        System.out.println("Addition of three integers: " + calc.add(5, 10, 15));

        // Adding two double values
        System.out.println("Addition of two doubles: " + calc.add(3.5, 4.5));
    }

}
