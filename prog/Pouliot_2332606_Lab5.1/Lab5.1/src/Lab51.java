/*Noah Pouliot, 2332606, Lab5.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab51 {

   
    public static void main(String[] args) {
        //Q1(); Q2();Q3(); Q4();
        Q5();
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a bunch of integers, the sequence will end at integer 0: ");
        int input=inpt.nextInt();

        int positiveNum=0;
        int negativeNum=0;
        double sum=0;
        int count=0;
        if(input==0){
            System.out.println("No number was entered else than 0.");
        }
        else{
            while (input != 0){
                if(input>0){
                    ++positiveNum; //Count the number of positive number
                }
                else if(input<0){
                    ++negativeNum; //Count the number of negative number
                }
                ++count; //Count the number of numbers
                sum+=input; //Add every number

                input=inpt.nextInt();
            }
            System.out.println("The number of positives is: " + positiveNum);
            System.out.println("The number of negatives is: " + negativeNum);
            System.out.println("The total is: " + sum);
            System.out.println("The average is: " + sum/count);
        }
    }
    public static void Q2(){
        int count=0;
        int miles=0;
        double kilos;
        double change=1.609;
        String s1="Miles:";
        String s2="Kilometers: ";
        System.out.printf("%-15s %s\n", s1, s2); //base of the table
        while(count<10){
            //++miles;
            kilos= (++miles)*change;
            
            System.out.printf("%-17d %.3f\n", miles, kilos); //Makes every thing fit in columms
            ++count;
        }
    }
    public static void Q3(){
        int year=0;
        int tuition=10000;
        double tuition10=tuition*Math.pow(1.05, 10);//Expoentional formula to find tuition afetr 10 years
        System.out.println("\nThe tuition price after 10 years will be: "+tuition10);
        
        double totalPrice=0;
        int count=0;
        while(count<4){
            totalPrice += tuition10*Math.pow(1.05, ++year);//Adding the tuition rice of every year
            ++count;
            
        }
        System.out.println("The total for the 4 years after that is: "+totalPrice+"\n");
        
    }
    public static void Q4(){
        int lineCount=0;
        int number=100;
        
        while (number<=200){
            if(number%5==0 ^ number%6==0){ 
                //Find all numbers that are divisibleby 5 or 6 but not both
                System.out.print(number+" ");
                ++lineCount;
            }
            if (lineCount==10){
                lineCount=0;
                System.out.print("\n");
            }
            number++;
            
        }
        System.out.print("\n");
    }
    public static void Q5(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter the number of lines: ");
        int numLine=inpt.nextInt();
        
        int num=1;
        int start=numLine; //Makes it possible for any number
        int count=0;
        int count2=numLine;   
        String s=" ";
        
        while (count<numLine){ //End program when required line is reached
            /*if (numLine>15){
                System.out.println("Invalid input");
                break;
                }*/ //but it is it really necessary

            while(count2>-numLine-1){
                if (start>num && start>1){ //Requirements for first blanks
                    System.out.printf("%3s",s);
                    start--;
                    count2--;
                }
                else if(start<=num && start>=1){ //Requirements for decreasing numbers
                    System.out.printf("%-3d", start);
                    start--;
                    count2--;
                }
                else if((-start)+2<=num && ((start*-1)>=0)){ // Requirements for increasing numbers
                    System.out.printf("%-3d", (-start+2));
                    start--;
                    count2--;
                }
                else if (start<num && start<1){//Requiremens for last blanks
                    System.out.printf("%3s",s);
                    start--;
                    count2--;
                }
            }
            System.out.print("\n"); //Skip line and start with new number
            start=numLine;
            num++; //Value of the biggest number in every line
            count2=numLine;
            count++; //Count lines
        }
        
    }
}
