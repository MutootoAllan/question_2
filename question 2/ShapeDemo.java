public class ShapeDemo {
  // Part (d)
  public static void printAreas(Shape[] shapes) {
    System.out.println("--- Printing Areas ---");
    for (Shape s : shapes) {
      System.out.println("Area: " + s.getArea() + "  (" + s.getClass().getSimpleName() + ")");
    }
    System.out.println();
  }

  // return shape with largest area
  public static Shape largest(Shape[] shapes) {
    if (shapes == null || shapes.length == 0) {
      return null;
    }
    Shape biggest = shapes[0];
    for (int i = 1; i < shapes.length; i++) {
      if (shapes[i].getArea() > biggest.getArea()) {
        biggest = shapes[i];
      }
    }
    return biggest;
  }

  public static void main(String[] args) {

    // Part (c)
    System.out.println("--- DEMONSTRATING EXCEPTION HANDLING ---");

    // Trying to create an invalid triangle (1, 2, 3)

    try {
      Triangle invalidTriangle = new Triangle(1, 2, 3);
      System.out.println("Triangle created: " + invalidTriangle);
    } catch (InvalidShapeException e) {
      System.out.println("Caught an exception: " + e.getMessage());
    }
    System.out.println();

    // Create valid shapes
    try {
      Circle c1 = new Circle("red", true, 5.0);
      Rectangle r1 = new Rectangle("blue", false, 4.0, 6.0);
      Triangle t1 = new Triangle("green", true, 3.0, 4.0, 5.0);

      // Put them in array
      Shape[] shapes = { c1, r1, t1 };

      // Part (d)
      printAreas(shapes);

      // Part (d) - print the largest
      Shape largestShape = largest(shapes);
      System.out.println("The largest shape is: " + largestShape);
      System.out.println("Its area is: " + largestShape.getArea());

      // resize
      System.out.println("\n--- RESIZING CIRCLE BY FACTOR 2 ---");
      System.out.println("Before resize: " + c1);
      c1.resize(2.0);
      System.out.println("After resize: " + c1);

      // invalid resize factor
      System.out.println("\n--- TRYING TO RESIZE WITH NEGATIVE FACTOR ---");
      try {
        c1.resize(-1.5);
      } catch (InvalidShapeException e) {
        System.out.println("Caught exception: " + e.getMessage());
      }

    } catch (InvalidShapeException e) {
      System.out.println("Error creating shapes: " + e.getMessage());
    }
  }
}