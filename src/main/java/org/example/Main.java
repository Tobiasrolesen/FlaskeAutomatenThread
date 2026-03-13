package org.example;

public class Main {
    public static void main(String[] args) {
        //Oprettelse af Buffer objekter
        Buffer mainBuffer = new Buffer(10);
        Buffer beerBuffer = new Buffer(10);
        Buffer waterBuffer = new Buffer(10);

        //Her fortæller vi at vores objekter er Threads.
        Thread producer = new Thread(new Producer(mainBuffer));
        Thread splitter = new Thread(new Splitter(mainBuffer, beerBuffer, waterBuffer));
        Thread beerConsumer = new Thread(new Consumer(beerBuffer, "beerConsumer"));
        Thread waterConsumer = new Thread(new Consumer(waterBuffer, "waterConsumer"));

        //Vi starter hver Thread
        producer.start();
        splitter.start();
        beerConsumer.start();
        waterConsumer.start();

    }
}