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
    //  an array of Client objects and their name
    Client[] clients = {
        new Client("Peter"),
        new Client("Paula")
    };

    // Start each client's thread and begin their  dutites
    for (Client client : clients) {
        client.start(); 
    }

    // Created a LittleGirl object, passing the array of clients 
    LittleGirl littleGirl = new LittleGirl(clients);

    // Created a Bakery object 
    Bakery bakery = new Bakery(littleGirl);

    // Start the Bakery thread
    bakery.start();
}
    }


