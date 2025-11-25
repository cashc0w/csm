
import java.util.Scanner;


public class Lab71data {

    public static void main(String[] args) {
        System.out.println("enter question #:");
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1:Q1();System.out.print("\nNext question? ");break;
            case 2:Q2();System.out.print("\nNext question? ");break;
            case 3:Q3();System.out.print("\nNext question? ");break;
            //case 4:Q4();System.out.print("\nNext question? ");break;
            
            default: run=false; System.out.println("Ending program.");break;
            }
        }
    }
    public static void Q1() {
        
        Scanner inpt = new Scanner(System.in);
        double monthlyPayment = 0;
        double totalPayment =0;
        boolean error=true;
        while (error){
            try{
            System.out.print("Enter annual interest rate (in percentage): ");
            double annualInterestRate = inpt.nextDouble();

            System.out.print("Enter number of years for the loan: ");
            int numberOfYears = inpt.nextInt();

            System.out.print("Enter loan amount: ");
            double loanAmount = inpt.nextDouble();

            // Create loan object with user input
            NewLoan loan = new NewLoan(annualInterestRate, numberOfYears, loanAmount);
            error=false;
            monthlyPayment = loan.getMonthlyPayment();
            totalPayment = loan.getTotalPayment();
            }
            catch(IllegalArgumentException ex){
                System.out.println(ex+" Start Over.");
            }}
        

        System.out.printf("Monthly payment: %.2f\n", monthlyPayment);
        System.out.printf("Total payment: %.2f\n", totalPayment);
    }


    
    public static void Q2() {
        Scanner inpt = new Scanner(System.in);
        TriangleWithException triangle= new TriangleWithException();
        boolean error= true;
        while(error){
            try{
                System.out.println("Enter three sides of the triangle:");
                double side1 = inpt.nextDouble();
                double side2 = inpt.nextDouble();
                double side3 = inpt.nextDouble();
                triangle = new TriangleWithException(side1, side2, side3);
                error=false;
            }
            catch(IllegalTriangleException ex){
                System.out.println("Illegal triangle"
                        + "\nSide1: "+ex.getSidel()
                        + "\nSide2: "+ex.getSide2()
                        + "\nSide3: "+ex.getSide3());
            }
        }
        System.out.println("Area of the triangle: " + triangle.getArea());
        System.out.println("Perimeter of the triangle: " + triangle.getPerimeter());
        
        
    }
    public static void Q3() {
        Scanner inpt=new Scanner(System.in);
        boolean error=true;
        //inpt.nextLine();
        while(error){
        try{
            System.out.println("Enter a Hex String");
            String s =inpt.nextLine().trim();
            System.out.println("Your string in decimal value is: "+hex2Dec(s));
            error=false;
        }
        catch(NumberFormatException ex){
            System.out.println("Illegal char, not a hex. Again");
        }}
        
        
    }
    public static int hex2Dec(String hex) {
        int decimalValue = 0;
        
        for(int i=0; i<hex.length();i++){
            char ch=hex.charAt(i);
            int dec;
            if(ch>='0' && ch<='9'){
            dec= ch-'0';
            }
            else if(ch>='A' && ch<='F'){
                dec= 10+(ch-'A');
            }
            else throw new NumberFormatException("Illegal char");
            decimalValue=(decimalValue*16)+dec;
        }
        return decimalValue;
    }
    /*public static int hexChar2Dec(char ch) {
    if(ch>=0 && ch<=9){
    return ch-'0';
    }
    else if(ch>='A' && ch<='F'){
    return 10+(ch-'A');
    }
    else throw new NumberFormatException("Illegal char");
    }*/
}
