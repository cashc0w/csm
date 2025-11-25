
package lab10.pkg1da;

import java.io.*;
import java.util.*;

public class Lab101da {

    public static void main(String[] args) {
        System.out.println("enter question #:");menu();
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1: try{Q1();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.println("\nNext question? ");menu();}break;
            case 2: try{Q2();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.println("\nNext question? ");menu();}break;
            case 3: try{Q3();}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}
                    finally{System.out.println("\nNext question? ");menu();}break;
            case 4: try{Q4();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.println("\nNext question? ");menu();}break;
            case 5: try{Q5();}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}
                    finally{System.out.println("\nNext question? ");menu();}break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void menu(){
        System.out.println("[1] Question 1\n[2] Question 2\n[3] Question 3\n[4] Question 4\n[5] Question 5\n[6+] End program");
    }
    public static void Q1() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("a)");
        addition();
        System.out.println("b)");
        multiplication();
    }
    public static void addition() throws IOException{
        Scanner inpt=new Scanner(System.in);
        
        Addition q=new Addition();
        
        System.out.println(q.toString());
        ArrayList<Integer> answers=new ArrayList<>();
        
        boolean mistake=true;
        do{
            int ans=inpt.nextInt();
            if (q.getResult() == ans){
                System.out.println("You got it!");
                mistake=false;
            }
            else{
                if(answers.contains(ans))
                    System.out.println("You already entered "+ans);
                System.out.println("Wrong answer, try agian. " + q.toString());
                answers.add(ans);
            }
        }while(mistake);
    }
    public static void multiplication() throws IOException{
        Scanner inpt=new Scanner(System.in);
        
        Multiplication q=new Multiplication();
        
        System.out.println(q.toString());
        ArrayList<Integer> answers=new ArrayList<>();
        
        boolean mistake=true;
        do{
            int ans=inpt.nextInt();
            if (q.getResult() == ans){
                System.out.println("You got it!");
                mistake=false;
            }
            else{
                if(answers.contains(ans))
                    System.out.println("You already entered "+ans);
                System.out.println("Wrong answer, try agian. " + q.toString());
                answers.add(ans);
            }
        }while(mistake);
    }
    public static void Q2() throws IOException{
        Scanner inpt=new Scanner(System.in);
        
        System.out.println("Choose a file name between Shadows.txt Embers.txt and Beckoning.txt:");
        String fileName=inpt.nextLine();
        File file=new File(fileName);
        
        Scanner reader=new Scanner(file);
        int[] letterCount=new int[26];
        
        while(reader.hasNext()){
            String line=reader.nextLine().toUpperCase();
            ArrayList<Character> chars=new ArrayList<>();
            for(int i=0;i<line.length();i++)
                chars.add(line.charAt(i));
            int i=0;
            for(int count:letterCounter(chars))
                letterCount[i++]+=count;
        }
        char letter='A';
        for(int count:letterCount)
            System.out.println("\tNumber of "+(letter++)+"'s: "+count);
    }
    public static int[] letterCounter(ArrayList<Character> chars){
        int[] letterCount=new int[26];
        //Collections.sort(chars);
        for(char ch:chars){
            if(ch>=65 && ch<90)
                letterCount[ch-65]++;
        }
        return letterCount;
    }
    public static void Q3() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("Enter a URL: ");
        String URLString=inpt.nextLine();
        java.net.URL url = new java.net.URL(URLString); 
        
        Scanner reader = new Scanner(url.openStream()); 
        
        ArrayList<Integer> scores=new ArrayList<Integer>();
        
        while(reader.hasNext())
            scores.add(reader.nextInt());
        //Sum to find total and average, and printout the scores
        int sum=0, count=0;
        System.out.print("here are the scores from the file (8 per line)");
        for(int score:scores){
            sum+=score;
            if(count%8==0)
                System.out.println();
            System.out.print(score+" ");count++;
        }
        
        System.out.println("\nTotal= "+sum+" Average= "+(sum/scores.size()));
            
        
    }
    public static void Q4() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("Enter the name of the author:");
        String authorName = inpt.nextLine();
        System.out.println("Enter the title of the book:");
        String bookTitle = inpt.nextLine();

        writeAuthor(authorName);
        writeBook(authorName, bookTitle);
    }
    public static void writeAuthor(String authorName) throws IOException{
        File file = new File("Authors.txt");
        ArrayList<String> authors = new ArrayList<>();

        // Read existing authors from Authors.txt
        Scanner reader = new Scanner(file);
        String line;
        while (reader.hasNext()) {
            line=reader.nextLine();
            authors.add(line);
        }
        reader.close();
        
        authors.add(authorName);
        Collections.sort(authors);
        PrintWriter printer = new PrintWriter(file);
        for (String author : authors) {
            printer.println(author);
        }
        printer.close();
    }
    public static void writeBook(String authorName, String bookTitle) throws IOException{
        File authorsFile = new File("Authors.txt");
        File booksFile = new File("Books.txt");

        // Read Authors.txt to find the line number of the author's name
        Scanner reader = new Scanner(authorsFile);
        int lineNumber = 0;
        String line;
        while ((line = reader.nextLine()) != null) {
            lineNumber++;
            if (line.compareTo(authorName) == 0) {
                break;
            }
        }
        reader.close();
        // Append book's title to Books.txt
        FileWriter writer = new FileWriter(booksFile, true);
        writer.write(lineNumber + ": " + bookTitle + "\n");
        writer.close();

        System.out.println("Book title \"" + bookTitle + "\" has been successfully added to Books.txt.");
    }
    public static void Q5() throws IOException{
        Scanner inpt=new Scanner(System.in);
        GeometricObject[] shapes=new GeometricObject[6];
        shapes[0]=new Rectangle(1,2);
        shapes[1]=new Rectangle(2,3);
        shapes[2]=new Triangle(3,4,5);
        shapes[3]=new Triangle(6,7,8);
        shapes[4]=new Circle(1);
        shapes[5]=new Circle(3);
        System.out.println("Here are the hard coded shapes:");
        for(int i=0;i<6;i++){
            System.out.println(shapes[i].toString());
        }
        System.out.println();
        System.out.println("Total ara of shapes is "+SumAll(shapes));
        
    }
    public static double SumAll(GeometricObject[] shapes){
        double sumAll=0;
        
        for (GeometricObject obj : shapes) {
            if (obj instanceof Summable) {
                sumAll += ((Summable) obj).SumMyArea();
            }
        }
        return sumAll;
    }
}
//classes q1
interface Calculatable{
    int num1=0;
    int num2=0;
    
