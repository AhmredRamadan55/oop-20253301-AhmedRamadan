import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.print("Length: ");
    double length = in.nextDouble();
    System.out.print("Width: ");
    double width = in.nextDouble();
    Rectangle rectangle = new Rectangle(length, width);
    System.out.println("Length: " + rectangle.getLength());
    System.out.println("Width: " + rectangle.getWidth());
    System.out.println("Area: " + rectangle.calculateArea());
    System.out.println("Square: " + rectangle.isSquare());
  }
}
