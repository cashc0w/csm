
package lab9.pkg1data;

import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;
public class Lab91data {

    public static void main(String[] args) {
        System.out.println("enter question #:");menu();
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1: try{Q1();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.print("\nNext question? ");menu();}break;
            case 2: try{Q2();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.print("\nNext question? ");menu();}break;
            case 3: try{Q3();}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}
                    finally{System.out.print("\nNext question? ");menu();}break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void menu(){
        System.out.println("[1] Question 1\n[2] Question 2\n[3] Question 3\n[4+] End program");
    }
    public static void Q1() throws IOException{
        Scanner inpt = new Scanner(System.in);
        TriangleWithException triangle= new TriangleWithException();
        boolean error= true;
        while(error){
            try{
                System.out.println("Enter three sides of the triangle:");
                double side1 = inpt.nextDouble();
                double side2 = inpt.nextDouble();
                double side3 = inpt.nextDouble();
                triangle = new TriangleWithException(side1, side2, side3);
                error=false;
            }
            catch(IllegalTriangleException ex){
                System.out.println("Illegal triangle"
                        + "\nSide1: "+ex.getSidel()
                        + "\nSide2: "+ex.getSide2()
                        + "\nSide3: "+ex.getSide3());
            }
        }
        System.out.println("Enter the color of the triangle:");
        String color = inpt.next(); triangle.setColor(color);

        System.out.println("Is the triangle filled? (true/false):");
        boolean filled = inpt.nextBoolean(); triangle.setFilled(filled);
        
        System.out.println("Area of the triangle: " + triangle.getArea());
        System.out.println("Perimeter of the triangle: " + triangle.getPerimeter());
        System.out.println("Color of the triangle: " + triangle.getColor());
        System.out.println("Filled status of the triangle: " + triangle.isFilled());        
    }
    public static void Q2() throws IOException{
        System.out.println("Let's test the average() method with a randomly generated ArrayList of integers up to 10!");
        ArrayList<Integer> list=new ArrayList<Integer>();
        for(int i=0; i<10; i++){
            list.add((int)(Math.random()*10 +1));
        }
        System.out.println("The average of the list "+list+" "
                + "\nis: " +average(list) );
    }
    private static double average(ArrayList<Integer> list) {
        double sum=0;
        for(int num:list)
            sum+=num;
        return sum/list.size();
    }
    public static void Q3() throws IOException{
        Scanner inpt = new Scanner(System.in);
        System.out.println("Let's compare 2 circles!");
        
        System.out.println("Input radius of circle1:");
        ComparableCircle circle1=new ComparableCircle(inpt.nextDouble());
        System.out.println("Input radius of circle2:");
        ComparableCircle circle2=new ComparableCircle(inpt.nextDouble());
        
        System.out.println("Is circle1 bigger than circle2? " + circle1.compareTo(circle2.getArea()));
        
        System.out.println("Let's compare the biggest circle to a rectangle!");
        System.out.println("Enter width and height of rectangle:");
        
        if(circle1.compareTo(circle2.getArea()))
            System.out.println("Is circle1 bigger than your rectangle? " + circle1.compareTo((inpt.nextDouble()*inpt.nextDouble())));
        else
            System.out.println("Is circle2 bigger than your rectangle? " + circle1.compareTo((inpt.nextDouble()*inpt.nextDouble())));
    }

}
abstract class GeometricObject {
    private String color;
    private boolean filled;

    protected GeometricObject() {
        this.color = "white";
        this.filled = false;
    }
    protected GeometricObject(String color, boolean filled) {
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
    abstract public double getArea();
    abstract public double getPerimeter();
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
    @Override
    public double getArea() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    // Method to calculate perimeter
    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }
   
    @Override
    public String toString() {
        return "Triangle: side1 = " + side1 + ", side2 = " + side2 + ", side3 = " + side3;
    }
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

class Circle {
    private double radius;

    // Default
    public Circle() {
        this.radius=1; 
    }
    
    public Circle(double radius) {
        this.radius = radius;
    }

    
    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    
    public double getArea() {
        return Math.PI * radius * radius;
    }
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}
interface Comparable{
    public boolean compareTo(double area);
}
class ComparableCircle extends Circle implements Comparable{
    ComparableCircle(double radius){
        super(radius);
    }

    @Override
    public boolean compareTo(double area) {
        boolean bigger;
        if(this.getArea()>area)
            bigger=true;
        else
            bigger=false;
        return bigger;
    }
    
    
}