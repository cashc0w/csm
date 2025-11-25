/**
 * noah pouliot 2332606
 */
package com.example.demojavafx.lab10;


// The main class for creating and starting threads
class ArrayTaskSequent {
    public static void main(String[] args) throws InterruptedException {
        int[] list=new int[9000000];
        long start=System.currentTimeMillis();
        for(int i=0;i<1000000;i++){
            Thread thread=new Thread(new ArrayTask(list,i));
            thread.start();
        }
        long end=System.currentTimeMillis();
        long time=(end-start)/1000;
        System.out.println("List done."+time);
    }
    private static class ArrayTask implements Runnable {
        private static int[] array; private static int index;
        public ArrayTask(int[] array, int index) {
            this.array = array;
            this.index=index;
        }
        public static synchronized void operator(){
            java.util.Random r = new java.util.Random();
            array[index]=r.nextInt();
        }
        @Override
        public void run() {
            operator();
            //System.out.println(Thread.currentThread().getName()+" Assingned: "+r.toString());
        }
    }
}

