
package lab11.pkg2da;

import java.io.*;
import java.util.*;

public class Lab112da {

     public static void main(String[] args) {
        System.out.println("enter question #:");menu();
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1: try{Q1();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.println("\nNext question? ");menu();}break;
            case 2: try{Q2();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.println("\nNext question? ");menu();}break;
            case 3: try{Q3();}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}
                    finally{System.out.println("\nNext question? ");menu();}break;
                    case 4: try{Q4();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.println("\nNext question? ");menu();}break;/*
                    case 5: try{Q5();}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}
                    finally{System.out.println("\nNext question? ");menu();}break;*/
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void menu(){
        System.out.println("[1] Question 1\n[2] Question 2\n[3] Question 3\n[4] Question 4\\n"+/*[5] Question 5\n*/ "[5+] End program");
    }
    
    public static void Q1() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("Use recursive method (1) or for-loop (2):");
        switch(inpt.nextInt()){
            case 1: Q1recursive();break;
            case 2: Q1loop();break;
            default:System.out.println("Invalid input");break;
        }
    }
    public static void Q1loop() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("Find an index in sequence (1) or write the sequence of specific length (2):");
        switch(inpt.nextInt()){
            case 1: {
                System.out.println("enter the index you desire");
                int loop=inpt.nextInt();
                ArrayList<Integer> fibo=new ArrayList<>();
                
                //setting first 3 numbers to start the pattern
                int base1=0;fibo.add(base1);
                int base2=1;fibo.add(base2);
                int base3=2;fibo.add(base3);
                
                for(int i=0;i<(loop-3);i++){
                    int newBase=base1+base2+base3;
                    fibo.add(newBase);
                    //changing the elements to sum up next turn
                    base1=base2;base2=base3;base3=newBase;
                }
                System.out.println(fibo);
            }
            break;
            case 2:{
                System.out.println("enter how many outputs you desire");
                int loop=inpt.nextInt();
                ArrayList<Integer> fibo=new ArrayList<>();
                
                //setting first 3 numbers to start the pattern
                int base1=0;fibo.add(base1);
                int base2=1;fibo.add(base2);
                int base3=2;fibo.add(base3);
                
                for(int i=0;i<(loop-3);i++){
                    int newBase=base1+base2+base3;
                    fibo.add(newBase);
                    //changing the elements to sum up next turn
                    base1=base2;base2=base3;base3=newBase;
                }
                System.out.println(fibo);
            }
            break;
            default:System.out.println("Invalid input");break;
        }
        
    }
    public static void Q1recursive() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("Find an index in sequence (1) or write the sequence of specific length (2):");
        switch(inpt.nextInt()){
            case 1: {
                System.out.println("enter the index you desire");
                
                int loop=inpt.nextInt();
                System.out.println(fibo(loop));
            }
            break;
            case 2:{
                System.out.println("enter how many outputs you desire ");
                int loop=inpt.nextInt();
                if(loop<3)loop=3;
                
                ArrayList<Integer> fibo=new ArrayList<>();
                
                for(int i=1; i<=(loop); i++){
                    fibo.add(fibo(i));
                }
                System.out.println(fibo);
            }
            break;
            default:System.out.println("Invalid input");break;
        }
    }
    public static int fibo(int index) throws IOException{
        int num=-1;
        if(index<=3){
            switch(index){
                case 1: num= 0; break;
                case 2: num= 1; break;
                case 3: num= 2; break;
            }
        }
        else{
            num=fibo(index-1)+fibo(index-2)+fibo(index-3);
        }
        return num;
    }
    public static void Q2() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("Use recursive method (1) or for-loop (2):");
        switch(inpt.nextInt()){
            case 1: Q2recursive();break;
            case 2: Q2loop();break;
            default:System.out.println("Invalid input");break;
        }
    }
    public static void Q2loop() throws IOException{
        System.out.println("enter string to reverse: ");
        Scanner inpt=new Scanner(System.in);
        String s=inpt.nextLine(), revS="";
        for(int i=1;i<=s.length();i++){
            revS+=""+s.charAt(s.length()-i);
        }
        
        System.out.println("Your string revese is "+revS);
    }
    public static void Q2recursive() throws IOException{
        System.out.println("enter string to reverse: ");
        Scanner inpt=new Scanner(System.in);
        String s=inpt.nextLine();
        System.out.println("Your string revese is "+rever(s));
    }
    public static String rever(String s) throws IOException{
        String revS="";
        if(s.length()==1){
            revS=s;
        }
        else{
            revS=s.charAt(s.length()-1)+rever(s.substring(0,s.length()-1));
        }
        return revS;
    }
    
    
    public static void Q3() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("Use recursive method (1) or for-loop (2):");
        switch(inpt.nextInt()){
            case 1: Q3recursive();break;
            case 2: Q3loop();break;
            default:System.out.println("Invalid input");break;
        }
    }
    public static void Q3loop() throws IOException{
        System.out.println("enter string: ");
        Scanner inpt=new Scanner(System.in);
        String s=inpt.nextLine().trim().toLowerCase();
        
        System.out.println("enter char to count: ");
        char c=inpt.next().trim().toLowerCase().charAt(0);
        
        int count=0;
        for(int i=0;i<s.length();i++)
            count+=(s.charAt(i)==c)?1:0;
        
        System.out.println("The instance count of this char in your string is "+count);
    }
    public static void Q3recursive() throws IOException{
        System.out.println("enter string: ");
        Scanner inpt=new Scanner(System.in);
        String s=inpt.nextLine();
        
        System.out.println("enter char to count: ");
        char c=inpt.next().trim().charAt(0);
        
        System.out.println("The instance count of this char in your string is "+count(s,c));
    }
    public static int count(String s, char c) throws IOException{
        int count=-1;
        if(s.length()<=0) 
            count=0;
        else
            count=count(s.substring(1),c)+((s.charAt(0)==c) ?1:0);
        
        return count;
    }
    public static void Q4() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("Use recursive method (1) or for-loop (2):");
        switch(inpt.nextInt()){
            case 1: Q4recursive();break;
            case 2: Q4loop();break;
            default:System.out.println("Invalid input");break;
        }
    }
    public static void Q4loop() throws IOException{
        System.out.println("enter integer: ");
        Scanner inpt=new Scanner(System.in);
        long n=inpt.nextLong();
        int sum=0;
        while(n/10!=0){
            sum+=n%10;
            n/=10;
        }
        sum+=n%10;
        System.out.println("The sum of every digit in this num is "+sum);
    }
    public static void Q4recursive() throws IOException{
        System.out.println("enter integer: ");
        Scanner inpt=new Scanner(System.in);
        long n=inpt.nextLong();
        
        System.out.println("The sum of every digit in this num is "+sumDigit(n));
    }
    public static int sumDigit(long n) throws IOException{
        int sum;
        if(n/10==0) 
            sum=(int)n;
        else
            sum=(int)(n%10) + sumDigit(n/10);
        
        return sum;
    }
}
