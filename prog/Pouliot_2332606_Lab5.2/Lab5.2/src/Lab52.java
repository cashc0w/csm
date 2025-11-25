/*Noah Pouliot, 2332606, Lab5.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab52 {

    public static void main(String[] args) {
        //Q1();Q2();Q3_1();Q3_2();Q3_3();
        Q3_4();
        //Q5();Q4();
    }
    public static void Q1(){
        int n=0;
        while((Math.pow(n,2))<=12000){
            ++n;
        }
        System.out.println("The smallest number to be bigger then 12000 when to the power of 2 is: " + n);
        
        n=0;
        while(Math.pow(n, 3)<12000){
            ++n;
        }
        System.out.println("The biggest number that is inferior to 12000 when to to the power of 3 is: "+ --n);
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter an integer to find its factors: ");
        int num=inpt.nextInt();
        int divisor=2;
        
        while(num>=divisor){
            while(num%divisor==0){
                System.out.print(divisor+" ");
                num=num/divisor;
            }
            
            divisor++;
        }
        System.out.println();
            
    }
    public static void Q3_1(){
        int num=1, start=1, count;
        
        
        for(count=0; count<6; count++){
            while(num<=start){
                System.out.printf("%2d", num);
                num++;
            }
            num=1;
            start++;
            System.out.println();
        }
    }
    public static void Q3_2(){
        int num=1, start=6, count;
        
        
        for(count=0; count<6; count++){
            while(num<=start){
                System.out.printf("%2d", num);
                num++;
            }
            num=1;
            start--;
            System.out.println();
        }
    }
    public static void Q3_3(){
        int num=1, start=6, count, count2;
        
        for(count=0; count<6; count++){
            for(count2=0;count2<6;count2++){
                if (start>num){ 
                    System.out.print("  ");
                    start--; 
                }
                else { 
                    System.out.printf("%-2d", start);
                    start--;
                }
            }
            num++;
            start=6;
            System.out.println();
            
        }
    }
    public static void Q3_4(){
        int num=6, start=6, count, count2, print=1;
        
        for(count=0; count<6; count++){
            for(count2=0;count2<6;count2++){
                if (start>num){
                    System.out.print("  ");
                    start--;
                }
                else { 
                    System.out.printf("%-2d", print);
                    start--; print++;
                }
            }
            num--;
            start=6; print=1;
            System.out.println();
            
        }
    }
    public static void Q4(){
        int num=1, start=8,  
            count, count2;
        float print=0.5f;
        String s=" ";
        
        for(count=0; count<8; count++){
            for(count2=0;count2<15;count2++){
                if (start>num && start>1){ //Requirements for first blanks
                    System.out.printf("%4s",s);
                    start--;
                }
                else if(start<=num && start>=1){ //Requirements for decreasing numbers
                    print*=2;//Get the increasing powers of 2
                    System.out.printf("%4d", (int)print);
                    start--;
                   }
                else if((-start)+2<=num && ((start*-1)>=0)){ // Requirements for increasing numbers
                    print/=2;//Get the decreasing powers of 2
                    System.out.printf("%4d", (int)print);
                    start--;
                    }
                else if (start<num && start<1){//Requiremens for last blanks
                    System.out.printf("%4s",s);
                    start--;
                    }
            }
            num++;
            start=8; print=0.5f;
            System.out.println();
        }
    }
    public static void Q5(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s=inpt.nextLine();
        int length=s.length(), count;
        final int LENGTH=length;
        
        for(count=0; count<=(LENGTH-1); count++){
            System.out.print(s.charAt(--length));
            
        }
        System.out.println();
    }
}
