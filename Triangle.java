
public class Triangle extends Shape {
    
    private double s1, s2, s3;

    public Triangle(double s1, double s2, double s3, String color, boolean filled) {
        super(color, filled);
        if (s1 <= 0 || s2 <= 0 || s3 <= 0) {
            throw new InvalidShapeException("All triangle sides must be positive.");
        }
        
        if ((s1 + s2 <= s3) || (s1 + s3 <= s2) || (s2 + s3 <= s1)) {
            throw new InvalidShapeException("Triangle inequality violated: Sum of any two sides must exceed the third side.");
        }
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

   
    @Override
    public double getArea() {
        double semiPerimeter = getPerimeter() / 2.0;
        return Math.sqrt(semiPerimeter * (semiPerimeter - s1) * (semiPerimeter - s2) * (semiPerimeter - s3));
    }

   
    @Override
    public double getPerimeter() {
        return s1 + s2 + s3;
    }

 
    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive. Given: " + factor);
        }
        this.s1 *= factor;
        this.s2 *= factor;
        this.s3 *= factor;
    }

    
    @Override
    public String toString() {
        return String.format("Triangle[sides=(%.2f, %.2f, %.2f), %s]", s1, s2, s3, super.toString());
    }
}
