package org.example;

public class Producer implements Runnable {
    private Buffer buffer;

    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        int i = 1;

        //Vi producere enten øl eller vand og tilføjer det til queue via buffer metode
        while (true) {
            for (int j = 0; j < buffer.getMax(); j++) {
                String bottle = Math.random() < 0.5 ? "øl" + i : "vand" + i;
                buffer.put(bottle);
                System.out.println("Producer lavede " + bottle);

                i++;

                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    System.out.println("kritisk fejl i producering" + e.getMessage());
                }

            }
        }
    }
}
