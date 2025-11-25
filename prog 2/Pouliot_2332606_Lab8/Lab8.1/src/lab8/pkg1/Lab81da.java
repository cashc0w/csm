
package lab8.pkg1;
import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;
public class Lab81da {

    public static void main(String[] args) {
        System.out.println("enter question #:");
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1: try{Q1();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.print("\nNext question? ");}break;
            case 2: try{Q2();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.print("\nNext question? ");}break;
            case 3: try{Q3();}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}
                    finally{System.out.print("\nNext question? ");}break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void Q1() throws IOException{
        Scanner inpt=new Scanner(System.in);
        
        boolean errorless=true;
        do{//first binary
            errorless=true;
            try{
            System.out.println("enter a binary string: "); 
            String binS1=inpt.nextLine().trim();
            System.out.println("the integer corresponding is: "+bin2dec(binS1));
            
            }
            catch(BinaryFormatException ex){
                errorless=false;
                System.out.println(ex+". Try again");
            }
        }while(!errorless);
        
        do{//Second binary:without restarting all over if error
            errorless=true;
            try{
            
            System.out.println("enter a 2nd binary string: ");
            String binS2=inpt.nextLine().trim();
            System.out.println("the integer corresponding is: "+bin2dec(binS2));
            }
            catch(BinaryFormatException ex){
                errorless=false;
                System.out.println(ex+". Try again");
            }
        }while(!errorless);
        
    }
    
    public static int bin2dec(String binString) throws BinaryFormatException{
        int value=0;
        
        for(int i=0; i<binString.length();i++){
            char ch=binString.charAt(i);
            if(ch=='0'||ch=='1'){
                value = (2*value)+(ch-'0'); //conversion formula
            }else throw new BinaryFormatException();
        }
        return value;
    }
    
    public static void Q2() throws IOException{
        File file=new File("Q2.txt");
        File maxMin=new File("Q2Res.txt");
        if(maxMin.canRead()){
            PrintWriter clear=new PrintWriter(maxMin);
            clear.close();
        }
        PrintWriter printRandom=new PrintWriter(file);
        System.out.println("Generating randoms... ");
        for(int i=0;i<5;i++){
            printRandom.println((int)(Math.random()*10)+10);
        }
        //printRandom.flush();
        printRandom.close();
        readFile();
        
        FileWriter fileW=new FileWriter("Q2.txt",true);
        PrintWriter printRandom2=new PrintWriter(fileW);
        System.out.println("\nGenerating randoms... ");
        for(int i=0;i<5;i++){
            printRandom2.println((int)(Math.random()*10)+20);
        }
        printRandom2.close();
        readFile();
    }
    public static void readFile() throws IOException {
        File file1=new File("Q2.txt");
        int max=0, min=100;
        Scanner file=new Scanner(file1);
        System.out.print("Reading file: ");
        while(file.hasNext()){
            int value=file.nextInt();
            System.out.print(value+" ");
            if(value<min){
                min=value;
            }
            if(value>max){
                max=value;
            }
        }
        file.close();
        FileWriter fileW=new FileWriter("Q2Res.txt",true);
        PrintWriter printMaxMin=new PrintWriter(fileW);
        printMaxMin.println("Max: "+max);
        printMaxMin.println("Min: "+min);
        printMaxMin.close();
        System.out.print("\nMax is: "+max+" Min is: "+min);
        
    }
    public static void Q3() throws IOException{
        File file=new File("Q3.txt");
        //initialize these first o use += and ++
        int lines=0;
        int words=0;
        int characters=0;
        
        Scanner read=new Scanner(file);
        
        while (read.hasNextLine()) {
            String line = read.nextLine();
            lines++;
            characters += line.length();//spaces are counted, but not \n char
            System.out.println(characters);
            // Splitting the line into words based on whitespace
            String[] wordsArray = line.trim().split(" ");
            words += wordsArray.length;
        }
        

        System.out.println("Number of lines: " + lines);
        System.out.println("Number of words: " + words);
        System.out.println("Number of characters(wihtout \\n): " + characters);
        System.out.println("Number of characters(wiht \\n): " + (characters+lines-1));
        
    }
}
class BinaryFormatException extends Exception{
    BinaryFormatException(){
        super("Input is not a binary number");
    }
}