
import java.util.ArrayList;
import java.util.Scanner;


public class Lab62da {

    public static void main(String[] args) {
       System.out.println("enter question #:");
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1:Q1();Q1_2();System.out.print("\nNext question? ");break;
            case 2:Q2();System.out.print("\nNext question? ");break;
            case 3:Q3();System.out.print("\nNext question? ");break;
            case 4:Q4();System.out.print("\nNext question? ");break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void Q1() {
        Scanner inpt=new Scanner(System.in);
        //System.out.println("enter an equation:");
        boolean error=true;
        
        int result=0;
        
        do{
            try{
                System.out.println("Enter your equation (use +,-,*,/) Format: a + b");
                String equation=inpt.nextLine().trim();
                
                String sNum1=equation.substring(0, equation.indexOf(" ")).trim();
                int n1=Integer.parseInt(sNum1);
                //System.out.println(n1);
                String sNum2=equation.substring(equation.indexOf(" ",equation.indexOf(" ")+1)).trim();
                int n2=Integer.parseInt(sNum2);
                //System.out.println(n2);
                
                String opperand=equation.substring(equation.indexOf(" "), equation.indexOf(" ",equation.indexOf(" ")+1)).trim();
                //System.out.println(opperand);
                
                error=false;
                //
                switch(opperand){
                    case "+":
                        result = n1 + n2;
                        break;
                    case "-":
                        result = n1 - n2;
                        break;
                    case "*":
                        result = n1 * n2;
                        break;
                    case "/":
                        result = n1 / n2;
                        break;
                    default:
                        System.out.println("Invalid operation.");
                        return;
                }
            }
            catch(NumberFormatException ex){
                System.out.println("One of the numbers you enterd in your operation is not an integer. retry");
            }
            
        }while(error);
        System.out.println("answer: "+result);
    }
    public static void Q1_2() {
        Scanner inpt = new Scanner(System.in);
        int result = 0;
        boolean error=true;
        int operand1 = 0, operand2 = 0;

        
        System.out.print("What opperation would you like to do? (+, -, * or /): ");
        String operation = inpt.nextLine();

        while (error) {
            System.out.print("Enter the first operand: ");
            if (inpt.hasNextInt()) {
                operand1 = inpt.nextInt();
                error = false;
            } else {
                System.out.println("Invalid input. Please enter a numeric operand.");
                inpt.next(); // discard the invalid input
            }
        }

        error = true; // reset for the second operand

        while (error) {
            System.out.print("Enter the second operand: ");
            if (inpt.hasNextInt()) {
                operand2 = inpt.nextInt();
                error = false;
            } else {
                System.out.println("Invalid input. Please enter a numeric operand.");
                inpt.next(); // discard the invalid input
            }
        }

        switch (operation.trim()) {
            case "+":
                result = operand1 + operand2;
                break;
            case "-":
                result = operand1 - operand2;
                break;
            case "*":
                result = operand1 * operand2;
                break;
            case "/":
                result = operand1 / operand2;
                break;
            default:
                System.out.println("Invalid operation.");
                return;
        }

        System.out.println("Result: " + result);
    

    }
    public static void Q2() {
        Scanner inpt=new Scanner(System.in);
        String[] months={"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        int[] dom={31, 28 , 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        boolean error = true; 
        
        while (error) {
            try{
                System.out.print("Enter the month number: ");
                int index = inpt.nextInt()-1;
                System.out.println("You chose "+ months[index]+". Which has "+" "+dom[index]+" days");
                error = false; 
            }
            catch(ArrayIndexOutOfBoundsException ex){
                System.out.println("The number you entered is not a valid month (1-12). Again.");
            }
        }
    }
    public static void Q3() {
        Scanner inpt=new Scanner(System.in);
        String[] months={"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        int[] dom={31, 28 , 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        boolean error = true; 
        
        while (error) {
            try{
                int index=0;
                System.out.print("Enter the month number: ");
                while (error) {
                    try{
                        index = inpt.nextInt()-1;
                        error=false;
                        }
                    catch(Exception ex){
                        inpt.nextLine();
                        System.out.println("You did not enter an integer try again.");}
                }error=true;//reset for next exception
                
                System.out.println("You chose "+ months[index]+". Which has "+" "+dom[index]+" days");
                error = false; 
            }
            catch(ArrayIndexOutOfBoundsException ex){
                System.out.println("The number you entered is not a valid month (1-12). Again.");
            }
        }
    }
    public static void Q4() {
        Scanner inpt=new Scanner(System.in);
        boolean error = true; 
        ArrayList<Integer> list1=new ArrayList<>();
        ArrayList<Integer> list2=new ArrayList<>();
        while (error) {
            try{
                System.out.println("Enter 5 integers for list1: ");
                for(int i=0; i<5;i++){
                    list1.add(inpt.nextInt());
                }
                error=false;
                }
            catch(Exception ex){
                inpt.nextLine();
                System.out.println("One of your input is not an integer. Enter 5 integers:");}
        }
        error = true; //reset for second input
        while (error) {
            try{
                System.out.println("Enter 5 integers for list2: ");
                for(int i=0; i<5;i++){
                    list2.add(inpt.nextInt());
                }
                System.out.print("The combined list is: ");
                error=false;
                }
            catch(Exception ex){
                inpt.nextLine();
                System.out.println("One of your input is not an integer. Enter 5 integers:");}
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
}
