/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab10;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadSummer {
    private static Integer sum=0;
    public static void main(String[] args) {
        ExecutorService executor = Executors.newCachedThreadPool();

        // Create and launch 100 threads
        for (int i = 0; i < 1000; i++) {
            executor.execute(new Sumer());
        }
        executor.shutdown();

        // Wait until all tasks are finished
        while (!executor.isTerminated()) {
        }

        System.out.println("What is Sum? " + sum);
    }
    public synchronized static void adder(){
        sum+=1;
    }
    // A thread for adding a penny to the account
    private static class Sumer implements Runnable {
        public void run() {
            adder();
        }
    }
}
