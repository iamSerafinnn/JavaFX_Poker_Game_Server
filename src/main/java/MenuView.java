import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

// FXML Controller Class: MenuView
// In-game menu screen: lets the user start a fresh game, return to
// where they were, or exit
public class MenuView {

    // MenuView's Variables: FXML-injected controls and carried-over game state
    // ____________________________________
    //Variables Used For The Welcome Screen
    @FXML private Button freshStartButton;
    @FXML private Button newLookButton;
    @FXML private Button exitButton;
    @FXML private Button returnButton;

    private Player player1;
    private Player player2;
    private Dealer dealer;
    private String previousView;
    // ____________________________________


    // MenuView's Methods: Initialize(), LoadReturnPhase(), LoadMenu()
    // ________________________________________________________________________

    // Initialize() - Wires up the Fresh Start, Return, and Exit button click handlers
    @FXML
    public void initialize() {
        // Fresh Start: clears both players' hands/bets and loads a brand new GameView
        freshStartButton.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/GameView.fxml"));
                Parent gameView = loader.load();

                GameView game = loader.getController();

                player1.clearHand(); player1.clearBets();
                player2.clearHand(); player2.clearBets();

                game.loadGame(player1, player2, dealer, true);

                Stage stage = (Stage) freshStartButton.getScene().getWindow();
                stage.setScene(new Scene(gameView, 800, 600));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Return: goes back to whichever screen the menu was opened from
        returnButton.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource(previousView));
                Parent loadView = loader.load();

                loadReturnPhase(previousView, loadView, loader);

                Stage stage = (Stage) exitButton.getScene().getWindow();
                stage.setScene(new Scene(loadView, 800, 600));

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // NewLook button is not wired up yet
//        newLookButton.setOnAction(event -> {
//            try {
//
//            } catch (Exception e) {
//                throw new RuntimeException(e);
//            }
//        });

        // Exit: loads the ExitView confirmation screen
        exitButton.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ExitView.fxml"));
                Parent exitView = loader.load();

                ExitView exit = loader.getController();
                exit.load(player1, player2, dealer, "/views/MenuView.fxml", previousView);

                Stage stage = (Stage) exitButton.getScene().getWindow();
                stage.setScene(new Scene(exitView, 800, 600));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // LoadReturnPhase() - Restores player/dealer state into whichever
    // screen (Game, Hand, or Outcome) the user is returning to
    private void loadReturnPhase(String pv, Parent loadView, FXMLLoader loader) {
        if (pv == "/views/GameView.fxml") {
            GameView view = loader.getController();
            view.loadGame(player1, player2, dealer, false);
        } else if (pv == "/views/HandView.fxml") {
            HandView view= loader.getController();
            view.loadInfo(player1, player2, dealer);
        } else if (pv == "/views/OutcomeView.fxml") {
            OutcomeView view = loader.getController();
            view.loadOutcome(player1, player2, dealer);
        }
    }

    // LoadMenu() - Passes in both players and the dealer (creating new
    // ones if any are missing) plus the previous view path for the Return button
    public void loadMenu(Player p1, Player p2, Dealer d, String pV) {
        if (p1 == null || p2 == null || d == null) {
            p1 = new Player();
            p2 = new Player();
            d = new Dealer();
        }

        player1 = p1; player2 = p2; dealer = d;
        previousView = pV;
    }

    // ________________________________________________________________________
}
