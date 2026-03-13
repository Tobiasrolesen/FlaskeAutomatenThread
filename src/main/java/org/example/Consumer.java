package org.example;

public class Consumer implements Runnable {
    private Buffer buffer;
    private String name;

    public Consumer(Buffer buffer, String name) {
        this.buffer = buffer;
        this.name = name;
    }

    @Override
    public void run() {
        while (true) {

            //Vores consumer tager en bottle.
            String bottle = buffer.take();
            System.out.println(name + " tog " + bottle);

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Kritisk fejl " + e.getMessage());
            }
        }
    }
}
