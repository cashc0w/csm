
import java.util.ArrayList;
import java.util.Scanner;


public class Lab6_1 {
    
    public static void main(String[] args) {
        System.out.println("enter question #:");
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1:Q1();System.out.print("\nNext question? ");break;
            case 2:Q2();System.out.print("\nNext question? ");break;
            case 3:Q3();System.out.print("\nNext question? ");break;
            case 4:Q4();System.out.print("\nNext question? ");break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    
    public static void Q1() {
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int n=inpt.nextInt();
        //Generate random matrix of size n
        int[][] matrix=new int[n][n];
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                matrix[i][j]=(int)(Math.random()*2);
            }
        }
        //Print mtrix
        System.out.println("The random array is ");
        for (int[] row : matrix) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
        ArrayList<Integer> bigRows=new ArrayList<>();
        ArrayList<Integer> bigColumns=new ArrayList<>();
        
        //Count max rows
        int maxCount=0;
        for(int i=0; i<matrix.length; i++){
            int count=0;
            for(int j=0; j<matrix[i].length; j++){
                count += matrix[i][j];
            }
            if (maxCount<count){
                //System.out.println("if reached row" +i+" : count is "+count+" maxCount is "+maxCount);
                bigRows.clear();
                bigRows.add(i);
                maxCount=count;
            }
            else if(maxCount==count){
                //System.out.println("else reached row" +i+" : count is "+count+" maxCount is "+maxCount);
                bigRows.add(i);
            }
        }
        System.out.println("The largest row index: "+bigRows);
        
        //Count max Columns
        maxCount=0;
        for(int i=0; i<matrix.length; i++){
            int count=0;
            for(int j=0; j<matrix[i].length; j++){
                count += matrix[j][i];
            }
            if (maxCount<count){
                //System.out.println("if reached column" +i+" : count is "+count+" maxCount is "+maxCount);
                bigColumns.clear();
                bigColumns.add(i);
                maxCount=count;
            }
            else if(maxCount==count){
                //System.out.println("else reached column" +i+" : count is "+count+" maxCount is "+maxCount);
                bigColumns.add(i);
            }
        }
        System.out.println("The largest column index: "+bigColumns);
    }
    public static void Q2() {
        Scanner inpt=new Scanner(System.in);
        System.out.println("Enter 5 integers: ");
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0; i<5;i++){
            list.add(inpt.nextInt());
        }        
        System.out.print("Your list sorted: ");   sort(list);
        
    }
    public static void sort(ArrayList<Integer> list) {
        int memory;
        boolean swapping=true;
        //bubble sort
        while(swapping){
            for(int i=0;i<5;i++){
                //ending sorting if no swap is made
                swapping=false;
                for(int j=i+1; j<5;j++){
                    if(list.get(i)>list.get(j)){
                        memory=list.get(i);
                        list.set(i, list.get(j));
                        list.set(j, memory);
                        swapping=true;
                    }

                }
            }
        }
        for(int num:list){
            System.out.print(num+" ");
        }
    }
    public static void Q3() {
        Scanner inpt=new Scanner(System.in);
        System.out.println("Enter 5 integers for list1: ");
        ArrayList<Integer> list1=new ArrayList<>();
        for(int i=0; i<5;i++){
            list1.add(inpt.nextInt());
        }
        System.out.println("Enter 5 integers for list2: ");
        ArrayList<Integer> list2=new ArrayList<>();
        for(int i=0; i<5;i++){
            list2.add(inpt.nextInt());
        }
        System.out.print("The combined list is: ");
        for(int num:union(list1,list2)){
            System.out.print(num+" ");
        }
    }
    public static ArrayList<Integer>  union(ArrayList<Integer> list1,ArrayList<Integer> list2) {
        ArrayList<Integer> finalList=new ArrayList<>();
        //add both list to finalList
        for(int i=0;i<list1.size();i++){
            finalList.add(list1.get(i));
        }
        for(int i=0;i<list2.size();i++){
            finalList.add(list2.get(i));
        }
        return finalList;
    }
    public static void Q4() {
        Scanner inpt=new Scanner(System.in);
        //inpt.nextLine();
        System.out.println("Enter a word");
        String s =inpt.nextLine();
        ArrayList<Character> ch=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            ch.add(s.charAt(i));
        }
        for(char letter:ch){
            System.out.print(letter+" ");
        }
        //System.out.print(ch.toString());
    }
}
