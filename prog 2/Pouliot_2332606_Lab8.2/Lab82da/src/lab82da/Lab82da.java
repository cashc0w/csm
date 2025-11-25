
package lab82da;
import java.util.*;
import java.io.*;

public class Lab82da {

    public static void main(String[] args) {
        System.out.println("enter question #:");menu();
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1: try{Q1();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.print("\nNext question? ");menu();}break;
            case 2: try{Q2();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.print("\nNext question? ");menu();}break;
            case 3: try{Q3();}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}
                    finally{System.out.print("\nNext question? ");menu();}break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void menu(){
        System.out.println("[1] Question 1\n[2] Question 2\n[3] Question 3\n[4+] End program");
    }
    public static void Q1() throws IOException{
        Scanner inpt=new Scanner(System.in);
        System.out.println("enter 2 interger to build a fraction: ");
        boolean errorless;
        do{
            errorless=true;
            try{
                Fraction fraction= new Fraction(inpt.nextInt(), inpt.nextInt());
                System.out.println("Your fraction is "+fraction.getFraction());
            }   catch(NullDenominatorException ex){
            System.out.println(ex+". Try again");
                errorless=false;
            }
        }while(!errorless);
               
        
    }
    public static void Q2() throws IOException{
        File file=new File("names.txt");
        Scanner inpt=new Scanner(System.in);
        
        System.out.println("[1]New file with 10 pregenerated names (John,Noah,Justin,Benjamin,Kian,Viktor,Mohammed,Charles,Adam,Istiaque)"
                + "\n[2]New file with user input"
                + "\n[3 or more]File from past runs"
                + "\nYour choice?");
        switch(inpt.nextInt()){
            case 1: 
                PrintWriter printer=new PrintWriter(file);
                printer.println("John\nNoah\nJustin\nBenjamin\nKian\nViktor\nMohammed\nCharles\nAdam\nIstiaque");
                printer.close();break;
            case 2: 
                System.out.println("Input your names:");
                PrintWriter printer2=new PrintWriter(file);
                while(inpt.hasNext()){
                    printer2.println(inpt.next());
                }printer2.close();break;
            default: break;
        }
        removeFile();
        
    }
    public static void removeFile() throws IOException {
        File file=new File("names.txt");
        File newFile=new File("newName.txt");
        
        PrintWriter printer=new PrintWriter(newFile);
        
        //getting name to remove
        System.out.println("which name would you like to remove(caps don't matter):");        
        Scanner inpt=new Scanner(System.in);
        String name=inpt.nextLine().trim().toLowerCase();
        
        Scanner reader=new Scanner(file);
        while(reader.hasNext()){
            String read=reader.nextLine().trim().toLowerCase();//read all names in file
            if(!read.equals(name)){
                printer.println(read);//print name on new file if it isn't the user name
            }
        }printer.close();
        
        Scanner reader2=new Scanner(newFile);//output new file content
        System.out.println("Content of new file:-> Updating to names.txt");
        PrintWriter printer2=new PrintWriter(file);//printer on orignal file
        
        while(reader2.hasNext()){
            String nameCopy=reader2.nextLine().trim();
            printer2.println(nameCopy);//also copy to original file
            System.out.print(nameCopy+" ");
        }printer2.close();
    }
    
    
    public static void Q3() throws IOException{
        File file=new File("Q3.txt");
        Scanner inpt=new Scanner(System.in);
        
        System.out.println("[1]New file with 10 pregenerated names (John,Noah,Justin,Benjamin,Kian,Viktor,Mohammed,Charles,Adam,Istiaque)"
                + "\n[2]New file with user input"
                + "\n[3 or more]File from past runs"
                + "\nYour choice?");
        switch(inpt.nextInt()){
            case 1: 
                PrintWriter printer=new PrintWriter(file);
                printer.println("John\nNoah\nJustin\nBenjamin\nKian\nViktor\nMohammed\nCharles\nAdam\nIstiaque");
                printer.close();break;
            case 2: 
                System.out.println("Input your names:");
                PrintWriter printer2=new PrintWriter(file);
                while(inpt.hasNext()){
                    printer2.println(inpt.next());
                }printer2.close();break;
            default: break;
        }
        replace();
        
    }
    public static void replace() throws IOException {
        File file=new File("Q3.txt");     
        
        
        //getting name to remove
        Scanner inpt=new Scanner(System.in);
        System.out.println("which name would you like to replace(caps don't matter):");
        String name=inpt.nextLine().trim().toLowerCase();
        
        System.out.println("which name would you like to replace with?(caps don't matter):");
        String swap=inpt.nextLine().trim().toLowerCase();
        
        StringBuilder sb=new StringBuilder();
        Scanner reader=new Scanner(file);
        while(reader.hasNext()){
            String read=reader.nextLine().trim().toLowerCase();//read all names in file
            if(read.equalsIgnoreCase(name)){
                sb.append(swap+"\n");
            }else{
                sb.append(read+"\n");
            }
            
        }
        //System.out.println("sb strign: "+sb.toString());
        
        PrintWriter printer=new PrintWriter(file);//printer on orignal file
        printer.print(sb);printer.close();
        
        System.out.println("Content of new file:-> Updating to Q3.txt(original file)");
        
        Scanner reader2=new Scanner(file);
        while(reader2.hasNext()){
            System.out.print(reader2.nextLine().trim()+" ");
        }
        }
}









class NullDenominatorException extends Exception {
    public NullDenominatorException() {
        super("Denominator cannot be zero or null.");
    }
}


class Fraction {
    private int numerator;
    private int denominator;
    private String fraction;

    public Fraction(int numerator, int denominator) throws NullDenominatorException {
        if (denominator == 0) {
            throw new NullDenominatorException();
        }
        this.numerator = numerator;
        this.denominator = denominator;
        this.fraction =this.numerator+"/"+this.denominator;
    }

    public String getFraction() {
        return fraction;
    }
}
