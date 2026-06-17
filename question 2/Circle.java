public class Circle extends Shape {
  private double radius;

  // radius
  public Circle(double radius) throws InvalidShapeException {
    if (radius <= 0) {
      throw new InvalidShapeException("Radius must be positive. Received: " + radius);
    }
    this.radius = radius;
  }

  // color and filled
  public Circle(String color, boolean filled, double radius) throws InvalidShapeException {
    super(color, filled);
    if (radius <= 0) {
      throw new InvalidShapeException("Radius must be positive. Received: " + radius);
    }
    this.radius = radius;
  }

  // Getter
  public double getRadius() {
    return radius;
  }

  // Setter with validation
  public void setRadius(double radius) throws InvalidShapeException {
    if (radius <= 0) {
      throw new InvalidShapeException("Radius must be positive. Received: " + radius);
    }
    this.radius = radius;
  }

  // Override abstract methods
  @Override
  public double getArea() {
    return Math.PI * radius * radius;
  }

  @Override
  public double getPerimeter() {
    return 2 * Math.PI * radius;
  }

  @Override
  public void resize(double factor) throws InvalidShapeException {
    if (factor <= 0) {
      throw new InvalidShapeException("Resize factor must be positive. Received: " + factor);
    }
    radius = radius * factor;
  }

  @Override
  public String toString() {
    return "Circle{" +
        "radius=" + radius +
        ", color='" + color + '\'' +
        ", filled=" + filled +
        '}';
  }
}