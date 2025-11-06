package git.inclass3;

import java.util.Random;


// Bakery class extends Thread to simulate baking the bread
public class Bakery extends Thread {

    // Reference to the delivery person (LittleGirl)
    public LittleGirl littleGirl;

    // Constructor: to notify when bread is ready
    public Bakery(LittleGirl littleGirl) {
        this.littleGirl = littleGirl;
    }

    // This method runs when the thread starts (bakery.start())
    @Override
    public void run() {
        Random rand = new Random();

        // Bakery keeps baking bread forever
        while (true) {
            try {
                // Wait between 1 to 10 seconds before baking next bread
                Thread.sleep(1000 + rand.nextInt(9000));
                
            } catch (InterruptedException exception) {
                // Print error if something interrupts the thread
                System.out.println("Exception happened: " + exception.getMessage());
            }

            // Bread is ready  notified the delivery girl
            littleGirl.breadReady();
        }
    }
}