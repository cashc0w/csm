/*Noah Pouliot, 2332606, Lab6.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab61 {
    public static void main(String[] args) {
       Q2_2();Q2_1();Q3_2();Q3_1();Q5_2();Q5_1();
    }
    public static void Q1_1() {
        //Lab5.1 #5 -> do-while loop
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter the number of lines: ");
        int numLine=inpt.nextInt();
        
        int num=1;
        int start=numLine; //Makes it possible for any number
        int count=0;
        int count2=numLine;   
        String s=" ";
        
        do{ 
            do{
                if (start>num && start>1){ //Requirements for first blanks
                    System.out.printf("%3s",s);
                }
                else if(start<=num && start>=1){ //Requirements for decreasing numbers
                    System.out.printf("%-3d", start);   
                }
                else if((-start)+2<=num && ((start*-1)>=0)){ // Requirements for increasing numbers
                    System.out.printf("%-3d", (-start+2));    
                }
                else if (start<num && start<1){//Requiremens for last blanks
                    System.out.printf("%3s",s);
                }
                start--;
                count2--;
            }while(count2>-numLine-1);
            
            System.out.print("\n"); //Skip line and start with new number
            start=numLine;
            num++; //Value of the biggest number in every line
            count2=numLine;
            count++; //Count lines
        }while (count<numLine);//End program when required line is reached
        
    }
    public static void Q1_2() {
        //Lab5.1 #5 -> for loop
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter the number of lines: ");
        final int numLine=inpt.nextInt();
        
        int num=1;
        int start=numLine; //Makes it possible for any number
        int count;
        int count2;//=numLine;   
        String s=" ";
        
        for (count=0;count<numLine;count++){ //End program when required line is reached
            for(count2=numLine;count2>-numLine-1;count2--){
                if (start>num && start>1){ //Requirements for first blanks
                    System.out.printf("%3s",s);  
                }
                else if(start<=num && start>=1){ //Requirements for decreasing numbers
                    System.out.printf("%-3d", start); 
                }
                else if((-start)+2<=num && ((start*-1)>=0)){ // Requirements for increasing numbers
                    System.out.printf("%-3d", (-start+2)); 
                }
                else if (start<num && start<1){//Requiremens for last blanks
                    System.out.printf("%3s",s);
                }
                start--;
            }
            System.out.print("\n"); //Skip line and start with new number
            start=numLine;
            num++; //Value of the biggest number in every line
            //count2=numLine;
             
        }
        
    }
    public static void Q2_1() {
        //Lab5.1 #2 -> do-while
        int count=0;
        int miles=0;
        double kilos;
        double change=1.609;
        String s1="Miles:";
        String s2="Kilometers: ";
        System.out.printf("\n%-15s %s\n", s1, s2); //base of the table
        do{
            //++miles;
            kilos= (++miles)*change;
            
            System.out.printf("%-17d %.3f\n", miles, kilos); //Makes every thing fit in columms
            ++count;
        }while(count<10);
    }
    public static void Q2_2() {
        //Lab5.1 #2 -> for loop
        int count;
        int miles=0;
        double kilos;
        double change=1.609;
        String s1="Miles:";
        String s2="Kilometers: ";
        System.out.printf("\n%-15s %s\n", s1, s2); //base of the table
        for(count=0;count<10;count++){
            //++miles;
            kilos= (++miles)*change;
            
            System.out.printf("%-17d %.3f\n", miles, kilos); //Makes every thing fit in columms
            
        }
    }
    public static void Q3_1() {
        //Lab5.2 #2 -> do-while loop
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter an integer to find its factors: ");
        int num=inpt.nextInt();
        int divisor=2;
        
        do{
            while(num%divisor==0){
                System.out.print(divisor+" ");
                num/=divisor;
            }            
            divisor++;
        }while(num>=divisor);
        System.out.println();
          
    }
    public static void Q3_2() {
        //Lab5.2 #2 -> for loop
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter an integer to find its factors: ");
        int num=inpt.nextInt();
        int divisor;
        
        for(divisor=2;divisor<=num; divisor++){
            while(num%divisor==0){
                System.out.print(divisor+" ");
                num/=divisor;
            }
        }
        System.out.println();
        
    } 
    public static void Q4_1() {
        //Lab5.2 #4 -> do-while loop
        int num=1, start=8,  
            count=0, count2=0;
        float print=0.5f;
        String s=" ";
        
        do{
            do{
                count2++;
                if (start>num && start>1){ //Requirements for first blanks
                    System.out.printf("%4s",s);
                }
                else if(start<=num && start>=1){ //Requirements for decreasing numbers
                    print*=2;//Get the increasing powers of 2
                    System.out.printf("%4d", (int)print);
                }
                else if((-start)+2<=num && ((start*-1)>=0)){ // Requirements for increasing numbers
                    print/=2;//Get the decreasing powers of 2
                    System.out.printf("%4d", (int)print);
                }
                else if (start<num && start<1){//Requiremens for last blanks
                    System.out.printf("%4s",s);
                }
                start--;
            }while(count2<15);
            num++;
            start=8; print=0.5f;
            System.out.println();
            count++;
            count2=0;
        }while(count<8);
    }
    public static void Q4_2() {
        //Lab5.2 #4 -> while loop
        int num=1, start=8,  
            count=0, count2=0;
        float print=0.5f;
        String s=" ";
        
        while(count<8){
            while(count2<15){
                count2++;
                if (start>num && start>1){ //Requirements for first blanks
                    System.out.printf("%4s",s);
                }
                else if(start<=num && start>=1){ //Requirements for decreasing numbers
                    print*=2;//Get the increasing powers of 2
                    System.out.printf("%4d", (int)print);
                }
                else if((-start)+2<=num && ((start*-1)>=0)){ // Requirements for increasing numbers
                    print/=2;//Get the decreasing powers of 2
                    System.out.printf("%4d", (int)print);
                }
                else if (start<num && start<1){//Requiremens for last blanks
                    System.out.printf("%4s",s);
                }
                start--;
            }
            num++;
            start=8; print=0.5f;
            System.out.println();
            count++;
            count2=0;
        }
    }
    public static void Q5_1() {
        //Lab5.2 #4 -> while loop
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s=inpt.nextLine();
        int length=s.length(), count=0;
        final int LENGTH=length;
        
        while(count<=(LENGTH-1)){
            System.out.print(s.charAt(--length));
            count++;
        }
        System.out.println();
    }
    public static void Q5_2() {
        //Lab5.2 #4 -> do-while loop
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s=inpt.nextLine();
        int length=s.length(), count=0;
        final int LENGTH=length;
        
        do{
            System.out.print(s.charAt(--length));
            count++;
        }while(count<=(LENGTH-1));
        System.out.println();
    }
}
