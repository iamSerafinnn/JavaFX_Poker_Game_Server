import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

// FXML Controller Class: HandView
// Shows both players' and the dealer's dealt hands as visual card
// boxes, along with each player's current bets/winnings
public class HandView {

    // HandView's Variables: FXML-injected controls and carried-over game state
    // ____________________________________
    @FXML private Label player1Details;
    @FXML private Label player2Details;

    @FXML private HBox player1Box;
    @FXML private VBox player1Card1;
    @FXML private VBox player1Card2;
    @FXML private VBox player1Card3;

    @FXML private HBox player2Box;
    @FXML private VBox player2Card1;
    @FXML private VBox player2Card2;
    @FXML private VBox player2Card3;

    @FXML private HBox dealerBox;
    @FXML private VBox dealerCard1;
    @FXML private VBox dealerCard2;
    @FXML private VBox dealerCard3;

    @FXML private Button compareButton;
    @FXML private Button menuButton;

    private Player player1;
    private Player player2;
    private Dealer dealer;
    // ____________________________________


    // HandView's Methods: Initialize(), MakeCard(), GetSymbol(),
    // LoadInfo(), PrintPlayerDetails()
    // ________________________________________________________________________

    // Initialize() - Wires up the Compare (go to OutcomeView) and Menu button click handlers
    @FXML
    public void initialize() {
        compareButton.setOnAction(event -> {
            try {
                //Loads the HandView.fxml into handView
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/OutcomeView.fxml"));
                Parent outcomeView = loader.load();

                //Pass the details of both player1 and player2 to HandView
                OutcomeView outcome = loader.getController();
                outcome.loadOutcome(player1, player2, dealer);

                //Set the new scene
                Stage stage = (Stage) compareButton.getScene().getWindow();
                stage.setScene(new Scene(outcomeView, 800, 600));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        menuButton.setOnAction(event -> {
            try {
                //Loads the MenuView.fxml into menuView
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/MenuView.fxml"));
                Parent MenuView = loader.load();

                //Pass the details of both player1 and player2 to MenuView
                MenuView menu = loader.getController();
                menu.loadMenu(player1, player2, dealer, "/views/HandView.fxml");

                //Set the new scene
                Stage stage = (Stage) menuButton.getScene().getWindow();
                stage.setScene(new Scene(MenuView, 800, 600));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // MakeCard() - Builds a visual VBox "card" showing a card's value and
    // suit symbol, colored red for Hearts/Diamonds and black otherwise
    public VBox makeCard(Card card) {
        //Initializing the suit and value labels of the card
        Label valueLabel = new Label(card.getValue() + "");
        Label suitLabel = new Label(getSymbol(card.getSuit()));

        //Setting the style and visualization of the card's value and suit
        valueLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: black;");
        //If the card's suit is a Heart or Diamond, its color is a red. Else the color
        //will be black
        if (card.getSuit() == 'H' || card.getSuit() == 'D') {
            suitLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: red;");
        } else {
            suitLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: black;");
        }

        //Making the card box and implements the value and suits of the card
        VBox cardBox = new VBox(valueLabel, suitLabel);
        cardBox.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-padding: 10px;");
        cardBox.setSpacing(5); // Space between value and suit
        cardBox.setPrefSize(80, 120); // Card size
        cardBox.setAlignment(javafx.geometry.Pos.CENTER); // Center contents

        //Return the newly made card box
        return cardBox;
    }

    //Helper method to convert suit char to symbol
    private String getSymbol(char suit) {
        switch (suit) {
            case 'H': return "♥";
            case 'D': return "♦";
            case 'S': return "♠";
            case 'C': return "♣";
            default: return String.valueOf(suit);
        }
    }

    // LoadInfo() - Receives both players/dealer, builds card visuals for
    // all three hands, and fills in each player's bet/winnings summary
    public void loadInfo(Player p1, Player p2, Dealer d) {
        //Passing The p1 and p2 values into the player variables
        player1 = p1; player2 = p2; dealer = d;

        //Making all the card boxes for player 1
        player1Card1 = makeCard(player1.getHand().get(0));
        player1Card2 = makeCard(player1.getHand().get(1));
        player1Card3 = makeCard(player1.getHand().get(2));

        //Making all card boxes for player 2
        player2Card1 = makeCard(player2.getHand().get(0));
        player2Card2 = makeCard(player2.getHand().get(1));
        player2Card3 = makeCard(player2.getHand().get(2));

        //Making all card boxes for the dealer
        dealerCard1 = makeCard(dealer.getDealersHand().get(0));
        dealerCard2 = makeCard(dealer.getDealersHand().get(1));
        dealerCard3 = makeCard(dealer.getDealersHand().get(2));

        //Clearing all the cards in the current boxes of both players
        player1Box.getChildren().clear();
        player2Box.getChildren().clear();
        dealerBox.getChildren().clear();

        //Then add all the newly made cards to the boxers of both players
        player1Box.getChildren().addAll(player1Card1, player1Card2, player1Card3);
        player2Box.getChildren().addAll(player2Card1, player2Card2, player2Card3);
        dealerBox.getChildren().addAll(dealerCard1, dealerCard2, dealerCard3);

        //Get the details of both players, Ante Bet, Pair PLus Bet, Play Bet, Winnings
        player1Details.setText("  Player 1 -> " + printPlayerDetails(player1));
        player2Details.setText("  Player 2 -> " + printPlayerDetails(player2));
    }

    //Puts all teh details of a player as a string
    public String printPlayerDetails(Player player) {
        String details = "Player Details:\n";
        details += "  Ante Bet: $" + player.getAnteBet() + "\n";
        details += "  Play Bet: $" + player.getPlayBet() + "\n";
        details += "  Pair Plus Bet: $" + player.getPairPlusBet() + "\n";
        details += "  Total Winnings: $" + player.getTotalWinnings() + "\n";
        details += "  ------------------------------------\n";
        return details;
    }

    // ________________________________________________________________________
}


