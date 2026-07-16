import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

// Networking Class: ClientHandler
// Processes the poker game for a single connected client (one "table").
// Runs on its own thread so the Server can handle multiple clients at
// once. Deals and judges hands using this handler's own Dealer, so the
// Server is the authority for every round, not the Client.
public class ClientHandler implements Runnable {

    // ClientHandler's Variables: Socket, Server, PokerInfo, I/O Streams, and Dealer
    // ____________________________________
    private Socket socket;
    private Server server;
    private PokerInfo pokerInfo;
    private ObjectInputStream in;
    private ObjectOutputStream out;
    private Dealer dealer;
    // ____________________________________


    // ClientHandler's Methods: Constructor, Run(), ProcessRound(), Close()
    // ________________________________________________________________________

    // Constructor: Adds the passed in socket, server, and constructs PokerInfo
    public ClientHandler(Socket socket, Server server) {

        //Adds the passed in socket, server, and constructs PokerInfo
        this.socket = socket;
        this.server = server;
        this.pokerInfo = new PokerInfo();
        this.dealer = new Dealer();

    }

    // Run() - Sets up the client's object streams, then loops reading
    // "BET_REQUEST" PokerInfo messages and replying with a dealt/judged
    // "ROUND_RESULT" for each one. Ends the loop (and closes the
    // connection) when the client disconnects.
    @Override
    public void run() {
        try {

            //Set up the communication between the client and the server
            //to send and receive data through sockets. The ObjectOutputStream
            //must be created before the ObjectInputStream on both ends, or
            //both sides deadlock waiting on each other's stream header.
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            //Keep handling rounds for as long as this client stays connected
            while (true) {
                PokerInfo request = (PokerInfo) in.readObject();
                PokerInfo response = processRound(request);
                out.writeObject(response);
                out.flush();
            }
            
        } catch (IOException e) {
            //Client disconnected (or the connection dropped) - fall through to close
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            close();
            server.removeClient(this);
        }
    }

    // ProcessRound() - Deals fresh hands for both players and the dealer,
    // judges each player's hand against the dealer using the existing
    // ThreeCardLogic helpers, and packages the results into a response PokerInfo
    private PokerInfo processRound(PokerInfo request) {
        PokerInfo response = new PokerInfo();
        response.setGameState("ROUND_RESULT");

        //Dealing fresh hands for player 1, player 2, and the dealer
        ArrayList<Card> player1Hand = dealer.dealHand();
        ArrayList<Card> player2Hand = dealer.dealHand();
        dealer.setDealersHand();

        // Set the player's and dealer's hand
        response.setPlayer1Hand(player1Hand);
        response.setPlayer2Hand(player2Hand);
        response.setDealerHand(dealer.getDealersHand());

        //Result = 1 (Dealer Wins), Result = 2 (Player Wins), Result = 0 (Tie)
        //If the dealer doesn't qualify with at least Queen high, both players win automatically
        boolean qualified = dealer.hasQueenHigh();
        response.setDealerQualified(qualified);

        int player1Result;
        int player2Result;
        if (qualified) {
            player1Result = ThreeCardLogic.compareHands(dealer.getDealersHand(), player1Hand);
            player2Result = ThreeCardLogic.compareHands(dealer.getDealersHand(), player2Hand);
        } else {
            player1Result = 2;
            player2Result = 2;
        }
        response.setPlayer1Result(player1Result);
        response.setPlayer2Result(player2Result);

        //Calculating each player's winnings from their Ante/Play bet outcome plus Pair Plus payout
        response.setPlayer1Winnings(calculateWinnings(request.getPlayer1AnteBet(), player1Result, player1Hand, request.getPlayer1PairPlusBet()));
        response.setPlayer2Winnings(calculateWinnings(request.getPlayer2AnteBet(), player2Result, player2Hand, request.getPlayer2PairPlusBet()));

        return response;
    }

    // CalculateWinnings() - Same logic as Client's OutcomeView.calculateWinnings(),
    // now computed server-side since the Server is the authority for a round's outcome
    private int calculateWinnings(int anteBet, int result, ArrayList<Card> hand, int pairPlusBet) {
        int winnings = 0;

        //If Player Wins, Player Gets Both Their Ante Bet and Play Bet (Play Bet always equals Ante Bet)
        if (result == 2) {
            winnings += anteBet + anteBet;

        //If Player Loses, Player Loses Both Their Ante Bet and Play Bet
        } else if (result == 1) {
            winnings -= anteBet + anteBet;
        }

        //Adds the Pair Plus Payout Based On Player's Pair Plus Bet To winnings
        winnings += ThreeCardLogic.evalPPWinnings(hand, pairPlusBet);

        //Returns the calculated winnings
        if (winnings < 0) {
            return 0;
        } else {
            return winnings;
        }
    }

    // Close() - Closes the client handler's socket and streams
    public void close() {
        try {
            //Closing the client socket
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }

            //Close the output streams
            if (in != null) {in.close();}
            if (out != null) {out.close();}
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ________________________________________________________________________
}
