import java.util.*;
import java.io.*;

public class ClassWork {

    public static void main(String[] args) {
        System.out.println("enter question #:");menu();
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1: try{Q1();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.println("\nNext question? ");menu();}break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void menu(){
        System.out.println("[1] Question 1\n[2+] End program");
    }
    public static void Q1() throws IOException{
        Scanner inpt=new Scanner(System.in);
        
        File file=new File("names.txt");
        PrintWriter printer=new PrintWriter(file);
        printer.println("noah\nchristian\nkian\nraph\nnoah\nartem\ncharles\njustin\nbenjamin\nmohamed");
        printer.close();
        
        Scanner scan=new Scanner(file);
        ArrayList<String> words=new ArrayList<>();
        
        while(scan.hasNext()){
            words.add(scan.nextLine());
        }
        System.out.println("Unsorted words: "+words);
        
        Collections.sort(words, Collections.reverseOrder());
        System.out.println("Sorted words in descending:"+words);
        System.out.println("Printing in file...");
        FileWriter writer=new FileWriter("names.txt",true);
        for(int i=0;i<words.size();i++){
            if(i==0)
                writer.write("_________\n");
            writer.write(words.get(i)+"\n");    
        }writer.close();
    }
    
}
