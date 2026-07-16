import java.util.ArrayList;

// Game Object Class: Dealer
public class Dealer {

    // Dealer's Variable: Deck and Hand
    // ____________________________________
    private Deck theDeck;
    private ArrayList<Card> dealersHand;
    // ____________________________________


    // Dealer's Methods: Constructor, DealHand(), SetDealersHand(),
    // GetDealersHand(), HasQueenHigh()
    // ________________________________________________________________________

    // Constructor: Initializes their deck and hand
    public Dealer() {
        theDeck = new Deck();
        dealersHand = new ArrayList<>();
    }

    // DealHand() - Dealer draws cards from the deck
    public ArrayList<Card> dealHand() {
        if(theDeck.size() <= 34) {  // Reshuffle if less than 34 cards left
            theDeck.newDeck();
        }

        ArrayList<Card> hand = new ArrayList<>();
        for(int i = 0; i < 3; i++) {
            hand.add(theDeck.remove(theDeck.size() - 1));
        }
        return hand;
    }

    // SetDealersHand() - Draws card from the deck and set
    // the dealers hand
    public void setDealersHand() {
        dealersHand = dealHand();
    }

    // GetDealersHand() - Retrieve dealers hand
    public ArrayList<Card> getDealersHand() {
        return dealersHand;
    }

    // SetDealersHand(hand) - Directly assigns a hand that was dealt
    // elsewhere, without drawing from this Dealer's own local Deck
    public void setDealersHand(ArrayList<Card> hand) {
        dealersHand = hand;
    }

    // HasQueenHigh() - Checks if the dealer's 3-card hand
    // qualifies to play a queen high house rule
    public boolean hasQueenHigh() {
        if (dealersHand.isEmpty()) return false;

        int highestValue = 0;
        for (Card card : dealersHand) {
            highestValue = Math.max(highestValue, card.getValue());
        }
        return highestValue >= 12; // Queen or higher
    }

    // ________________________________________________________________________
}
