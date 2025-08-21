package Assignment4.june23;

public class ShapeMain {
    public static void main(String[] args) {
        Shape s;

        s = new Circle();
        s.draw(); // Output: Drawing a Circle

        s = new Square();
        s.draw(); // Output: Drawing a Square

        s = new Triangle();
        s.draw(); // Output: Drawing a Triangle
    }
}
