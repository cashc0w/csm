
package lab11.pkg1da;

import java.io.*;
import java.util.*;

public class Lab111da {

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
                    /*case 4: try{Q4();}
                    catch(IOException ex){System.out.println("Error accessing the file");}
                    finally{System.out.println("\nNext question? ");menu();}break;
                    case 5: try{Q5();}
                    catch(IOException ex){System.out.println("Error accessing the file. the file has not yet been created, try choice 1.");}
                    finally{System.out.println("\nNext question? ");menu();}break;*/
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void menu(){
        System.out.println("[1] Question 1\n[2] Question 2\n[3] Question 3\n"+/*[4] Question 4\n[5] Question 5\n*/ "[4+] End program");
    }
    
    public static void Q1() throws IOException{
        System.out.println("Testing stack class");
        GenericStack<String> list=new GenericStack<>();
        list.push("Lamborghini"); list.push("Porsche");
        System.out.println("Stack at start of manipulations: "+list.toString());
        System.out.println("1) Peeking: "+list.peek());
        System.out.println("2) Searching Lamborghini: "+list.search("Lamborghini"));
        System.out.println("3) Pushing Austin Martin: ");list.push("Austin Martin");
        System.out.println("4) Peeking and searching Austin Martin: "+list.peek()+", "+list.search("Austin Martin"));
        System.out.println("5) Popping, then searching Austin Martin: "+list.pop()+", "+list.search("Austin Martin"));
        System.out.println("6) Is it empty?: "+list.isEmpty());
        System.out.println("Stack after manipulations: "+list.toString());
        
        System.out.println("Testing queue class");
        GenericQueue<String> list2=new GenericQueue<>();
        list2.enqueue("Orange");list2.enqueue("Raspberry");list2.enqueue("Strawberry");list2.enqueue("Lemon");list2.enqueue("Cherry");
        System.out.println("Queue at start of manipulations: "+list2.toString());
        System.out.println("1) Queue is of size: "+list2.getSize());        
        System.out.println("2) Dequeueing: "+list2.dequeue());
        System.out.println("3) Dequeueing: "+list2.dequeue());
        System.out.println("4) Queue is of size: "+list2.getSize());
        System.out.println("Queue at end of manipulations: "+list2.toString());
    }
    public static void Q2() throws IOException{
        Scanner inpt=new Scanner(System.in);
        ArrayList<String> sportscar= new ArrayList<>();
        sportscar.add("Koesnigsess Agera RS");sportscar.add("Koesnigsess Regera");sportscar.add("Mitsubishi EVO 8");
        sportscar.add("Auston Martin DB11");sportscar.add("Pagani Huayra");sportscar.add("Porsche Carrera RSR");
        System.out.println("Adding Lamborghini Urus at index 3... "); sportscar.add(3,"Lamborghini Urus");
        System.out.println("\tCurrent arrayList: "+sportscar);
        
        System.out.println("Copying everything to new linked list...");
        LinkedList<String> linkedCar=new LinkedList<>();
        for(int i=0;i<sportscar.size();i++)
            linkedCar.add(sportscar.get(i));
        System.out.println("Removing index 3 from list: "+linkedCar.remove(3));
        System.out.println("Adding Porsche 911 to index 3...");linkedCar.add(3,"Porsche 911");
        System.out.println("reading list forward..");
        {
            Iterator list=linkedCar.iterator();
            while(list.hasNext())
                System.out.println("\t"+(String)list.next());
        }
        System.out.println("reading list backwards..");
        {
            Iterator list=linkedCar.descendingIterator();
            while(list.hasNext())
                System.out.println("\t"+(String)list.next());
        }
        
        
    }
    public static void Q3() throws IOException{
        
        System.out.println("Testing queue class");
        
        System.out.println("1) Queue using Comparable:");
        {
            PriorityQueue<String> queue=new PriorityQueue<>();
            queue.offer("mayo");
            queue.offer("ketchup");
            queue.offer("mustard");
            queue.offer("relish");
            while(queue.size()>0)
                System.out.println("\t"+queue.remove());
        }
        System.out.println("2) Queue using Comparator:");
        {
            PriorityQueue<String> queue=new PriorityQueue<>(4,Collections.reverseOrder());
            queue.offer("mayo");
            queue.offer("ketchup");
            queue.offer("mustard");
            queue.offer("relish");
            while(queue.size()>0)
                System.out.println("\t"+queue.remove());
        }
    }
    
}





