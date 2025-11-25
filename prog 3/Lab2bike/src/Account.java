/**
 * Noah Pouliot 2332606
 */
public abstract class Account {
    int accountNumber;
    double balance;

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double ammount){
        this.balance+=ammount;
    }
    public void withdraw(double ammount){
        this.balance-=ammount;
    }
    abstract public void calculateInterest();
}
