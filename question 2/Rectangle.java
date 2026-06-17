public class Rectangle extends Shape {
  private double width;
  private double height;

  // width and height
  public Rectangle(double width, double height) throws InvalidShapeException {
    if (width <= 0 || height <= 0) {
      throw new InvalidShapeException(
          "Width and height must be positive. Received: width=" + width + ", height=" + height);
    }
    this.width = width;
    this.height = height;
  }

  // with color and filled
  public Rectangle(String color, boolean filled, double width, double height) throws InvalidShapeException {
    super(color, filled);
    if (width <= 0 || height <= 0) {
      throw new InvalidShapeException(
          "Width and height must be positive. Received: width=" + width + ", height=" + height);
    }
    this.width = width;
    this.height = height;
  }

  // Getters and setters
  public double getWidth() {
    return width;
  }

  public void setWidth(double width) throws InvalidShapeException {
    if (width <= 0) {
      throw new InvalidShapeException("Width must be positive. Received: " + width);
    }
    this.width = width;
  }

  public double getHeight() {
    return height;
  }

  public void setHeight(double height) throws InvalidShapeException {
    if (height <= 0) {
      throw new InvalidShapeException("Height must be positive. Received: " + height);
    }
    this.height = height;
  }

  @Override
  public double getArea() {
    return width * height;
  }

  @Override
  public double getPerimeter() {
    return 2 * (width + height);
  }

  @Override
  public void resize(double factor) throws InvalidShapeException {
    if (factor <= 0) {
      throw new InvalidShapeException("Resize factor must be positive. Received: " + factor);
    }
    width = width * factor;
    height = height * factor;
  }

  @Override
  public String toString() {
    return "Rectangle{" +
        "width=" + width +
        ", height=" + height +
        ", color='" + color + '\'' +
        ", filled=" + filled +
        '}';
  }
}