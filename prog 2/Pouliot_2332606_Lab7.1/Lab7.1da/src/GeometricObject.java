
public class GeometricObject {
    private String color;
    private boolean filled;

    public GeometricObject() {
        this.color = "white";
        this.filled = false;
    }
    public GeometricObject(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public boolean isFilled() {
        return filled;
    }
    public void setFilled(boolean filled) {
        this.filled = filled;
    }
}


class TriangleWithException extends GeometricObject {
    private double side1;
    private double side2;
    private double side3;

    // Default constructor
    public TriangleWithException() {
        this.side1 = 1.0;
        this.side2 = 1.0;
        this.side3 = 1.0;
    }
    // Constructor with specified sides
    public TriangleWithException(double side1, double side2, double side3) throws IllegalTriangleException {
        
        if((side1+side2)<=side3||(side1+side3)<=side2||(side3+side2)<=side1){
            throw new IllegalTriangleException(side1,side2,side3, "");}
        
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // Accessor methods
    public double getSide1() {
        return side1;
    }
    public double getSide2() {
        return side2;
    }
    public double getSide3() {
        return side3;
    }
    // Method to calculate area using Heron's formula
    public double getArea() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    // Method to calculate perimeter
    public double getPerimeter() {
        return side1 + side2 + side3;
    }
   
    public String toString() {
        return "Triangle: side1 = " + side1 + ", side2 = " + side2 + ", side3 = " + side3;
    }
}
