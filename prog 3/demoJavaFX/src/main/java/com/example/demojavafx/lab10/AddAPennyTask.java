/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab10;

public class AddAPennyTask implements Runnable{
    public Account account=new Account();
    AddAPennyTask(Account account){
        this.account=account;
    }
    public void run() {
            account.deposit(1);
        }
}
