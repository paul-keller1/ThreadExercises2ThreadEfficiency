package org.example;



// all of this does maybe not work to well because of a lot of compiler optimizations

public class ThreadEfficiency{

    public static final boolean SINGLE_THREAD_FLAG = false;


    public static final int THREAD_NUM = 8;
    public static final int ITERATIONS = 1200000000;


    public static void main(String[] args) {

        int[] array = new int[ITERATIONS];

        if(SINGLE_THREAD_FLAG) {
            long begin = System.currentTimeMillis();
            for (int i = 0; i < ITERATIONS; i++) {
                array[i] = i;
            }
            long end = System.currentTimeMillis();
            System.out.println("single thread: " + (end - begin));
        } else {
            long begin = System.currentTimeMillis();
            Thread [] threads;
            threads = new Thread[THREAD_NUM];
            int start_index = 0;
            int end_index = 0;
            for(int i = 0; i < THREAD_NUM; i++) {

                if(i != THREAD_NUM - 1) {
                    end_index += ITERATIONS / THREAD_NUM;

                } else {
                    end_index = ITERATIONS - 1;
                }
                threads[i] = new InitializerTread(start_index, end_index, array);
                threads[i].start();

                start_index += ITERATIONS / THREAD_NUM;
            }
            for (int i = 0; i < THREAD_NUM; i++) {
                try {
                    threads[i].join();
                } catch (InterruptedException e) {
                    System.out.println("problem with join: " + e.getMessage());
                }
            }
            long end = System.currentTimeMillis();
            System.out.println("multiple, " + THREAD_NUM +  " threads: " + (end - begin));

        }

    }
}