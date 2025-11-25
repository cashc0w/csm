/**
 * noah pouliot 2332606
 */
package com.example.demojavafx.lab9;

// The task class for printing numbers
class ArrayTask implements Runnable {
    private int[] array; private int start,end;
    public ArrayTask(int[] array, int start,int end) {
        this.array = array;
        this.start=start;
        this.end=end;
    }
    public int sum(){
        int sum=0;
        for(int i=start;i<end;i++)
            sum+=array[i];
        return sum;
    }
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+" Sum: "+sum());
    }
}
// The main class for creating and starting threads
class ThreadsForSummingArrays {
    public static void main(String[] args) throws InterruptedException {
        int[] big={2,4,6,8,10,12};
        ArrayTask task1=new ArrayTask(big, 0,big.length/2);
        ArrayTask task2=new ArrayTask(big, big.length/2, big.length);
        Thread thread1=new Thread(task1);
        Thread thread2=new Thread(task2);
        thread1.start();thread2.start();
        thread1.join();thread2.join();
        int sum=task1.sum()+task2.sum();
        System.out.println("Total sum: "+sum);
    }
}