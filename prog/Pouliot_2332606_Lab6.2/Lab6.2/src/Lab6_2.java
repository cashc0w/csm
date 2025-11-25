/*Noah Pouliot, 2332606, Lab6.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab6_2 {

    public static void main(String[] args) {
       Q4();Q5(); Q1();Q2();Q3();
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a integer to find the sum of its digits: ");
        long n=inpt.nextLong();
        System.out.println("The sum of its digits is: "+sumDigits(n));
    }
    public static int sumDigits(long n){
        int sum=0;
        while(n>=1){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a number to check if it is a palindrome: ");
        int number=inpt.nextInt();
        System.out.println("Your number being a palindrome is "+isPalindrome(number));
    }
    public static boolean isPalindrome(int number){
        int reverseNum=reverse(number);
        boolean palindromeIs = reverseNum==number;
        return palindromeIs;
    }
    public static int reverse(int number){
        int reverseNum=0, digit, t =number;
        double count=0.1;
        while (t>=1){//Find the position of the first digit
            count*=10;
            t/=10;
        }
        while(number>=1){//Place the last digit at the position found previously
            digit=number%10;
            //Add every number at their right reversed position
            reverseNum+= (int)count*digit;
            count/=10;
            number/=10;
        }
        return reverseNum;
    }
    public static void Q3(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int number=inpt.nextInt();
        System.out.print("Your number in reverse is ");
        reverse2(number);
    }
    public static void reverse2(int number){
        int reverseNum=0, digit, t =number;
        double count=0.1;
        while (t>=1){//Find the position of the first digit
            count*=10;
            t/=10;
        }
        while(number>=1){//Place the last digit at the position found previously
            digit=number%10;
            //Add every number at their right reversed position
            reverseNum+= (int)count*digit;
            count/=10;
            number/=10;
        }
        System.out.println(reverseNum);
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        double n1=inpt.nextDouble(),n2=inpt.nextDouble(),n3=inpt.nextDouble();
        System.out.print("Your numbers sorted: ");
        displaySortedNumber(n1,n2,n3);
    }
    public static void displaySortedNumber(double num1, double num2, double num3){
        if(num1<num2 && num2<num3){
            System.out.printf("%.3f %.3f %.3f \n",num1, num2, num3 );
        }
        else if(num1<num3 && num3<num2){
            System.out.printf("%.3f %.3f %.3f \n",num1, num3, num2 );
        }
        else if(num3<num2 && num2<num1){
            System.out.printf("%.3f %.3f %.3f \n",num3, num2, num1 );
        }
        else if(num3<num1 && num1<num2){
            System.out.printf("%.3f %.3f %.3f \n",num3, num1, num2 );
        }
        else if(num2<num1 && num1<num3){
            System.out.printf("%.3f %.3f %.3f \n",num2, num1, num3 );
        }
        else {//if(num2<num3 && num3<num1){
            System.out.printf("%.3f %.3f %.3f \n",num2, num3, num1 );
        }
    }
    public static void Q5(){
        int count;
        double celsius=40.0, farenheit=120.0;
        String c="Celsius", f="Farenheit";
        System.out.printf("%-12s%-12s| %-12s%-12s\n",c,f,f,c);
        for(count=0;count<10;count++){
            System.out.printf("%-12.1f%-12.1f| %-12.1f%-12.2f\n",
                    celsius,celsiusToFarenheit(celsius),farenheit,
                    farenheitToCelsius(farenheit));
            celsius-=1; farenheit-=10;
        }
    }
    public static double celsiusToFarenheit(double celsius){
        double farenheit=celsius*9/5 + 32;
        return farenheit;
    }
    public static double farenheitToCelsius(double farenheit){
        double celsius=5/9.0*(farenheit-32);
        return celsius;
    }
}