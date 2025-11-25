/**
 * noah pouliot 2332606
 */
package com.example.demojavafx.lab10;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

public class ParallelSum {
    public static double parallelSum(double[] list) {
        ForkJoinPool pool = new ForkJoinPool(); // Create a ForkJoinPool
        return pool.invoke(new SumTask(list, 0, list.length)); // Start the task
    }

    // RecursiveTask to divide and calculate sum
    static class SumTask extends RecursiveTask<Double> {
        private static final int THRESHOLD = 100000; // Threshold for splitting
        private final double[] list;
        private final int start, end;

        public SumTask(double[] list, int start, int end) {
            this.list = list;
            this.start = start;
            this.end = end;
        }

        @Override
        protected Double compute() {
            if (end - start <= THRESHOLD) {
                // Compute the sum sequentially if range is below the threshold
                double sum = 0;
                for (int i = start; i < end; i++) {
                    sum += list[i];
                }
                return sum;
            } else {
                // Split the task into two subtasks
                int mid = (start + end) / 2;
                SumTask leftTask = new SumTask(list, start, mid);
                SumTask rightTask = new SumTask(list, mid, end);
                // Forking
                leftTask.fork();
                double rightResult = rightTask.compute(); // Compute one task directly
                double leftResult = leftTask.join(); // Join the result of the other task

                return leftResult + rightResult;
            }
        }
    }

    public static void main(String[] args) {
        int size = 9000000;
        double[] list = new double[size];
        for (int i = 0; i < list.length; i++) {
            list[i] = Math.random();
        }

        // parallel method
        long startTime = System.currentTimeMillis();
        double parallelResult = parallelSum(list);
        long parallelTime = System.currentTimeMillis() - startTime;
        System.out.println("Parallel sum: " + parallelResult);
        System.out.println("Parallel execution time: " + parallelTime + " ms");

        // sequential
        startTime = System.currentTimeMillis();
        double sequentialResult = 0;
        for (double value : list) {
            sequentialResult += value;
        }
        long sequentialTime = System.currentTimeMillis() - startTime;
        System.out.println("Sequential sum: " + sequentialResult);
        System.out.println("Sequential execution time: " + sequentialTime + " ms");
    }
}
