

public class Rectangle extends Shape {
   
    private double width;
    
       private double height;

    
    public Rectangle(double width, double height, String color, boolean filled) {
        super(color, filled);
        if (width <= 0 || height <= 0) {
            throw new InvalidShapeException("Width and height must be positive. Given: " + width + "x" + height);
        }
        this.width = width;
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
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive. Given: " + factor);
        }
        this.width *= factor;
        this.height *= factor;
    }

    @Override
    public String toString() {
        return String.format("Rectangle[width=%.2f, height=%.2f, %s]", width, height, super.toString());
    }
}
