/*Noah Pouliot, 2332606, Lab2.2
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab2_2 {
    public static void main(String[] args){
       Q1();
       Q2();
       Q3();
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter investment amount, for example 120000.95: ");
        double invAmmount=inpt.nextDouble(); //Obtain investement ammount of the user
        System.out.print("Enter annual interest rate, for example 8.25: ");
        double annualIntRate=inpt.nextDouble();
        double monthlyIntRate= annualIntRate/100/12; //Obtain monthly interest rate base on annual interest rate of the user
        System.out.print("Enter number of years as an integer, for example 6: ");
        int numYears=inpt.nextInt(); //Obtain number of years of investement of the user
        double futureValue=invAmmount*Math.pow((1+monthlyIntRate), (numYears*12)); //Compute the formula of future value using the values determined by the user
        System.out.println("Future value is "+futureValue);
   }
   public static void Q2(){
       int a1=1, a2=2, a3=3, a4=4, a5=5; //Creating 5 variables
       int b1=2, b2=3, b3=4, b4=5, b5=6;//Creating 5 varibles that will be exponents to their correspondig a variable
       int pow1=(int)Math.pow(a1, b1),pow2=(int)Math.pow(a2, b2),pow3=(int)Math.pow(a3, b3),pow4=(int)Math.pow(a4, b4), pow5=(int)Math.pow(a5, b5) ;
       //The line above computes the power of variable b over variable a, as integers
       System.out.println("a    b   pow(a, b)");
       System.out.println(a1+"    "+ b1+"    "+pow1);
       System.out.println(a2+"    "+ b2+"    "+pow2);
       System.out.println(a3+"    "+ b3+"    "+pow3);
       System.out.println(a4+"    "+ b4+"    "+pow4);
       System.out.println(a5+"    "+ b5+"    "+pow5); 
   }
   public static void Q3(){
       Scanner inpt=new Scanner(System.in);
       System.out.print("Enter number of minutes as an integer: ");
       int numMinutes=inpt.nextInt(); 
       int numDays=numMinutes/1440; //Transorm the number of minutes into the number of days as an integer.
       int numYears=numDays/365;//COmpute the number of days into the number of years as an integer.
       int remDays=numDays%365; //Compute the remainding days of the division in the line above.
       System.out.println(numMinutes+" minutes is approximately "+numYears+" years and "+remDays+" days."); 
   }
}

