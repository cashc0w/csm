
package lab4.pkg1;
import java.util.Scanner;
public class ATM {
    Scanner scanner=new Scanner(System.in);
    private Account[] accounts = new Account[10];
    public int id;
    
    ATM(){
        // Create 10 accounts with id 0 to 9 and initial balance of $100
        for (int i = 0; i < 10; i++) {
            accounts[i] = new Account(i, 100);
        }
    }
    public void balance(){
        System.out.println("Current balance: $" + accounts[id].getBalance());
    }
    public void withdraw(){
        System.out.print("Enter the amount to withdraw: $");
        double withdrawAmount = scanner.nextDouble();
        accounts[id].withdraw(withdrawAmount);
        System.out.println("Withdrawal successful.");
    }
    public void deposit(){
        System.out.print("Enter the amount to deposit: $");
        double depositAmount = scanner.nextDouble();
        accounts[id].deposit(depositAmount);
        System.out.println("Deposit successful.");
    }
    
}
/* _______________________
|         ATM           

- accounts: Account[] 
- id: int             

ATM()                 
+ balance(): void       
+ withdraw(): void      
+ deposit(): void       

*/