package lab4.pkg1;

import java.util.Scanner;

public class Lab41 {

    public static void main(String[] args) {
        ATM atm=new ATM();
        
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter an id: ");
            atm.id = scanner.nextInt();

            // Check if the id is valid
            if (atm.id < 0 || atm.id >= 10 ) {
                System.out.println("Invalid id. Please enter a correct id.");
                continue;
            }

            // Display main menu
            System.out.println("\nMain menu:");
            System.out.println("1: View current balance");
            System.out.println("2: Withdraw money");
            System.out.println("3: Deposit money");
            System.out.println("4: Exit");

            for(;;){
            System.out.print("Enter a choice: ");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    atm.balance();
                    break;
                case 2:
                    atm.withdraw();
                    break;
                case 3:
                    atm.deposit();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
            
            // Exit if the user chooses to exit
            if (choice == 4) {
                break;
            }
            }
        }
    }
}
/*Use the Account class created in Programming Exer- cise 9.7 to simulate an ATM machine.
Create 10 accounts in an array with id 0, 1,..., 9, and an initial balance of $100. The system
prompts the user to enter an id. If the id is entered incorrectly, ask the user to enter a 
correct id. Once an id is accepted, the main menu is displayed as shown in the sample run. 
You can enter choice 1 for viewing the current balance, 2 for withdrawing money, 3 for 
depositing money, and 4 for exiting the main menu. Once you exit, the system will prompt 
for an id again. Thus, once the system starts, it will not stop.*/