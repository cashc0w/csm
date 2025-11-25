/**
 * Noah Pouliot 2332606
 */
public class CheckingAccount extends Account{
    public CheckingAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void calculateInterest() {
        balance*=1.02;
    }

}
