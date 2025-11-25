/**
 * noah pouliot 2332606
 */
package com.example.demojavafx.lab9;

import javafx.concurrent.Task;

// The task class for printing numbers
class NumberTask implements Runnable {
    private int start, end;
    public NumberTask(int start, int end) {
        this.start = start;
        this.end = end;
    }
    @Override
    public void run() {
        int print=start;
        while(print<=end) {
            System.out.println(Thread.currentThread().getName()+" "+print++ +" ");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        //System.out.print(Thread.currentThread().getName());
    }
}
// The main class for creating and starting threads
class ThreadsForPrintingNumbers {
    public static void main(String[] args) {
        NumberTask task10=new NumberTask(1,10);
        NumberTask task20=new NumberTask(11,20);
        Thread thread1=new Thread(task10);
        Thread thread2=new Thread(task20);
        thread1.start();thread2.start();
        //Todo: Start thread 1
        //Todo: Start thread 2
    }
}