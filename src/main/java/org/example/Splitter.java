package org.example;

public class Splitter implements Runnable {
    private Buffer input;
    private Buffer beerBuffer;
    private Buffer waterBuffer;

    public Splitter(Buffer input, Buffer beerBuffer, Buffer waterBuffer) {
        this.input = input;
        this.beerBuffer = beerBuffer;
        this.waterBuffer = waterBuffer;
    }

    @Override
    public void run() {
        while (true) {
            //Venter til vognen er fuld
            input.waitUntilFull();
            System.out.println("Vognen er nu fuld");
            while (true){
                String bottle;

                //Når vognen er fuld notifier vi de andre threads.
                synchronized (input) {
                    if (input.queue.isEmpty()) {

                        System.out.println("Vognen er nu tom");
                        input.notifyAll();
                        break;
                    }
                    bottle = input.take();
                }

                //Vi splitter dem efter navn i hver sin buffer
                if (bottle.startsWith("øl")) {
                    beerBuffer.put(bottle);
                } else {
                    waterBuffer.put(bottle);
                }

                try {
                    Thread.sleep(1000);
                } catch (Exception ex) {
                    System.out.println("Fejl, Kontakt administrator");
                }
            }
            try {
                Thread.sleep(1000);
            } catch (Exception ex) {
                System.out.println("Fejl, Kontakt administrator");
            }
        }
    }
}

