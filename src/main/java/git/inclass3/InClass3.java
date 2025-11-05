package git.inclass3;

// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// */

/**
 *
 * @author wwjde
 */
public class InClass3
{
       public static void main(String[] args) {
        Client[] clients = {
            new Client("Peter"),
            new Client("Paula")
        };

        // Start each client's activity thread
        for (Client client : clients) {
            client.start();
        }

        LittleGirl littleGirl = new LittleGirl(clients);
        Bakery bakery = new Bakery(littleGirl);
        bakery.start();
    }
}

