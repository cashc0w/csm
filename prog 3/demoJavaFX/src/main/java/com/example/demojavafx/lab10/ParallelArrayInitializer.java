/**
 * noah pouliot 2332606
 */
package com.example.demojavafx.lab10;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.ForkJoinPool;
import java.util.Random;

public class ParallelArrayInitializer {
    public static void parallelAssignValues(double[] list) {
        ForkJoinPool pool = new ForkJoinPool();
        pool.invoke(new AssignValuesTask(list, 0, list.length)); // Start the task
    }

    // RecursiveAction to divide and assign values in parallel
    static class AssignValuesTask extends RecursiveAction {
        private static final int THRESHOLD = 10000;
        private final double[] list;
        private final int start, end;

        public AssignValuesTask(double[] list, int start, int end) {
            this.list = list;
            this.start = start;
            this.end = end;
        }

        @Override
        protected void compute() {
            if (end - start <= THRESHOLD) {
                // Directly assign values if the range is small enough
                Random random = new Random();
                for (int i = start; i < end; i++) {
                    list[i] = random.nextDouble();
                }
            } else {
                // Split the task into two subtasks if the range is not small enough
                int mid = (start + end) / 2;
                AssignValuesTask leftTask = new AssignValuesTask(list, start, mid);
                AssignValuesTask rightTask = new AssignValuesTask(list, mid, end);

                invokeAll(leftTask, rightTask); // Execute subtasks in parallel
            }
        }
    }

    // Sequential
    public static void sequentialAssignValues(double[] list) {
        Random random = new Random();
        for (int i = 0; i < list.length; i++) {
            list[i] = random.nextDouble();
        }
    }

    public static void main(String[] args) {
        int size = 9000000;
        double[] list = new double[size];

        // Test parallel method
        long startTime = System.currentTimeMillis();
        parallelAssignValues(list);
        long parallelTime = System.currentTimeMillis() - startTime;
        System.out.println("Parallel execution time: " + parallelTime + " ms");

        // Test sequential method
        list = new double[size]; // Reset the array
        startTime = System.currentTimeMillis();
        sequentialAssignValues(list);
        long sequentialTime = System.currentTimeMillis() - startTime;
        System.out.println("Sequential execution time: " + sequentialTime + " ms");
    }
}
//
//// The main class for creating and starting threads
//class ThreadsForAssigningArrays {
//    public static void main(String[] args) throws InterruptedException {
//        int[] list=new int[9000000];
//        ExecutorService executor = Executors.newCachedThreadPool();
//        long start=System.currentTimeMillis();
//        for(int i=0;i<9000000;i++){
//            executor.execute(new ArrayTask(list,i)); ;
//        }
//        executor.shutdown();
//        long end=System.currentTimeMillis();
//        long time=(end-start)/1000;
//        //long time=System.nanoTime()/1000000000;
//        System.out.println("List done."+time);
//    }
//    private static class ArrayTask implements Runnable {
//        private int[] array; private int index;
//        public ArrayTask(int[] array, int index) {
//            this.array = array;
//            this.index=index;
//        }
//        @Override
//        public void run() {
//            java.util.Random r = new java.util.Random();
//            array[index]=r.nextInt();
//            //System.out.println(Thread.currentThread().getName()+" Assingned: "+r.toString());
//        }
//    }
//}
//
