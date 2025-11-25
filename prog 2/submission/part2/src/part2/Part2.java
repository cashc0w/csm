
package part2;

import java.util.*;

public class Part2 {

    public static void main(String[] args) {
        Scanner inpt = new Scanner(System.in);
        Triangle triangle= new Triangle();
        boolean error= true;
        while(error){
            try{
                System.out.println("Enter three sides of the triangle:");
                double side1 = inpt.nextDouble();
                double side2 = inpt.nextDouble();
                double side3 = inpt.nextDouble(); inpt.nextLine();
                
                
                //trying the constructor
                triangle = new Triangle(side1, side2, side3);
                error=false;
            }
            catch(IllegalTriangleException ex){
                System.out.println("Illegal triangle"
                        + "\nSide1: "+ex.getSidel()
                        + "\nSide2: "+ex.getSide2()
                        + "\nSide3: "+ex.getSide3());
            }
        }
        System.out.println("Enter color of triangle:");
        triangle.setColor(inpt.nextLine());
        System.out.println("Enter filled status of triangle:");
        triangle.setFilled(inpt.nextBoolean());
        triangle.printTriangle();
    }
    
}


abstract class GeometricObject{
    private String color;
    private boolean filled;
    

    /**
     * Construct a default geometric object
     */
    protected GeometricObject() {
    }

    /**
     * Construct a geometric object with color and filled value
     */
    protected GeometricObject(String color, boolean filled) {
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
     * Abstract method getArea
     */
    public abstract double getArea();

    /**
     * Abstract method getPerimeter
     */
    public abstract double getPerimeter();
}
class IllegalTriangleException extends Exception { 
    private double side1, side2, side3;
    public IllegalTriangleException (double side1, double side2, double side3, String s) {
        super(s);
        this.side1 =side1;
        this.side2 = side2;
        this.side3= side3;
    }
    public double getSidel() {
        return side1;
    }
    public double getSide2() {
        return side2;
    }
    public double getSide3() {
        return side3;
    }
}

class Triangle extends GeometricObject {

    private double side1;
    private double side2;
    private double side3;

    public Triangle() {
    }

    public Triangle(double side1, double side2,double side3) throws IllegalTriangleException {
        
        if((side1+side2)<=side3||(side1+side3)<=side2||(side3+side2)<=side1){
            throw new IllegalTriangleException(side1,side2,side3, "");}
        
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public Triangle(double side1, double side2,double side3, String color, boolean filled)throws IllegalTriangleException {
        
        if((side1+side2)<=side3||(side1+side3)<=side2||(side3+side2)<=side1){
            throw new IllegalTriangleException(side1,side2,side3, "");}
        
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
        super.setColor(color);
        super.setFilled(filled);
    }

    /**
     * Return sides
     */
    public double getSide1() {
        return side1;
    }
    public double getSide2() {
        return side2;
    }
    public double getSide3() {
        return side3;
    }
    /**
     * Set a new side
     */
    public void setSide1(double side1) {
        this.side1 = side1;
    }
    public void setSide2(double side2) {
        this.side2 = side2;
    }
    public void setSide3(double side3) {
        this.side3 = side3;
    }
    
    /**
     * Return area
     */
    @Override
    public double getArea() {
        double s=(side1+side2+side3)/2;
        return Math.sqrt(s*(s-side1)*(s-side2)*(s-side3));
    }
    /**
     * Return perimeter
     */
    @Override
    public double getPerimeter() {
        return side1+side2+side3;
    }
    /* Print the rec info */
    public void printTriangle() {
        System.out.printf("The traingle has area: %.2f, perimeter: %.2f ", 
                this.getArea(),this.getPerimeter());
        System.out.println("It is "+this.getColor()+" and it is "+this.isFilled()+" that it is filled");
    }
}


