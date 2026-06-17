
public class Main {
    
   
    public static void printAreas(Shape[] shapes) {
        System.out.println("=== Execution of printAreas() ===");
        for (Shape s : shapes) {
            System.out.printf("Type: %-10s | Area: %7.2f | Perimeter: %7.2f%n", 
                    s.getClass().getSimpleName(), s.getArea(), s.getPerimeter());
        }
        System.out.println();
    }

    
    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }
        
        Shape maxShape = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > maxShape.getArea()) {
                maxShape = s;
            }
        }
        
        System.out.println("=== Execution of largest() ===");
        System.out.printf("The largest shape is: %s%n", maxShape);
        System.out.printf("With a maximum area of: %.2f%n%n", maxShape.getArea());
        return maxShape;
    }

  
    public static void main(String[] args) {
        System.out.println("----------------------------------------------------------------");
        System.out.println("GEOMETRIC SHAPE PROGRAM CONSOLE TEST SUITE");
        System.out.println("----------------------------------------------------------------\n");

       
        try {
            System.out.println("[TEST 1] Attempting to construct an invalid triangle (Sides: 1, 2, 10)...");
            Shape brokenTriangle = new Triangle(1.0, 2.0, 10.0, "red", true);
        } catch (InvalidShapeException e) {
            System.out.flush();
            System.err.println(">> Caught Expected Exception: " + e.getMessage());
            System.err.flush();
        }

        System.out.println("\n----------------------------------------------------------------\n");

        System.out.println("[TEST 2] Initializing valid shapes collection...");
        Shape[] shapesArray = new Shape[] {
            new Circle(3.0, "blue", true),               
            new Rectangle(4.0, 5.0, "green", false),     
            new Triangle(3.0, 4.0, 5.0, "yellow", true)  
        };
        System.out.println("Shapes initialized successfully.\n");

        
        printAreas(shapesArray);
        largest(shapesArray);

        
        System.out.println("----------------------------------------------------------------\n");
        System.out.println("[TEST 3] Scaling up the collection by a factor of 2.0...");
        for (Shape s : shapesArray) {
            s.resize(2.0);
        }
        System.out.println("Resize complete.\n");

        
        printAreas(shapesArray);
        largest(shapesArray);
        
     
        try {
            System.out.println("[TEST 4] Attempting to scale a shape with an invalid factor (-0.5)...");
            shapesArray[0].resize(-0.5);
        } catch (InvalidShapeException e) {
            System.out.flush();
            System.err.println(">> Caught Expected Exception: " + e.getMessage());
            System.err.flush();
        }
        System.out.println("\n----------------------------------------------------------------");
    }
}

