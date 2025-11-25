/*Noah Pouliot, 2332606, Lab7.2
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab7_2 {
    public static void main(String[] args) {
        Q5();
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int numStudents=inpt.nextInt(), i, max=0;
        int[] scores=new int[numStudents];
        
        System.out.print("Enter there grades: ");
        for(i=0; i<numStudents; i++){//get rades from the user
            scores[i]=inpt.nextInt();
        }
        for(i=0; i<numStudents; i++){
            if(scores[i]>max){//find the biggest grade
                max=scores[i];
            }
        }
        for(i=0; i<numStudents; i++){//print grades with method
            System.out.println("Student "+(i+1)+" score is "+scores[i]+" and grade is "+grade(i, max, scores));
        }
    }
    public static char grade(int i, int max, int[] scores){
        char grade;
        if(scores[i]>=max-10){//Find the corresponding grade
            grade='A';    
            }
        else if(scores[i]>=max-20){
            grade='B';
        }
        else if(scores[i]>=max-30){
            grade='C';
        }
        else if(scores[i]>=max-40){
            grade='D';
        }
        else{
            grade='F';
        } 
        return grade;               
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter ten integers: ");
        int[] original=new int[10], reversed=new int[10] ;
        int i, t=9;
        for(i=0; i<10; i++){//Store in original order
            original[i]=inpt.nextInt();
        }
        for(i=0; i<10; i++){//reverse in new array
            reversed[i]=original[t--];
        }
        for(i=0; i<10; i++){//print reversed array
            System.out.printf("%d ", reversed[i]);
        }
        
    }
    public static void Q3(){
        Scanner inpt=new Scanner(System.in);
        int[] occurence=new int[100];
        System.out.print("Enter integers between 1 and 100 (input ends at 0): ");
        int n=inpt.nextInt(), i;
        while(n!=0){//End input a 0
            occurence[n-1]+=1; //count every occurence
            n=inpt.nextInt();
        }
        for(i=0; i<100; i++){//Print only the occurences and with right plurial
            if(occurence[i]==1){
                System.out.println((i+1)+" occurs "+occurence[i]+" time.");
            }
            else if(occurence[i]>1){
                System.out.println((i+1)+" occurs "+occurence[i]+" times.");
            }
        }
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        int[] scores=new int[100];
        System.out.print("Enter scores (input ends at negative number): ");
        int i=0, sum=0, count=0;
        int num=inpt.nextInt();
        while(num>=0){//Enter scores, find sum and how much scores
            scores[i]=num;
            sum+=scores[i++];
            num=inpt.nextInt();
            count++;
        }
        double average=sum/count;//Average
        
        int aboveAverage=0, belowAverage=0;
        for(i=0;i<count;i++){//Find below or above
            if(scores[i]>=average){
                aboveAverage++;
            }
            else if(scores[i]<average){
                belowAverage++;
            } 
        }
        System.out.println("The average score is "+ average+
                ", there are "+aboveAverage+" grades above(>=) average and "+belowAverage+
                " grades below average.");
    }
    public static void Q5(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter ten integers: ");
        int[] num=new int[10] ;
        int i, i2, n, valid, count=0;
        
        for(i=0; i<10; i++){
            valid=0;
            n=inpt.nextInt();
            //Check if the number has been entered already
            for(i2=0;i2<i;i2++){
                if(n!=num[i2]){
                    valid++;//
                }
            }
            if(valid==i){//If not entered it will store it
                num[count]=n;
                count++;//keep track of how many numbers have been stored and where to store next
            }
        }
        System.out.print("The number of distinct numbers is "+count+"\nThe distinct numbers are: ");
        for(i=0;i<count;i++){
            System.out.print(num[i]+" ");
        }
    }
}
