/*Noah Pouliot, 2332606, Lab8.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab8_1 {

    public static void main(String[] args) {
        Q1();
    }
    public static void Q1(){
        int[] count= new int[10];
        int random, i;
        for(i=0;i<100;i++){
            random=(int)(Math.random()*10);
            count[random]++;
        }
        for(i=0;i<10;i++){
            System.out.println(i+" appeared randomly "+count[i]+" times.");
        }
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        System.out.println("Enter D for double inputs and I for int inputs:");
        String choice=inpt.nextLine().trim();
        int i;
        if (choice.equalsIgnoreCase("D")){
            double[] dInput=new double[10];
            System.out.println("Enter 10 double values:");
            for(i=0; i<10; i++){
                dInput[i]=inpt.nextDouble();
            }
            System.out.println("The average is "+average(dInput));
        }
        else if (choice.equalsIgnoreCase("I")){
            int[] iInput=new int[10];
            System.out.println("Enter 10 integer values:");
            for(i=0; i<10; i++){
                iInput[i]=inpt.nextInt();
            }
            System.out.println("The average (integer) is "+average(iInput));
        }
        else {
            System.out.println("Invalid choice");
        }
        
    }
    public static int average(int input[]){
        int sum=0, i;
        for(i=0; i<10; i++){
            sum+=input[i];
        }
        return sum/10;
    }
    public static double average(double input[]){
        double sum=0;
        for(int i=0; i<10; i++){
            sum+=input[i];
        }
        return sum/10;
    }
    public static void Q3(){
        Scanner inpt=new Scanner(System.in);
        
        double[] input=new double[10];
        System.out.print("Enter 10 numbers: ");
        for(int i=0; i<10; i++){
            input[i]=inpt.nextDouble();
        }
        
        System.out.println("The minimum number is "+min(input));
    }
    public static double min(double input[]){
        double min=input[0];
        for(int i=1; i<10; i++){
            if(min>input[i]){
                min=input[i];
            }
        }
        return min;
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        
        double[] input=new double[10];
        System.out.print("Enter 10 numbers: ");
        for(int i=0; i<10; i++){
            input[i]=inpt.nextDouble();
        }
        
        System.out.println("The minimum number is situated at index "+indexOfSmallestElement(input));
    }
    public static int indexOfSmallestElement(double input[]){
        double min=input[0]; int minIndex=0;
        for(int i=1; i<10; i++){
            if(min>input[i]){
                min=input[i];
                minIndex=i;
            }
        }
        return minIndex;
    }
    public static void Q5(){
        //Creating the initial array and variables for the numbers
        int[] original= new int[10];
        int i, min, max, t=9;
        double sum=0;
        for(i=0;i<10;i++){
            original[i]=(int)(Math.random()*61)+20;
        }
        //A1)
        System.out.print("A) while loop ");
        i=0;
        while(i<10){
            System.out.print(original[i++]+" "); 
        }
        //A2)
        System.out.print("\nA) for-each loop ");
        for(int value: original){
            System.out.print(value+" ");
        }
        //B)
        System.out.print("\nB) ");
        for(i=0; i<10; i++){
            sum+=original[i];
        }
        System.out.println("Sum is "+sum+" Avarage is "+(sum/10));
        //C)
        System.out.print("C) ");
        min=original[0]; max=original[0];
        for(i=0; i<10; i++){
            if(min>original[i]){
                min=original[i];
            }
        }
        for(i=0; i<10; i++){
            if(max<original[i]){
                max=original[i];
            }
        }
        System.out.println("Max: "+max+" Min: "+min);
        //D)
        System.out.print("D) ");
        int[] reversed=new int[10];
        for(i=0; i<10; i++){//reverse in new array
            reversed[i]=original[t--];
        }
        System.out.print("Original: ");
        for(int value: original){//print reversed array
            System.out.printf("%d ", value);
        }
        System.out.print("\nReversed: ");
        for(int value: reversed){//print reversed array
            System.out.printf("%d ", value);
        }
        //E)
        System.out.print("\nE) ");
        int[] shuffled=new int[10];
        int index;
        for(i=0; i<10; i++){//reverse in new array
            index=(int)(Math.random()*10);
            if (shuffled[index]!=0){
                --i;
            }
            else{
            shuffled[index]=original[i];
            }
        }
        System.out.print("Original: ");
        for(int value: original){//print reversed array
            System.out.printf("%d ", value);
        }
        System.out.print("\nShuffled: ");
        for(int value: shuffled){//print reversed array
            System.out.printf("%d ", value);
        }
    }
}
