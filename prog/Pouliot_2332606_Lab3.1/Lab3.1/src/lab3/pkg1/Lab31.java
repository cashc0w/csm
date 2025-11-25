
package lab3.pkg1;

import java.util.Scanner;
public class Lab31 {
    public static void main(String[] args) {
      Q4();
      //Q2();
      //Q3();
      //Q4(); 
      
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter value for a, b, c: ");
        float a=inpt.nextFloat();
        float b=inpt.nextFloat();
        float c=inpt.nextFloat();
        double dDiscrimant=(Math.pow(b,2))-4*a*c;//Find the value of the discrimiant of the quadratic formula
        if(dDiscrimant<0){
            System.out.println("Their is no answer, the equation has no real roots");
        }//No answers if discrimant is negative
        else if(dDiscrimant>0){
            double dRoot1=(-b+(Math.pow(dDiscrimant,0.5)))/(2*a);
            double dRoot2=(-b-(Math.pow(dDiscrimant,0.5)))/(2*a);
            System.out.println("There is 2 answers to this equation: "+dRoot1+" and "+dRoot2);
        }//two answers if discrimant positive
        else{//if (dDiscrimant==0){
            double dRoot1=-b/(2*a);
            System.out.println("There is 1 answers to this equation: "+dRoot1);
        }//one answer if discrimant equals to zero
       
    }
    public static void Random(){
        double dRandom=((Math.random())*100)%11;
        //int iRandom= (int) (dRandom*11);
        System.out.println((int)dRandom);
    }
    public static void Q2(){
        double dRandom=Math.random();
        int iRandom= (int) (dRandom*12)+1;
        
        if (iRandom==1){
            System.out.println("The month is January");
        }
        else if (iRandom==2){
            System.out.println("The month is February");
        }
        else if (iRandom==3){
            System.out.println("The month is Mars");
        }
        else if (iRandom==4){
            System.out.println("The month is April");
        }
        else if (iRandom==5){
            System.out.println("The month is May");
        }
        else if (iRandom==6){
            System.out.println("The month is June");
        }
        else if (iRandom==7){
            System.out.println("The month is July");
        }
        else if (iRandom==8){
            System.out.println("The month is August");
        }
        else if (iRandom==9){
            System.out.println("The month is September");
        }
        else if (iRandom==10){
            System.out.println("The month is October");
        }
        else if (iRandom==11){
            System.out.println("The month is November");
        }
        else {
            System.out.println("The month is December");
        }
    }
    public static void Q3(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter today's day: ");
        int iPresentDay=inpt.nextInt();
        System.out.print("Enter number of days elapsed since today: ");
        int iAddedDays=inpt.nextInt();
        int iFutureDay= (iPresentDay+iAddedDays)%7;
        
        if(iFutureDay==0){
            System.out.println("The futur day is Sunday");
        }
        else if(iFutureDay==1){
            System.out.println("The futur day is Monday");
        }
        else if(iFutureDay==2){
            System.out.println("The futur day is Tuesday");
        }
        else if(iFutureDay==3){
            System.out.println("The futur day is Wendesday");
        }
        else if(iFutureDay==4){
            System.out.println("The futur day is Thursday");
        }
        else if(iFutureDay==5){
            System.out.println("The futur day is Friday");
        }
        else {
            System.out.println("The futur day is Saturday");
        }
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter 3 integers: ");
        int int1=inpt.nextInt();
        int int2=inpt.nextInt();
        int int3=inpt.nextInt();
        if(int1<int2 && int2<int3){
            System.out.println("Your numbers in increasing order: "+int1+", "+int2+", "+int3);
        }
        else if(int1<int3 && int3<int2){
            System.out.println("Your numbers in increasing order: "+int1+", "+int3+", "+int2);
        }
        else if(int3<int2 && int2<int1){
            System.out.println("Your numbers in increasing order: "+int3+", "+int2+", "+int1);
        }
        else if(int3<int1 && int1<int2){
            System.out.println("Your numbers in increasing order: "+int3+", "+int1+", "+int2);
        }
        else if(int2<int1 && int1<int3){
            System.out.println("Your numbers in increasing order: "+int2+", "+int1+", "+int3);
        }
        else {//if(int2<int3 && int3<int1){
            System.out.println("Your numbers in increasing order: "+int2+", "+int3+", "+int1);
        }
          
    }
}
