import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

// FXML Controller Class: ServerGui
// Controls the server's start screen: reads the desired port, starts
// the Server, and opens the StateGui window to monitor it
public class ServerGui {

    // ServerGui's Variables: FXML-injected controls and server state
    // ____________________________________
    @FXML private TextField portInput;
    @FXML private Button start;
    @FXML private Button stop;

    private Server server;
    private int PORT;
    private Stage nextScene;
    // ____________________________________


    // ServerGui's Methods: Initialize()
    // ________________________________________________________________________

    // Initialize() - Creates the Server object and wires up the Start/Stop buttons
    public void initialize() {

        // Creating an instance of a server object
        server = new Server();

        // Start: reads the port from the text field, starts the server,
        // then opens a new window showing the server state
        // Note: startServer() runs its accept() loop forever, so it must not
        // be called directly on this (JavaFX UI) thread - it's run on a
        // background thread below instead, so the State window can actually appear
        start.setOnAction(event -> {

            // Reads in the inputted PORT
            PORT = Integer.parseInt(portInput.getText());

            // Starts a server with that inputted port
            new Thread(() -> server.startServer(PORT)).start();

            // Wires this Server into the StateGui controller so it can
            // monitor clients
            StateGui stateController = JavaFXTemplate.getStateController();
            stateController.setServer(server);

            // Opens a new window showing the server state
            nextScene = new Stage();
            nextScene.setScene(JavaFXTemplate.getStateScene());
            nextScene.setTitle("Server State");
            nextScene.show();
        });

        // Stop: shuts the server down
        stop.setOnAction(event -> {
            server.stopServer();
        });
    }

    // ________________________________________________________________________
}
