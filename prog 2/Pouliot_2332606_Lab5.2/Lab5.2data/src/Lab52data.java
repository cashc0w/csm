import java.util.ArrayList;
import java.util.Scanner;
public class Lab52data {

    public static void main(String[] args) {
        System.out.println("enter question #:");
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1:Q1();break;
            case 2:Q2();break;
            case 3:Q3();break;
            case 4:Q4();break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    
    
    public static void Q1() {
        Scanner input = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<Integer>();

        // Prompt the user to enter a sequence of numbers ending with 0
        System.out.print("Enter a list of numbers ending with 0: ");
        Integer number = input.nextInt();
        do {
            list.add(number);
            number = input.nextInt();
        } while (number != 0);

        // Display the largest number in the input 
        System.out.println("The largest number in the list is " + maximum(list));
    }

    // Method that returns the maximum value in an ArrayList of integers
    public static Integer maximum(ArrayList<Integer> list) {
    if (list.isEmpty())
            return null;

    Integer max = list.get(0);
    for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > max)
        max = list.get(i);
    }
    return max;
    }
    
    
    
    public static void Q2(){
        ArrayList<Integer> list=new ArrayList<>(10);
        for(int i=1;i<=10;i++){
            list.add(i);
        }
        shuffle(list);
    }
    public static void shuffle(ArrayList<Integer> list){
        System.out.print("Initial array: ");
        for(Integer num:list){
            System.out.print(num+" ");
        }System.out.println();
        for(int i=0; i<list.size();i++){
            int randomIndex= (int)(Math.random()*list.size());
            int memo=list.get(randomIndex);
            list.set(randomIndex,list.get(i));
            list.set(i,memo);
            
        }
        System.out.print("Shuffled array: ");
        for(Integer num:list){
            System.out.print(num+" ");
        }System.out.println();
    }
    
    
    public static void Q3(){
        Scanner input = new Scanner(System.in);

        ArrayList<Double> list = new ArrayList<Double>();

        System.out.print("Enter a list of 5 numbers: ");
        for (int i = 0; i < 5; i++) {
            list.add(input.nextDouble());
    }
        System.out.println("The total for the list of numbers is: " + sum(list));
    }

    public static double sum(ArrayList<Double> list){
        Double total = 0.0;
        for (int i = 0; i < list.size(); i++){
            total += list.get(i);
        }
        return total;
    }
    
    //34 5 3 5 6 4 33 2 2 4
    
    
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>(10);
        //list.add(0);
        System.out.print("enter 10 integers: ");
        for(int i=0;i<10;i++){
            list.add(inpt.nextInt());
        }
        removeDuplicate(list);
    }
    public static void removeDuplicate(ArrayList<Integer> list){
        ArrayList<Integer> distinctInt=new ArrayList<>();
        distinctInt.add(0);
        for(int i=0;i<list.size();i++){
            boolean distinct=true;
            for(int j=0; j<distinctInt.size();j++){
                if(list.get(i)==distinctInt.get(j)){
                    distinct=false;
                }
            }
            if(distinct){
                distinctInt.add(list.get(i));
            }
        }
        System.out.println("Distinct integers: ");
        for(int i=1;i<distinctInt.size();i++){
            System.out.print(distinctInt.get(i)+" ");
        }System.out.println();
    }
    

    
}
