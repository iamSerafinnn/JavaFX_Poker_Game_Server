import java.util.ArrayList;

// Game Object Class: Player
public class Player {

    // Player's Variables: Hand and Bets
    // ____________________________________
    private ArrayList<Card> hand;
    private int anteBet;
    private int playBet;
    private int pairPlusBet;
    private int totalWinnings;
    // ____________________________________


    // Player's Methods: Constructor, SetHand(), GetHand(), SetAnteBet(),
    // SetPairPlusBet(), SetPlayBet(), UpdateWinnings(), ClearBets(),
    // ClearHand(), Getters, Fold()
    // ________________________________________________________________________

    // Constructor: Initializes an empty hand and zeroed-out bets/winnings
    public Player() {
        hand = new ArrayList<>();
        anteBet = 0;
        playBet = 0;
        pairPlusBet = 0;
        totalWinnings = 0;
    }

    // SetHand() - Copies the given cards into the player's hand
    public void setHand(ArrayList<Card> hand) {
        this.hand = new ArrayList<>(hand);
    }

    // GetHand() - Retrieve a copy of the player's hand
    public ArrayList<Card> getHand() {
        return new ArrayList<>(hand);
    }

    // SetAnteBet() - Sets the ante bet, must be between $5 and $25
    public void setAnteBet(int bet) {
        if(bet >= 5 && bet <= 25) {
            anteBet = bet;
        } else {
            throw new IllegalArgumentException("Ante bet must be between $5 and $25");
        }
    }

    // SetPairPlusBet() - Sets the optional Pair Plus side bet, either $0 (no bet) or between $5 and $25
    public void setPairPlusBet(int bet) {
        if(bet == 0 || (bet >= 5 && bet <= 25)) {
            pairPlusBet = bet;
        } else {
            throw new IllegalArgumentException("Pair Plus bet must be between $5 and $25");
        }
    }

    // SetPlayBet() - Play bet must equal ante bet
    public void setPlayBet() {
        playBet = anteBet;  // Play bet must equal ante bet
    }

    // UpdateWinnings() - Adds (or subtracts, if negative) an amount to the player's running total
    public void updateWinnings(int amount) {
        totalWinnings += amount;
    }

    // ClearBets() - Resets all bets back to zero
    public void clearBets() {
        anteBet = 0;
        playBet = 0;
        pairPlusBet = 0;
    }

    // ClearHand() - Empties the player's hand
    public void clearHand() {
        hand.clear();
    }

    // Getters: Retrieve current bet amounts and total winnings
    public int getAnteBet() { return anteBet; }
    public int getPlayBet() { return playBet; }
    public int getPairPlusBet() { return pairPlusBet; }
    public int getTotalWinnings() { return totalWinnings; }

    // Fold() - Player forfeits the hand: loses ante and pair plus bets, then resets bets/hand
    public void fold() {
        // When folding, player loses ante and pair plus bets
        updateWinnings(-(anteBet + pairPlusBet));
        clearBets();
        clearHand();
    }

    // ________________________________________________________________________
}
