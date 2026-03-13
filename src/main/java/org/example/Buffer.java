package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class Buffer {

    //Queue til at holde styr på objekter
     Queue<String> queue;
     int max;

    public Buffer(int max) {
        this.max = max;
        this.queue = new LinkedList<>();
    }

    //Put til at insætte bottles i queue
    synchronized void put(String bottle) {
        try {
            while (queue.size() == max) {
                wait();
            }

            queue.add(bottle);
            notifyAll();
        } catch (InterruptedException ie) {
            System.out.println("Fejl" + ie.getMessage());
        }
    }

    //Take til at tage bottles fra queue
    synchronized String take() {
        try {
            while (queue.isEmpty()) {
                wait();
            }

            String bottle = queue.remove();

            notifyAll();
            return bottle;
        } catch (InterruptedException ie) {
            System.out.println("Fejl" + ie.getMessage());
        }
        return null;
    }

    //Vi venter med at tømme til at vognen (queue) er fuld
    synchronized void waitUntilFull(){
        try {
            while (queue.size() < max){
                wait();
            }
        } catch (InterruptedException ie) {
            System.out.println("Fejl" + ie.getMessage());
        }
    }

    public int getMax(){
        return max;
    }
}
