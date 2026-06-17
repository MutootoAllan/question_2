public abstract class Shape {
  protected String color;
  protected boolean filled;

  // No-arg constructor
  public Shape() {
    this.color = "white";
    this.filled = false;
  }

  // Constructor with parameters
  public Shape(String color, boolean filled) {
    this.color = color;
    this.filled = filled;
  }

  // Abstract methods implemented by subclasses
  public abstract double getArea();

  public abstract double getPerimeter();

  public abstract void resize(double factor) throws InvalidShapeException;

  // toString() method
  @Override
  public String toString() {
    return "Shape{" +
        "color='" + color + '\'' +
        ", filled=" + filled +
        '}';
  }
}