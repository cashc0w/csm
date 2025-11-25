/*Noah Pouliot, 2332606, Lab7.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab7_2 {

    public static void main(String[] args) {
        // TODO code application logic here
        Q5();
    }
    public static void Q1(){//Table format
        System.out.printf("%-20s%s\n","Sales ammount", "Commission");
        double salesAmmount;
        for(salesAmmount=10000; salesAmmount<=100000;salesAmmount+=5000){
            System.out.printf("%-20.0f%.1f\n", salesAmmount,computeComission(salesAmmount));
        }
    }
    public static double computeComission(double salesAmmount){
        double t1=0.01, t2=5000.01, t3=10000.01, commission;
        short n1=0, n2=0;
        
        while(t1<5000.01){//First slice of commission
            if (t1>=salesAmmount){
                break;
            }
            t1+=0.01;
        }
        while(t2<10000.01){//Second slice of commission
            n1=1;//Make sur that we reach this slice(if not multiply by zero)
            if (t2>=salesAmmount){
                break;
            }
            t2+=0.01;
            
        }
        while(t3>0){//Third slice of commission
            n2=1;//Make sur that we reach this slice(if not multiply by zero)
            if(t3>=salesAmmount){
                break;
            }
            t3+=0.01;
            
        }//Compute everything together
        commission=(t1*0.08)+ n1*((t2-5000)*0.1)+ n2*((t3-10000)*0.12);
        return commission;
    }
    public static void Q2(){
        printChars('1','z',10);
    }
    public static void printChars(char ch1, char ch2, int numPerLine){
        int count, count1;
        //Find the number of lines
        double numChar=Math.ceil((int)(ch2-ch1)/numPerLine);
        for(count1=0; count1<=(int)numChar;count1++){
            for(count=0;count<numPerLine;count++){
                if(ch1>ch2){
                    break;
                }
                System.out.printf("%-2c", ch1);
                ch1++;//Next character to print
            }
            System.out.println();//Next line
        }
    
    }
    public static void Q3(){
        //Tabe format
        System.out.printf("%-10s%s\n","year: ", "num of days:");
        int year;
        for(year=2000; year<=2020;year++){
            System.out.printf("%-10d%d\n", year,numberOfDaysInAYear(year));
        }
    }
    public static int numberOfDaysInAYear(int year){
        int n;
        //Check skip year
        if(year%100==0){
            if(year%400==0)
                n=366;
            else
                n=365;
        }
        else{
            if(year%4==0)
                n=366;
            else
                n=365;
        }
        return n;
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=inpt.nextInt();
        printMatrix(n);
    }
    public static void printMatrix(int n){
        int countLine, countSide;
        for (countLine=0; countLine<n; countLine++){
            for (countSide=0; countSide<n; countSide++){
                //Select and print random 0 or 1
                System.out.printf("%-2d",(int)(Math.random()*2));
            }
            System.out.println();
        }
    }
    public static void Q5(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password=inpt.nextLine();
        checkPassword(password.trim());
    }
    public static void checkPassword(String password){
        int ch, length=password.length();
        short good=0, good2=0;
        //Check if only letter or digit
        for(ch=0;ch<length;ch++){ 
            if(Character.isLetterOrDigit(password.charAt(ch))){
                good2++;
            }  
        }
        //Check if atleast 2 letters
        for(ch=0;ch<length;ch++){
            if(Character.isDigit(password.charAt(ch))){
                good++;
            }  
        }
        //Check if all conditions were met
        if(length>=8 && good2==length && good>=2){
            System.out.println("Valid Password");
        }
        else{
            System.out.println("Invalid Password");
        }
    }
}