    public int getResult();
    
    
}
class Addition implements Calculatable{
    private int num1;
    private int num2;
    private int ans;
    
    Addition(){
        num1=(int)(Math.random()*10);
        num2=(int)(Math.random()*10);
        ans=num1+num2;
    }
    public int getNum1(){
        return num1;
    }
    public int getNum2(){
        return num2;
    }
        
    @Override
    public int getResult(){
        return ans;
    }
    @Override
    public String toString(){
        return (num1+" + "+num2+"?");
    }
}
class Multiplication implements Calculatable{
    private int num1;
    private int num2;
    private int ans;
    
    Multiplication(){
        num1=(int)(Math.random()*10);
        num2=(int)(Math.random()*10);
        ans=num1*num2;
    }
    public int getNum1(){
        return num1;
    }
    public int getNum2(){
        return num2;
    }
        
    @Override
    public int getResult(){
        return ans;
    }
    @Override
    public String toString(){
        return (num1+" x "+num2+"?");
    }
}








//classes q5
interface Summable{
    public double SumMyArea();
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

class Rectangle extends GeometricObject implements Summable{
    private double width;private double length;
    Rectangle(){
      super();
      width=0;length=0;
    }
    Rectangle(double width, double length){
      super();
      this.width=width;this.length=length;
    }

    @Override
    public double getArea() {
        return width*length;
    }

    @Override
    public double getPerimeter() {
        return 2*(width+length);
    }

    @Override
    public double SumMyArea() {
        return this.getArea();
    }
    public String toString(){
        return "Rectangle of sides " + width + " and " + length+", and area of "+this.getArea();
    }        
}
class Triangle extends GeometricObject implements Summable{
    private double side1;
    private double side2;
    private double side3;

    // Default constructor
    public Triangle() {
        this.side1 = 1.0;
        this.side2 = 1.0;
        this.side3 = 1.0;
    }
    // Constructor with specified sides
    public Triangle(double side1, double side2, double side3){
        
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
        return "Triangle of sides " + side1 + ", " + side2 + " and " + side3+", and area of "+this.getArea();
    }

    @Override
    public double SumMyArea() {
        return this.getArea();
    }
}
class Circle extends GeometricObject implements Summable{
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
    
    public boolean equals(Circle o){
        if(this.radius==o.radius){
           return true; 
        }else return false;
    }
    @Override
    public String toString(){
        return("The circle with radius "+radius+" has area of "+this.getArea());
    }
    @Override
    public double SumMyArea() {
        return this.getArea();
    }
}
