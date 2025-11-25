

import java.util.Date;
import java.util.Scanner;

public class CheckingAccount {
    private int accNo;
    private String lastName;
    private String firstName;
    private double accBalance;
    private double monthlyFee;
    private double minBalance;
    private Date dateCreated;

    // No-arg constructor
    public CheckingAccount() {
        this.accNo = 0;
        this.lastName = "lastName";
        this.firstName = "firstName";
        this.accBalance = 0.0;
        this.monthlyFee = 0.0;
        this.minBalance = 10.0;
        this.dateCreated = new Date(); // Default today's date
    }

    // Constructor with specified attributes
    public CheckingAccount(int accNo, String lastName, String firstName, 
            double accBalance, double monthlyFee, double minBalance, Date dateCreated) {
        this.accNo = accNo;
        this.lastName = lastName;
        this.firstName = firstName;
        this.accBalance = accBalance;
        this.monthlyFee = monthlyFee;
        this.minBalance = minBalance;
        this.dateCreated = dateCreated;
    }

    // Accessor methods
    public int getAccNo() {
        return accNo;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public double getAccBalance() {
        return accBalance;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public double getMinBalance() {
        return minBalance;
    }

    public Date dateCreated() {
        return dateCreated;
    }

    // Mutator methods
    public void setAccNo(int accNo) {
        this.accNo = accNo;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setAccBalance(double accBalance) {
        this.accBalance = accBalance;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public void setMinBalance(double minBalance) {
        this.minBalance = minBalance;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }
    //Withdraw, +confirm if succesful ask again if not
    public void withdraw(double amount) {
        Scanner inpt=new Scanner(System.in);
        if (accBalance - amount < minBalance) {
            System.out.println("Withdrawal failed: Insufficient funds. Minimum balance requirement not met.");
            System.out.print("New withdrawal ammount: ");
            this.withdraw(inpt.nextDouble());
        } else {
            accBalance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: " + accBalance);
            
        }
    }

    // Deposit a specified amount to the account
    public void deposit(double amount) {
        accBalance += amount;
        System.out.println("Deposit successful. New balance: " + accBalance);
    }

    // Accoutn summary
    
    public String toString() {
        return "Account Summary:\n" +
               "Account Number: " + accNo + "\n" +
               "Name: " + firstName + " " + lastName + "\n" +
               "Balance: " + accBalance + "   Minimum Balance: " + minBalance + "\n" +
               "Monthly Fee: " + monthlyFee + "\n"  +
               "Date Created: " + dateCreated;
    }
}

 /*_______________________
|   CheckingAccount     |
|-----------------------|
- accNo: int          
- lastName: String    
- firstName: String   
- accBalance: double 
- monthlyFee: double 
- minBalance: double 
- dateCreated: Date  

CheckingAccount()     
CheckingAccount(accNo: int, lastName: String, firstName: String, accBalance: double,
    monthlyFee: double, minBalance: double, dateCreated: Date) 
+ getAccNo(): int      
+ getLastName(): String 
+ getFirstName(): String 
+ getAccBalance(): double 
+ getMonthlyFee(): double
+ getMinBalance(): double 
+ getDateCreated(): Date
+ setAccNo(accNo: int): void  
+ setLastName(lastName: String): void 
+ setFirstName(firstName: String): void 
+ setAccBalance(accBalance: double): void 
+ setMonthlyFee(monthlyFee: double): void 
+ setMinBalance(minBalance: double): void 
+ setDateCreated(dateCreated: Date): void 
+ withdraw(double): void 
+ deposit(double): void 
+ toString(): String   

*/