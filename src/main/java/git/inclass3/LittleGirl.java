package git.inclass3;
public class LittleGirl {

    // List of clients waiting for bread
    public Client[] clients;

    //  receives an array of Client objects
    public LittleGirl(Client[] clients) {
        this.clients = clients;
    }

    // Called by Bakery when bread is ready
    public void breadReady() {
        // Go through each client and deliver bread
        for (Client client : clients) {
            client.breadReady(); // Notifed client that bread is delivered
        }
    }
}