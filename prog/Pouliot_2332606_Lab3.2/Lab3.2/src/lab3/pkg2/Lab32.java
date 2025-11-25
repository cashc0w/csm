/*Noah Pouliot, 2332606, Lab3.2
for MD Istiaque Shahriar, Introduction to programming class
*/
package lab3.pkg2;
import java.util.Scanner;
public class Lab32 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      //Q1();
      //Q2();
      //Q3();
      //Q4();
      Q5();
      
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter month number and year: ");
        int monthNum=inpt.nextInt();
        int year=inpt.nextInt();
        
        switch (monthNum){
            case 1: System.out.println("January "+year+ " has 31 days");
                break;
            case 2: FebruaryQ1(year);
                break;
            case 3: System.out.println("March "+year+ " has 31 days");
                break;
            case 4: System.out.println("April "+year+ " has 30 days");
                break;
            case 5: System.out.println("May "+year+ " has 31 days");
                break;
            case 6: System.out.println("June "+year+ " has 30 days");
                break;
            case 7: System.out.println("July "+year+ " has 31 days");
                break;
            case 8: System.out.println("August "+year+ " has 31 days");
                break;
            case 9: System.out.println("September "+year+ " has 30 days");
                break;  
            case 10: System.out.println("October "+year+ " has 31 days");
                break;
            case 11: System.out.println("November "+year+ " has 30 days");
                break;
            case 12: System.out.println("December "+year+ " has 31 days");
                break;  
        }
    
    }
    public static void FebruaryQ1(int year){
        if(year%100==0){
            if(year%400==0)
                System.out.println("February "+year+" has 29 days");
            else
                System.out.println("February "+year+" has 28 days");
        }
        else{
            if(year%4==0)
                System.out.println("February "+year+" has 29 days");
            else
                System.out.println("February "+year+" has 28 days");
        }
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a 3 digit integer: ");
        int int3digit=inpt.nextInt();
        int firstDigit=int3digit/100;
        //System.out.print("first digit: " + firstDigit);
        int lastDigit=int3digit%10;
        //System.out.print("last digit: " + lastDigit);
        
        if (firstDigit==lastDigit /*^ firstDigit==-(lastDigit)*/){
            System.out.println("Your number is a palindrome number.");
        }
        else {
            System.out.println("Your number is not a palindrome number.");
                }
    }
    public static void Q3(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter the weight of your package: ");
        float iWeight=inpt.nextFloat();
                
        if(iWeight<=0){
            System.out.println("Invalid input");
        }
        else if(0<iWeight && iWeight<=1){
            System.out.println("The cost will be of 3.5");
        }
        else if(1<iWeight && iWeight<=3){
            System.out.println("The cost will be of 5.5");
        }
        else if(3<iWeight && iWeight<=10){
            System.out.println("The cost will be of 8.5");
        }
        else if(10<iWeight && iWeight<=20){
            System.out.println("The cost will be of 10.5");
        }
        else {
            System.out.println("The weight is to heavy.");
        }
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        int lotteryNum=(int)(Math.random()*10000);
        System.out.print("Enter a 3 digit integer as your lottery number: ");
        int userNum=inpt.nextInt();
        //Lottery digits
        int lotteryDigit1=lotteryNum/1000;
        int lotteryDigit2=lotteryNum%1000/100;
        int lotteryDigit3=lotteryNum%100/10;
        int lotteryDigit4=lotteryNum%10;
        //User digits
        int userDigit1=userNum/100;
        int userDigit2=userNum%100/10;
        int userDigit3=userNum%10;
        System.out.println(lotteryNum);
        if(lotteryNum/10==userNum || lotteryNum%1000==userNum){
            System.out.println("BIG WIN: 10 000$");
        }
        else if((userDigit1==lotteryDigit1 || userDigit1==lotteryDigit2 || userDigit1==lotteryDigit3 ||userDigit1==lotteryDigit4)&& (userDigit2==lotteryDigit1 || userDigit2==lotteryDigit2 || userDigit2==lotteryDigit3 ||userDigit2==lotteryDigit4)&& (userDigit3==lotteryDigit1 || userDigit3==lotteryDigit2 || userDigit3==lotteryDigit3 ||userDigit3==lotteryDigit4)){
            System.out.println("You win 3000$");
        }
        else if((userDigit1==lotteryDigit1 || userDigit1==lotteryDigit2 || userDigit1==lotteryDigit3 ||userDigit1==lotteryDigit4)|| (userDigit2==lotteryDigit1 || userDigit2==lotteryDigit2 || userDigit2==lotteryDigit3 ||userDigit2==lotteryDigit4)|| (userDigit3==lotteryDigit1 || userDigit3==lotteryDigit2 || userDigit3==lotteryDigit3 ||userDigit3==lotteryDigit4)){
            System.out.println("You win 1000$");
        }
        else {
            System.out.println("Your a loser");
        }  
    }
    public static void Q5(){
        Scanner inpt=new Scanner(System.in);
        byte computerChoice=(byte)(Math.random()*3);
        System.out.println("scissor(0), rock(1) or paper(2)");
        byte userChoice=inpt.nextByte();
        String computerName;
        String userName;
        if (computerChoice==0){
            computerName= ("scissor");
        }
        else if (computerChoice==1){
            computerName="rock";
        }
        else {
            computerName="paper";
        }
        if (userChoice==0){
            userName= ("scissor");
        }
        else if (userChoice==1){
            userName="rock";
        }
        else{
            userName="paper";
        }
        
        if(userChoice>2 || userChoice<0){
            System.out.println("Invalid choice");
        }
        else if(userChoice==computerChoice+1 || (userChoice==0 && computerChoice==2)){
            System.out.println("The computer is "+computerName+". Your WIN with "+userName);
        }
        else if(computerChoice==userChoice+1 || (computerChoice==0 && userChoice==2)){
            System.out.println("The computer is "+computerName+". Your LOOSE with "+userName);
        }
        else{
            System.out.println("The computer is also "+computerName+". There is no winner. Tie");
        }
    }
}
