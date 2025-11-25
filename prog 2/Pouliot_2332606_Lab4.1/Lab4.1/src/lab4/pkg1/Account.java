
package lab4.pkg1;
import java.util.Date;
public class Account {
    private int id;
    private double balance;
    private double annualInterestRate;
    private Date dateCreated;
    
    public Account(){
        dateCreated=new Date();
        id=0; balance=0; annualInterestRate=0;
        dateCreated.setTime((long)(System.currentTimeMillis()));
    }
    public Account(int i, double b){
        dateCreated=new Date();
        id=i; balance=b; annualInterestRate=4.5;
        long time=(long)(System.currentTimeMillis());
        dateCreated.setTime(time);
    }
    //Mutators
    public void setId(int i){
        id=i;}
    public void setBalance(double b){
        balance=b;}
    public void setAnnualInterestRate(double a){
        annualInterestRate=a;}
    
    //Accessors
    public int getId(){
        return id;}
    public double getBalance(){
        return balance;}
    public double getAnnualInterestRate(){
        return annualInterestRate;}
    public String getDateCreated(){
        return dateCreated.toString();}
    
    //Getting the monthly interest ammount 
    public double getMonthlyInterestRate(){
        return annualInterestRate/12;}
    public double getMonthlyInterest(){
        return (getMonthlyInterestRate()/100)*balance;}
    
    //Making changes to the balance
    public void withdraw(double w){
        balance-=w;
    }
    public void deposit(double d){
        balance+=d;
    }
}
