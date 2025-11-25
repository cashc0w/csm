/**
 * Noah Pouliot 2332606
 */
public class BankSystem {
    public static void main(String[] args) {
        Account[] accounts = new Account[4];
        accounts[0] = new CheckingAccount (11, 1000);
        accounts[1] = new CheckingAccount (12, 2000);
        accounts[2] = new SavingAccount(13, 3000);
        accounts[3] = new SavingAccount(14, 4000);

        for (Account account:accounts){
            System.out.println("Account Number: "+account.accountNumber+"\tBalance: "+account.balance);
        }
        System.out.println("\nAfter interest...");
        for (Account account:accounts){
            account.calculateInterest();
            System.out.println("Account Number: "+account.accountNumber+"\tBalance: "+account.balance);
        }
    }
}
