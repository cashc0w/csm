package lab1.pkg20;

public class Lab120 {

    public static void main(String[] args) {
        Q1();
        Q2();
        Q3();
        
    
    }
    public static void Q1(){
        String name = "Noah";
        int age= 17;
        double annualPay=150000;
        
        System.out.println("My name is "+name+", my age is "+age+" and I hope to make "+annualPay+"$ per year.");
    }
    public static void Q2(){
        String name = "Noah";
        int numStreet=117;
        String street = " rue de l'Âtre, Varennes, Quebec, J3X 2K3";
        String phoneNum = "438 764-8800";
        String major = "Computer science";
        
        System.out.println("My name is "+name+", \nmy address is "+numStreet+street+", \nmy phone number is "+phoneNum+"\nand I study in college in "+major);
    }
    public static void Q3(){
        System.out.println("  *");
        System.out.println(" ***");
        System.out.println("*****");
        System.out.println(" ***");
        System.out.println("  *");
    }
}
