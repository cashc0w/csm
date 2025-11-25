/**
 * Noah Pouliot 2332606
 */
public class SavingAccount extends Account{
    public SavingAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void calculateInterest() {
        balance*=1.05;
    }
}
