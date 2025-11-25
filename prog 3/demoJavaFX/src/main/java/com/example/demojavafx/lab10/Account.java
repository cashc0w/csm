/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab10;

public  class Account {
    private int balance = 0;

    public int getBalance() {
        return balance;
    }

    public synchronized void  deposit(int amount) {
        int newBalance = balance + amount;

        // This delay is deliberately added to magnify the
        // data-corruption problem and make it easy to see.
        try {
            Thread.sleep(5);
        }
        catch (InterruptedException ex) {
        }

        balance = newBalance;
    }
}