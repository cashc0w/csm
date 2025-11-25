package part1;

public class Part1 {

    public static void main(String[] args) {
        // Create two comparable circles
        Circle circle1 = new Circle(5);
        Circle circle2 = new Circle(4);

        // Display the max circle
        System.out.println("Comparing circle 1 of radius "+circle1.getRadius()+" and circle 2 of radius "+circle2.getRadius());
        System.out.println("...");
        Circle circle = (Circle) GeometricObject.max(circle1, circle2);
        
        System.out.println("Description of max circle: ");
        circle.printCircle();
        
        
        System.out.println();
        System.out.println();
        // Create two comparable rectangles
        Rectangle rect1 = new Rectangle(3,4);
        Rectangle rect2 = new Rectangle(6,3);

        // Display the max circle
        System.out.println("Comparing rect 1 of width "+rect1.getWidth()+" and length "+rect1.getLenght()+
                ", and rect 2 of width "+rect2.getWidth()+" and length "+rect2.getLenght());
        System.out.println("...");
        Rectangle rect = (Rectangle) GeometricObject.max(rect1, rect2);
        
        System.out.println("Description of max rect: ");
        rect.printRectangle();

    }

}

abstract class GeometricObject implements Comparable{
    private String color;
    private boolean filled;
    private java.util.Date dateCreated;

    /**
     * Construct a default geometric object
     */
    protected GeometricObject() {
        dateCreated = new java.util.Date();
    }

    /**
     * Construct a geometric object with color and filled value
     */
    protected GeometricObject(String color, boolean filled) {
        dateCreated = new java.util.Date();
        this.color = color;
        this.filled = filled;
    }

    /**
     * Return color
     */
    public String getColor() {
        return color;
    }

    /**
     * Set a new color
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * Return filled. Since filled is boolean, the get method is named isFilled
     */
    public boolean isFilled() {
        return filled;
    }

    /**
     * Set a new filled
     */
    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    /**
     * Get dateCreated
     */
    public java.util.Date getDateCreated() {
        return dateCreated;
    }

    @Override
    public String toString() {
        return "created on " + dateCreated + "\ncolor: " + color
                + " and filled: " + filled;
    }
    
    @Override
    public int compareTo(Object o){
        return 0;
    }
    public static GeometricObject max(GeometricObject o1, GeometricObject o2){
        if(o1.getArea()>=o2.getArea())
            return o1;
        else
            return o2;
    }

    /**
     * Abstract method getArea
     */
    public abstract double getArea();

    /**
     * Abstract method getPerimeter
     */
    public abstract double getPerimeter();
}

/// Sample Circle Class
////////////////////////////
class Circle extends GeometricObject {

    private double radius;

    public Circle() {
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(double radius, String color, boolean filled) {
        this.radius = radius;
        super.setColor(color);
        super.setFilled(filled);
    }

    /**
     * Return radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Set a new radius
     */
    public void setRadius(double radius) {
        this.radius = radius;
    }

    /**
     * Return area
     */
    public double getArea() {
        return radius * radius * Math.PI;
    }

    /**
     * Return diameter
     */
    public double getDiameter() {
        return 2 * radius;
    }

    /**
     * Return perimeter
     */
    @Override
    public double getPerimeter() {
        return 2 * radius * Math.PI;
    }

    /* Print the circle info */
    public void printCircle() {
        System.out.println("The circle has radius of " + radius+ " and is "+super.toString());
    }
}
class Rectangle extends GeometricObject {

    private double width;
    private double length;

    public Rectangle() {
    }

    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    public Rectangle(double width, double length, String color, boolean filled) {
        this.width = width;
        this.length = length;
        super.setColor(color);
        super.setFilled(filled);
    }

    /**
     * Return length
     */
    public double getLenght() {
        return length;
    }
    /**
     * Return width
     */
    public double getWidth() {
        return width;
    }

    /**
     * Set a new width
     */
    public void setWidth(double width) {
        this.width = width;
    }
    /**
     * Set a new length
     */
    public void setLength(double length) {
        this.length = length;
    }
    /**
     * Return area
     */
    @Override
    public double getArea() {
        return width * length;
    }
    /**
     * Return perimeter
     */
    @Override
    public double getPerimeter() {
        return 2 * (length+width) ;
    }

    /* Print the rec info */
    public void printRectangle() {
        System.out.println("The rectangle has width " + width+" and length "+length
                + " and  " + super.toString());
    }
}
