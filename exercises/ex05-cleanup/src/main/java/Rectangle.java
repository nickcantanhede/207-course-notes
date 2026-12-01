/** A rectangle with a width and height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param width the width
   * @param height the height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the rectangle's area.
   *
   * @return width multiplied by height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions by the given factor.
   *
   * @param factor the scale factor
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Reports whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare
   * @return true if this rectangle's area is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
