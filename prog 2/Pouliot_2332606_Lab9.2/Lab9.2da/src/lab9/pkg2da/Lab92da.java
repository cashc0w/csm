
package lab9.pkg2da;
import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;
public class Lab92da {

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
        System.out.println("randomly generating 5 squares...");
        Square[] squares=new Square[5];
        for(int i=0;i<squares.length;i++){
            squares[i]=new Square(((int)(Math.random()*6+1)));
        }
        int count=1;
        for(Square square:squares){
            System.out.println("Square "+(count++) +": ");
            System.out.println("\tPerimeter: "+square.getPerimeter());
            System.out.println("\tArea: "+square.getArea());
            if(square instanceof Colorable){
                System.out.print("\tHow to color: ");square.howToColor();
            }
                
        }
        
    }
    public static void Q2() throws IOException{
        Octogon oct1=new Octogon(5);
        System.out.println("The octogon has an area of "+oct1.getArea()+" and a perimeter "+oct1.getPerimeter());
        
        Octogon octClone=oct1.clone();
        
        System.out.println("the Octogon 1 compraed to its cone is: "+oct1.compareTo(oct1));
    }
    public static void Q3() throws IOException{
        
    }
}
interface Colorable{
    
    public void howToColor();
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

class Square extends GeometricObject implements Colorable{
    double side;
    Square(){
      super();
      side=0;
    }
    Square(double side){
      super();
      this.side=side;
    }
    @Override
    public void howToColor(){
        System.out.println("Color all four sides"); 
    }

    @Override
    public double getArea() {
        return Math.pow(side, 2);
    }

    @Override
    public double getPerimeter() {
        return side*4;
    }
            
}
class Octogon extends GeometricObject implements Cloneable, Comparable<GeometricObject>{
    private double side;
    
    Octogon(){
        super();
    }
    Octogon(double side){
        super(); this.side=side;
    }
    
    @Override
    public double getArea() {
        return 2*(1+Math.pow(2,0.5))*side*side;
    }

    @Override
    public double getPerimeter() {
        return(side*8);
    }

    @Override
    public int compareTo(GeometricObject o) {
        if(this.getArea()>o.getArea()){
            return 1;
        }
        else if(this.getArea()==o.getArea()){
            return 0;
        }
        else{
            return -1;
        }
    }
    @Override
    public Octogon clone(){
        return this;
    }

    
}
class Circle extends GeometricObject implements Comparable<GeometricObject>{
    private double radius;

    // Default
    public Circle() {
        super();
        this.radius=0; 
    }
    
    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    
    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    @Override
    public int compareTo(GeometricObject o) {
        if(this.getArea()>o.getArea()){
            return 1;
        }
        else if(this.getArea()==o.getArea()){
            return 0;
        }
        else{
            return -1;
        }
    }
    public boolean equals(Circle o){
        if(this.radius==o.radius){
           return true; 
        }else return false;
    }
    @Override
    public String toString(){
        return("The circle with radius "+radius+" has area of "+this.getArea()+" and circumference of "+this.getPerimeter()+".\n"
                + "The circle being filled is "+this.isFilled()+" and its color is "+this.getColor());
    }
}