import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.animation.Timeline;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

// FXML Controller Class: StateGui
// Monitoring window showing which clients are connected and their
// results, with a button to stop the server
public class StateGui {

    // StateGui's Variables: FXML-injected controls and server reference
    // ____________________________________
    @FXML Button stopServer;
    @FXML TextArea connectedClients;
    @FXML TextArea clientResults;

    private Server server;
    // ____________________________________


    // StateGui's Methods: Initialize(), GetClients()
    // ________________________________________________________________________

    // Initialize() - Wires up the Stop Server button
    public void initialize() {
        stopServer.setOnAction(event -> {
            server.stopServer();
        });
    }

    // GetClients() - Builds a display string listing each connected
    // client as "Client N" (falls back to "Empty" if none are connected)
    public String getClients()  {
        String res = "Empty";
        int i = 1;
        for (ClientHandler client : server.getClients()) {
            if (res == "Empty") {
                res = "Client " + i + "\n";
            } else {
                res += "Client " + i + "\n";
            }
            i++;
        }
        return res;
    }

    // SetServer() - Sets the server for the StateGUI
    public void setServer(Server server) {
        this.server = server;
        
        Timeline timeline = new Timeline(
            new KeyFrame(Duration.seconds(1), 
            event -> connectedClients.setText(getClients()))
        );

        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }

    // ________________________________________________________________________
}
