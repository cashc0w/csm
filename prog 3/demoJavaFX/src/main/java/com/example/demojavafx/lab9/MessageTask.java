/**
 * noah pouliot 2332606
 */
package com.example.demojavafx.lab9;

// The task class for printing numbers
class MessageTask implements Runnable {
    private String message;
    public MessageTask(String message) {
        this.message = message;
    }
    @Override
    public void run() {
        for (int i=0;i<3;i++){
            System.out.print(message +" ");
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        //System.out.print(Thread.currentThread().getName());
    }
}
// The main class for creating and starting threads
class ThreadsForPrintingHiBye {
    public static void main(String[] args) {
        MessageTask taskHi=new MessageTask("Hi");
        MessageTask taskBye=new MessageTask("Bye");
        Thread thread1=new Thread(taskHi);
        Thread thread2=new Thread(taskBye);
        thread1.start();thread2.start();
        //Todo: Start thread 1
        //Todo: Start thread 2
    }
}