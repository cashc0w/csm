/**
 * noah pouliot 2332606
 */
package com.example.demojavafx.lab10;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.ForkJoinPool;

public class MatrixAddition {

    //matrix addition in parallel
    public static double[][] parallelAddMatrix(double[][] a, double[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];

        ForkJoinPool pool = new ForkJoinPool(); // Create ForkJoinPool
        pool.invoke(new AddMatrixTask(a, b, result, 0, rows)); // Start the task
        return result;
    }

    // RecursiveAction to divide and add rows in parallel
    static class AddMatrixTask extends RecursiveAction {
        private static final int THRESHOLD = 100;
        private final double[][] a, b, result;
        private final int startRow, endRow;

        public AddMatrixTask(double[][] a, double[][] b, double[][] result, int startRow, int endRow) {
            this.a = a;
            this.b = b;
            this.result = result;
            this.startRow = startRow;
            this.endRow = endRow;
        }

        @Override
        protected void compute() {
            if (endRow - startRow <= THRESHOLD) {
                // Add rows sequentially if range is below the threshold
                for (int i = startRow; i < endRow; i++) {
                    for (int j = 0; j < a[0].length; j++) {
                        result[i][j] = a[i][j] + b[i][j];
                    }
                }
            } else {
                // Split the task into two subtasks
                int mid = (startRow + endRow) / 2;
                AddMatrixTask upperTask = new AddMatrixTask(a, b, result, startRow, mid);
                AddMatrixTask lowerTask = new AddMatrixTask(a, b, result, mid, endRow);

                invokeAll(upperTask, lowerTask); // Execute subtasks in parallel
            }
        }
    }

    // Sequential matrix addition method
    public static double[][] sequentialAddMatrix(double[][] a, double[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int size = 2000;
        double[][] matrixA = new double[size][size];
        double[][] matrixB = new double[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrixA[i][j] = Math.random();
                matrixB[i][j] = Math.random();
            }
        }

        //parallel
        long startTime = System.currentTimeMillis();
        double[][] parallelResult = parallelAddMatrix(matrixA, matrixB);
        long parallelTime = System.currentTimeMillis() - startTime;
        System.out.println("Parallel execution time: " + parallelTime + " ms");

        //sequential
        startTime = System.currentTimeMillis();
        double[][] sequentialResult = sequentialAddMatrix(matrixA, matrixB);
        long sequentialTime = System.currentTimeMillis() - startTime;
        System.out.println("Sequential execution time: " + sequentialTime + " ms");

        // Validate same sum
        boolean isCorrect = true;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (parallelResult[i][j] != sequentialResult[i][j]) {
                    isCorrect = false;
                    break;
                }
            }
        }
        System.out.println("Results are " + (isCorrect ? "correct" : "incorrect"));
    }
}
