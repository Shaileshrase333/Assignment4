package Assignment4.june23;

public class PrinterMain {

    public static void main(String[] args) {
        Printer p = new Printer();

        p.print(100);           // Prints integer
        p.print("Hello World"); // Prints string
        p.print(12.5f);         // Prints float
    }
}
