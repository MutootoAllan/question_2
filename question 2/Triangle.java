public class Triangle extends Shape {
  private double side1;
  private double side2;
  private double side3;

  // three sides
  public Triangle(double side1, double side2, double side3) throws InvalidShapeException {
    if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
      throw new InvalidShapeException("All sides must be positive. Received: " + side1 + ", " + side2 + ", " + side3);
    }
    // Check triangle : sum of any two sides must be greater than the third
    if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
      throw new InvalidShapeException(
          "Sides do not satisfy triangle inequality. Received: " + side1 + ", " + side2 + ", " + side3);
    }
    this.side1 = side1;
    this.side2 = side2;
    this.side3 = side3;
  }

  // color and filled
  public Triangle(String color, boolean filled, double side1, double side2, double side3) throws InvalidShapeException {
    super(color, filled);
    if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
      throw new InvalidShapeException("All sides must be positive. Received: " + side1 + ", " + side2 + ", " + side3);
    }
    if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
      throw new InvalidShapeException(
          "Sides do not satisfy triangle inequality. Received: " + side1 + ", " + side2 + ", " + side3);
    }
    this.side1 = side1;
    this.side2 = side2;
    this.side3 = side3;
  }

  // Getter and setter
  public double getSide1() {
    return side1;
  }

  public double getSide2() {
    return side2;
  }

  public double getSide3() {
    return side3;
  }

  public void setSides(double side1, double side2, double side3) throws InvalidShapeException {
    if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
      throw new InvalidShapeException("All sides must be positive. Received: " + side1 + ", " + side2 + ", " + side3);
    }
    if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
      throw new InvalidShapeException(
          "Sides do not satisfy triangle inequality. Received: " + side1 + ", " + side2 + ", " + side3);
    }
    this.side1 = side1;
    this.side2 = side2;
    this.side3 = side3;
  }

  // Override abstract methods
  @Override
  public double getArea() {
    // Using Heron's formula
    double s = getPerimeter() / 2;
    return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
  }

  @Override
  public double getPerimeter() {
    return side1 + side2 + side3;
  }

  @Override
  public void resize(double factor) throws InvalidShapeException {
    if (factor <= 0) {
      throw new InvalidShapeException("Resize factor must be positive. Received: " + factor);
    }
    side1 = side1 * factor;
    side2 = side2 * factor;
    side3 = side3 * factor;
  }

  @Override
  public String toString() {
    return "Triangle{" +
        "side1=" + side1 +
        ", side2=" + side2 +
        ", side3=" + side3 +
        ", color='" + color + '\'' +
        ", filled=" + filled +
        '}';
  }
}