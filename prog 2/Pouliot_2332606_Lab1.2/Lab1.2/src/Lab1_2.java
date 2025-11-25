import java.util.Random;
import java.util.Scanner;
import java.util.Date;

public class Lab1_2 {

    public static void main(String[] args) {
        Scanner inpt=new Scanner(System.in);
        System.out.println("Which question would you like? (1-3)");
        int q=inpt.nextInt();
        switch(q){
            case 1: Q1(); break;
            case 2: Q2(); break;
            case 3: Q3(); break;
        }
    }
    public static void Q1(){
        Random random=new Random(1000);
        for (int i=0; i<50;i++){
            if (i%10==0 && i != 0){ //makes it so that 10 numbers are printed per line
                System.out.println();
            }
            System.out.printf("%d ",random.nextInt(100));
        }
    }
    public static void Q2(){
        Date date=new Date();
        long time;
        
        for(int i=0; i<8; i++){//loop to print every asked dates
            time=10000* (long)(Math.pow(10,i));//increases time by one 0 digit 
            date.setTime(time);
            System.out.println(date.toString());
        }
    }
    public static void Q3(){
        Account account=new Account(1122,20000);//account created, annual intrest is 4.5%
        account.withdraw(2500);account.deposit(3000);
        System.out.printf("The account has a balance of %.2f, and will gain a monthly interest "
                + "of %.2f$.\nThe account was created on %s.", account.getBalance(), 
                account.getMonthlyInterest(), account.getDateCreated());
    }
    
    
}
