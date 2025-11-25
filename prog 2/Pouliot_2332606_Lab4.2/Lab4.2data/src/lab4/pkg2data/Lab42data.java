
package lab4.pkg2data;

import java.util.Scanner;

public class Lab42data {
    static Scanner inpt=new Scanner(System.in);
    
    public static void main(String[] args) {
        boolean loop=true;
        //menu
        System.out.println("Menu:\n"
                + "1- Table 2001\n"
                + "2- Table 2009\n"
                + "3- User input\n"
                + "4- Exit program");
        //infinite loop until user exit
        while(loop){
            System.out.print("Your choice form the menu: ");
            switch(inpt.nextInt()){
            case 1:choice1_2(2001);break;
            case 2:choice1_2(2009); break;
            case 3: choice3();break;
            default: loop=false; break;
        }
        }
        
    }
    public static void choice1_2(int year){
        Tax taxCalculator = new Tax(year);
        
        int minIncome = 50000;
        int maxIncome = 60000;
        int interval = 1000;

        
        for (int status = 0; status <= 3; status++) {
            taxCalculator.setFilingStatus(status);

            System.out.println("\nTax Table for " + getStatusString(status));
            
            System.out.println("Income\t\tTax");

            for (int income = minIncome; income <= maxIncome; income += interval) {
                taxCalculator.setTaxableIncome(income);
                double tax = taxCalculator.getTax();
                System.out.printf("$%,d\t\t$%,.2f\n", income, tax);
            }
        }
    }
    
    private static String getStatusString(int status) {
        switch (status) {
            case Tax.SINGLE_FILER:
                return "Single Filer";
            case Tax.MARRIED_JOINTLY_OR_QUALIFYING_WIDOW:
                return "Married Jointly or Qualifying Widow";
            case Tax.MARRIED_SEPARATELY:
                return "Married Separately";
            case Tax.HEAD_OF_HOUSEHOLD:
                return "Head of Household";
            default:
                return "Unknown";
        }
    }
    public static void choice3(){
        Tax taxCalculator;
        System.out.print("What is your income: $"); double taxableIncome=inpt.nextDouble();
        System.out.println("What is your category between the choices below:\n"
                + "1 - Single filer\n"
                + "2 - Maried filling jointly or Qualifying widow\n"
                + "3 - Maried filling separately\n"
                + "4 - Head of household");int category=inpt.nextInt()-1;
        System.out.print("Data from which Tax Year (2001 or 2009): ");
        int year = inpt.nextInt();
        taxCalculator = new Tax(category,year, taxableIncome);
        
        System.out.println("Taxable income is: "+taxCalculator.getTax());
        
    }
}

