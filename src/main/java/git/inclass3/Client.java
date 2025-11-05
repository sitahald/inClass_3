package git.inclass3;

import java.util.Random;

// Client class represents a person waiting for bread
public class Client extends Thread {

    // Each client has a name
    public String name;

    // List of duties the client performs
    private final String[] duties = {
        "cleaning the barn",
        "walking the animals",
        "churning butter",
        "washing his truck",
        "line dancing"
    };

    // Constructor: sets the client's name when created
    public Client(String name) {
        this.name = name;
    }

    // Called when bread is delivered
    public void breadReady() {
        System.out.println("******* delivered bread to " + name);
    }

    // clients doing random duties every few seconds
    @Override
    public void run() {
        Random rand = new Random();
        while (true) {
            try {
                Thread.sleep(1000 + rand.nextInt(9000));
                String duty = duties[rand.nextInt(duties.length)];
                System.out.println(name + " " + duty + ".");
            } catch (InterruptedException e) {
                System.out.println(name + " was interrupted.");
            }
        }
    }
}