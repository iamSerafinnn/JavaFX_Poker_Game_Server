import java.io.Serializable;
import java.security.SecureRandom;
import java.util.ArrayList;

// Data Transfer Class: PokerInfo
// Serializable "message" object sent back and forth between Client and
// Server over the socket connection for one round of play. The Client
// fills in the bet fields and sends it as a "BET_REQUEST"; the Server
// fills in the hand/result fields and sends it back as a "ROUND_RESULT".
public class PokerInfo implements Serializable {

    // PokerInfo's Variables: Client ID, Message Type, Bets, and Round Results
    // ____________________________________
    private static final long serialVersionUID = 1L;

    int clientID = 0;

    // GameState doubles as a simple message-type tag: "BET_REQUEST" (client -> server)
    // or "ROUND_RESULT" (server -> client)
    String gameState;

    // Bet fields (client -> server)
    int player1AnteBet;
    int player1PairPlusBet;
    int player2AnteBet;
    int player2PairPlusBet;

    // Result fields (server -> client)
    ArrayList<Card> player1Hand;
    ArrayList<Card> player2Hand;
    ArrayList<Card> dealerHand;
    boolean dealerQualified;
    int player1Result;
    int player2Result;
    int player1Winnings;
    int player2Winnings;
    // ____________________________________


    // PokerInfo's Methods: Constructor, GenerateID(), Getters/Setters
    // ________________________________________________________________________

    // Constructor: Assigns a random client ID and initializes bets, game
    // state, and result fields to their starting values
    public PokerInfo() {
        //Generating a random 6-Digit ID for the client
        clientID = generateID();

        //Initializing the state of the game
        gameState = "Connecting...";

        //Initializing the player's bets
        player1AnteBet = 0;
        player1PairPlusBet = 0;
        player2AnteBet = 0;
        player2PairPlusBet = 0;

        //Initializing the round results
        player1Hand = new ArrayList<>();
        player2Hand = new ArrayList<>();
        dealerHand = new ArrayList<>();
        dealerQualified = false;
        player1Result = 0;
        player2Result = 0;
        player1Winnings = 0;
        player2Winnings = 0;
    }

    // GenerateID() - Generate a random 6-Digit ID for the client and return it
    private int generateID() {
        SecureRandom randomGenerator = new SecureRandom();
        return 100000 + randomGenerator.nextInt(900000);
    }

    // Getters/Setters: Access and update the client ID, message-type tag,
    // both players' bets, and the round results
    public int getClientID() {return clientID;}
    public void setClientID(int clientID) {this.clientID = clientID;}

    public String getGameState() {return gameState;}
    public void setGameState(String gameState) {this.gameState = gameState;}

    public int getPlayer1AnteBet() {return player1AnteBet;}
    public void setPlayer1AnteBet(int bet) {this.player1AnteBet = bet;}

    public int getPlayer1PairPlusBet() {return player1PairPlusBet;}
    public void setPlayer1PairPlusBet(int bet) {this.player1PairPlusBet = bet;}

    public int getPlayer2AnteBet() {return player2AnteBet;}
    public void setPlayer2AnteBet(int bet) {this.player2AnteBet = bet;}

    public int getPlayer2PairPlusBet() {return player2PairPlusBet;}
    public void setPlayer2PairPlusBet(int bet) {this.player2PairPlusBet = bet;}

    public ArrayList<Card> getPlayer1Hand() {return player1Hand;}
    public void setPlayer1Hand(ArrayList<Card> hand) {this.player1Hand = hand;}

    public ArrayList<Card> getPlayer2Hand() {return player2Hand;}
    public void setPlayer2Hand(ArrayList<Card> hand) {this.player2Hand = hand;}

    public ArrayList<Card> getDealerHand() {return dealerHand;}
    public void setDealerHand(ArrayList<Card> dealerHand) {this.dealerHand = dealerHand;}

    public boolean isDealerQualified() {return dealerQualified;}
    public void setDealerQualified(boolean dealerQualified) {this.dealerQualified = dealerQualified;}

    public int getPlayer1Result() {return player1Result;}
    public void setPlayer1Result(int result) {this.player1Result = result;}

    public int getPlayer2Result() {return player2Result;}
    public void setPlayer2Result(int result) {this.player2Result = result;}

    public int getPlayer1Winnings() {return player1Winnings;}
    public void setPlayer1Winnings(int winnings) {this.player1Winnings = winnings;}

    public int getPlayer2Winnings() {return player2Winnings;}
    public void setPlayer2Winnings(int winnings) {this.player2Winnings = winnings;}

    // ________________________________________________________________________
}
