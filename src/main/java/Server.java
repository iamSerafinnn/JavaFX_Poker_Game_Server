import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.ArrayList;

// Networking Class: Server
// This class is what makes the server for the clients
public class Server {

    // Server's Variables: Connected Clients, Socket, and GUI Template
    // ____________________________________
    private ArrayList<ClientHandler> clients = new ArrayList<ClientHandler>();
    private ServerSocket socket;
    private JavaFXTemplate template;
    // ____________________________________


    // Server's Methods: StartServer(), StopServer(), HandleClient(),
    // RemoveClient(), GetClients()
    // ________________________________________________________________________

    // StartServer() - Opens a server on the passed in PORT address and
    // continuously accepts incoming client connections
    public void startServer(int PORT) {
        try {

            // Creating a new server with the passed in PORT address
            socket = new ServerSocket(PORT);

            while(true) {

                //Connecting a client to that server
                Socket client = socket.accept();

                //Then handle the client
                handleClient(client);

            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            stopServer();
        }
    }

    // StopServer() - Closes the server socket and every connected client's handler
    public void stopServer() {
        try {
            //If the server socket is not closed, then close it
            if (socket != null && !socket.isClosed()) {socket.close();}

            //Then close every single event handler for every client
            for (ClientHandler handler : clients) {handler.close();}

            //Then erase the whole clients array list
            clients.clear();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // HandleClient() - Wraps the connected client socket in a ClientHandler
    // so the client can run the poker game properly, then starts it on its own thread
    public void handleClient(Socket client) {
        
        //To create the game logic and run the poker game with
        //that client, we need to handle that client with a
        //class of ClientHandler
        ClientHandler handler = new ClientHandler(client, this);

        //Now that the game can be run with that client, we need to
        //add that client to the list and start it in a separate
        //thread
        clients.add(handler);
        new Thread(handler).start();
    }

    // RemoveClient() - Removes a client off of the clients array list. Needed
    // for ClientHandler.java
    public void removeClient(ClientHandler handler) {
        clients.remove(handler);
    }

    // GetClients() - Get the clients ArrayList
    public ArrayList<ClientHandler> getClients() {
        return clients;
    }

    // ________________________________________________________________________
}
