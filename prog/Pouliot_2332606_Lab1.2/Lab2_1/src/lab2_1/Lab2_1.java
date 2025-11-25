
package lab2_1;
import java.util.Scanner;
public class Lab2_1 {

    public static void main(String[] args) {
        Q1(); 
        Q2();
        Q3();
        Q4();
        Q5();
    }
    public static void Q1() {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter miles: ");
        double miles=input.nextDouble();
        double kValue=1.6;
        double kilometers= miles*kValue;    
        System.out.println(miles+" miles equal "+kilometers+" kilometers.");
    }
    public static void Q2() {
        Scanner input2=new Scanner(System.in);
        final double TRIANGLE= Math.pow(3, 1.0/2);
        System.out.print("\nEnter side lenght of equilateral triangle: ");
        double lenght=input2.nextDouble();
        double area= TRIANGLE/4*lenght*lenght;    
        double volume= lenght*area; 
        System.out.println("Area= " +area+ " Volume= "+volume);
     
    }
    public static void Q3() {
        Scanner input3=new Scanner(System.in);
        System.out.print("\nEnter subtotal: ");
        double subtotal=input3.nextDouble();
        System.out.print("Enter gratuity (%): ");
        double gratuity= input3.nextDouble(); 
        double total= (1+(gratuity/100))*subtotal;
        System.out.println("Total:"+total);
    }
    public static void Q4(){
        Scanner input4=new Scanner(System.in);
        System.out.print("\nEnter a 3 digit number: ");
        int number=input4.nextInt();
        int value1= number%10;
        int value2= (number/10)%10;
        int value3= number/100;
        System.out.println("The multiplication of every digit in your number is " +(value1*value2*value3));
    }
    public static void Q5(){
        Scanner input5=new Scanner(System.in);
        System.out.print("\nAcceleration of the plane:");
        double accl=input5.nextDouble();
        System.out.print("Speed for take off: ");
        double speed=input5.nextDouble();
        double lenght=(Math.pow(speed, 2))/accl/2;
        System.out.println("The plane needs a track of a minimal lenght of "+lenght);
    }
}
