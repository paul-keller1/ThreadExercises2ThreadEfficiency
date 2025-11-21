package org.example;

public class InitializerTread extends Thread{
    private int start_index;
    private int end_index;

    private int[] array;


    public InitializerTread(int start_index, int end_index, int[] array) {
        this.start_index = start_index;
        this.end_index = end_index;
        this.array = array;
    }


    public void run() {
        for (int i = start_index; i < end_index; i++) {
            array[i] = i;
        }
    }




}
