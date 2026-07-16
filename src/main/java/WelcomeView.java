import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

// FXML Controller Class: WelcomeView
// Controls the very first screen of the app; on the Server side,
// Start takes the user to the server state monitoring screen instead
// of a game screen
public class WelcomeView {

    // WelcomeView's Variables: FXML-injected controls
    // ____________________________________
    //Variables Used For The Welcome Screen
    @FXML AnchorPane welcomePane;
    @FXML private Button startButton; //Start Button
    @FXML private Button exitButton; //Exit Button
    @FXML private Button menuButton;
    // ____________________________________


    // WelcomeView's Methods: Initialize()
    // ________________________________________________________________________

    // Initialize() - Wires up the Start, Exit, and Menu button click handlers
    @FXML
    public void initialize() {
        //When Start Button Is Click, It Sets The New Scene As The Game Scene
        startButton.setOnAction(event -> {
            //Initializing the stage
            Stage stage = (Stage) startButton.getScene().getWindow();
            //Set the stage as the state scene
            stage.setScene(JavaFXTemplate.getStateScene());
        });

        //When the exit button is clicked, it terminates the whole program
        exitButton.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ExitView.fxml"));
                Parent exitView = loader.load();

                ExitView exit = loader.getController();
                exit.load(new Player(), new Player(), new Dealer(), "/views/WelcomeView.fxml", "/views/WelcomeView.fxml");

                Stage stage = (Stage) exitButton.getScene().getWindow();
                stage.setScene(new Scene(exitView, 800, 600));
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        });

        // When the menu button is clicked, load the MenuView screen
        menuButton.setOnAction(event -> {
            try {
                //Loads the MenuView.fxml into menuView
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MenuView.fxml"));
                Parent MenuView = loader.load();

                //Pass the details of both player1 and player2 to MenuView
                MenuView menu = loader.getController();
                menu.loadMenu(new Player(), new Player(), new Dealer(), "/views/WelcomeView.fxml");

                //Set the new scene
                Stage stage = (Stage) menuButton.getScene().getWindow();
                stage.setScene(new Scene(MenuView, 800, 600));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // ________________________________________________________________________
}
