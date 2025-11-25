import java.util.Date;
import java.util.Scanner;
public class Lab3_2data {

    public static void main(String[] args) {
        Scanner inpt = new Scanner(System.in);

        // Create an array to store CheckingAccount objects
        CheckingAccount[] checkingAccountArray = new CheckingAccount[2];

        // Loop to ask user to enter attributes for each account
        for (int i = 0; i < checkingAccountArray.length; i++) {
            System.out.println("Enter details for Checking Account " + (i + 1) + ":");
            System.out.print("Account Number: ");
            int accNo = inpt.nextInt();
            inpt.nextLine(); // Consume newline character
            System.out.print("Last Name: ");
            String lastName = inpt.nextLine();
            System.out.print("First Name: ");
            String firstName = inpt.nextLine();
            System.out.print("Account Balance: ");
            double accBalance = inpt.nextDouble();
            System.out.print("Monthly Fee: ");
            double monthlyFee = inpt.nextDouble();
            System.out.print("Minimum Balance: ");
            double minBalance = inpt.nextDouble();
            inpt.nextLine(); // Consume newline character
            if(i==0){
                checkingAccountArray[i] = new CheckingAccount();
                // Set attributes using user data
                checkingAccountArray[i].setAccNo(accNo);
                checkingAccountArray[i].setLastName(lastName);
                checkingAccountArray[i].setFirstName(firstName);
                checkingAccountArray[i].setAccBalance(accBalance);
                checkingAccountArray[i].setMonthlyFee(monthlyFee);
                checkingAccountArray[i].setMinBalance(minBalance);
            }
            else{
                System.out.print("Enter year month day of creation: ");
                Date dateCreated=new Date(inpt.nextInt()-1900, inpt.nextInt()-1, inpt.nextInt());
                //int year=inpt.nextInt(), month=inpt.nextInt(), day=inpt.nextInt();
                checkingAccountArray[i] = new CheckingAccount(accNo,lastName,firstName,accBalance,
                        monthlyFee,minBalance,dateCreated);
            }
        }

        // Display all objects in the array using their toString methods
        for (CheckingAccount account : checkingAccountArray) {
            System.out.println(account.toString());
            System.out.println();
        }
        System.out.print("We will use this last account to test deposit and witdrawal.\n"
                + "How much do you want to deposit to this account:"); 
        checkingAccountArray[1].deposit(inpt.nextDouble());
        System.out.println("How much do you want to withdraw to this account:"); 
        checkingAccountArray[1].withdraw(inpt.nextDouble());
    }
}

    