public class Rectangle {
  private double length;
  private double width;

  public Rectangle() {
    this(1, 1);
  }

  public Rectangle(double length, double width) {
    this.length = length;
    this.width = width;
  }

  public double getLength() {
    return length;
  }

  public double getWidth() {
    return width;
  }

  public double calculateArea() {
    return length * width;
  }

  public boolean isSquare() {
    return length == width;
  }
}
