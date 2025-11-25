/**
 * noah pouliot 2332606
 */
package com.example.demojavafx.lab9;

// The thread class for printing numbers
class NumberThread extends Thread {
    private int start, end;
    public NumberThread (int start, int end) {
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
public class ThreadsForPrintingNumbers2 {
    public static void main(String[] args) {
        Thread thread1=new NumberThread(1,10);
        Thread thread2=new NumberThread(11,20);
        thread1.start();
        thread2.start();
        System.out.println("program finished");
    }
}