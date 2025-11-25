
import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;
public class Lab72da {

    public static void main(String[] args) {
        System.out.println("enter question #:");
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1:try{Q1();System.out.print("\nNext question? ");}
                    catch(IOException ex){System.out.println("Error accessing the file");}break;
            case 2:try{Q2();System.out.print("\nNext question? ");}
                    catch(IOException ex){System.out.println("Error accessing the file");}break;
            case 3:try{Q3();System.out.print("\nNext question? ");}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void Q1() throws IOException{
        File file=new File("Q1.txt");
        PrintWriter printRandom=new PrintWriter(file);
        for(int i=0;i<10;i++){
            printRandom.println((int)(Math.random()*100)+1);
        }
        //printRandom.flush();
        printRandom.close();
        System.out.println(readFile());
        
        
    }
    public static int readFile() throws IOException {
        File file1=new File("Q1.txt");
        int sum=0;
        Scanner file=new Scanner(file1);
        for(int i=0; i<10;i++){
            int value=file.nextInt();
            System.out.print(value+" ");
            sum+=value;
        }
        file.close();System.out.print("\nSum is: ");
        return sum;
    }
        
    public static void Q2() throws IOException{
        File file=new File("Q2.txt");
        PrintWriter printRandom=new PrintWriter(file);
        System.out.print("Random values printed to the file: ");
        
        for(int i=0;i<15;i++){
            if(i%5==0){
                System.out.println();
            }
            double rand=((int)(Math.random()*1000))/100.0+1;
            System.out.print(rand+" ");
            printRandom.println(rand);
        }
        printRandom.close();
        maxMin();
    }
    public static void maxMin() throws IOException {
        File file=new File("Q2.txt");
        double max=0, min=100;//impossible min and max values
        Scanner scFile=new Scanner(file);
        while(scFile.hasNext()){
            double value=scFile.nextDouble();
            if(value>max){
                max=value;
            }
            if(value<min){
                min=value;
            }

        }
        scFile.close();
        System.out.println("\nMax is: "+max);System.out.println("Min is: "+min);
        
    }
    public static void Q3() throws IOException{
        Scanner inpt = new Scanner(System.in);
        System.out.println("Do you want to start a new file with 10 animals (choice 1)or conitnue on "
                + "\nexisting file with maybe more than 10 animals(choice 2).(1 or 2)");int choice=inpt.nextInt();
        if(choice==1){
            print10Animal();animalCheck();
        }
        else if(choice==2){
            animalCheck();
        }else{System.out.println("wrong input");}
        
    }
    public static void print10Animal() throws IOException{
        File file=new File("Q3.txt");
        
        PrintWriter print=new PrintWriter(file);
        
        print.println("crow");print.println("lion");print.println("giraffe");print.println("cat");print.println("elephant");
        print.println("tiger");print.println("snake");print.println("frog");print.println("dog");print.println("whale");
        
        print.close();
        
    }
    public static void animalCheck() throws IOException{
        Scanner inpt = new Scanner(System.in);
        File file=new File("Q3.txt");
        Scanner scFile=new Scanner(file);
        ArrayList<String> animals=new ArrayList<>();
        while(scFile.hasNext()){
            animals.add(scFile.nextLine().trim());
        }
        scFile.close();
        System.out.println("Name an animal: ");
        String userAnimal=inpt.nextLine().trim().toLowerCase();
        if(animals.contains(userAnimal)){
            System.out.println("Your animal is part of the file.");
        }
        else{
            System.out.println("Your animal was not part of the file, it will be added.");
            animals.add(userAnimal);
        }
        if(animals.size()>10){
            PrintWriter print=new PrintWriter(file);
            for(String animal:animals){
                System.out.println(animal);
                print.println(animal);
            }print.close();
        }
    }
}
