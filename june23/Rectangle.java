package Assignment4.june23;

public class Rectangle {
    int length;
    int breadth;



    public Rectangle(){
        length = 10;
        breadth =5;
    }


    // Parameterized constructor
    public Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }


    public void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
    }
}
