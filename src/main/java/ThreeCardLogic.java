import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// Game Logic Class: ThreeCardLogic
// Static helper methods that evaluate 3-card poker hands, score Pair
// Plus payouts, and compare the dealer's hand against the player's hand
public class ThreeCardLogic {

    // ThreeCardLogic's Methods: EvalHand(), IsFlush(), IsStraight(),
    // IsThreeOfAKind(), IsPair(), EvalPPWinnings(), CompareHands()
    // ________________________________________________________________________

    // EvalHand() - Ranks a 3-card hand and returns a hand-type code:
    // 1 = Straight Flush, 2 = Three of a Kind, 3 = Straight, 4 = Flush,
    // 5 = Pair, 0 = High Card (lower number = stronger hand)
    public static int evalHand(ArrayList<Card> hand) {
        if(hand == null || hand.size() != 3) return 0;

        // Sort hand by value
        ArrayList<Card> sortedHand = new ArrayList<>(hand);
        Collections.sort(sortedHand, Comparator.comparing(Card::getValue));

        boolean isFlush = isFlush(sortedHand);
        boolean isStraight = isStraight(sortedHand);

        if(isFlush && isStraight) return 1; // Straight Flush
        if(isThreeOfAKind(sortedHand)) return 2;  // Three of a Kind
        if(isStraight) return 3;            // Straight
        if(isFlush) return 4;               // Flush
        if(isPair(sortedHand)) return 5;          // Pair

        return 0; // High Card
    }

    // IsFlush() - True if all three cards share the same suit
    private static boolean isFlush(ArrayList<Card> hand) {
        return hand.get(0).getSuit() == hand.get(1).getSuit() &&
                hand.get(1).getSuit() == hand.get(2).getSuit();
    }

    // IsStraight() - True if the (value-sorted) cards form 3 consecutive
    // values, including the special Ace-low case of Ace-2-3
    private static boolean isStraight(ArrayList<Card> hand) {
        // Handle Ace-2-3 case
        if(hand.get(0).getValue() == 2 &&
                hand.get(1).getValue() == 3 &&
                hand.get(2).getValue() == 14) return true;

        return hand.get(2).getValue() - hand.get(1).getValue() == 1 &&
                hand.get(1).getValue() - hand.get(0).getValue() == 1;
    }

    // IsThreeOfAKind() - True if all three cards share the same value
    private static boolean isThreeOfAKind(ArrayList<Card> hand) {
        return hand.get(0).getValue() == hand.get(1).getValue() &&
                hand.get(1).getValue() == hand.get(2).getValue();
    }

    // IsPair() - True if any two of the three cards share the same value
    private static boolean isPair(ArrayList<Card> hand) {
        return hand.get(0).getValue() == hand.get(1).getValue() ||
                hand.get(1).getValue() == hand.get(2).getValue() ||
                hand.get(0).getValue() == hand.get(2).getValue();
    }

    // EvalPPWinnings() - Computes the Pair Plus side bet payout based on
    // the hand's rank; returns a loss of the bet if the hand doesn't qualify
    public static int evalPPWinnings(ArrayList<Card> hand, int bet) {
        if (bet == 0) return 0;

        int handType = evalHand(hand);
        switch(handType) {
            case 1: return bet * 40;  // Straight Flush
            case 2: return bet * 30;  // Three of a Kind
            case 3: return bet * 6;   // Straight
            case 4: return bet * 3;   // Flush
            case 5: return bet;       // Pair
            default: return -bet;     // Loss
        }
    }

    // CompareHands() - Compares dealer vs. player hands and returns
    // 1 = Dealer wins, 2 = Player wins, 0 = Tie. Ties on hand type are
    // broken by comparing cards high-to-low.
    public static int compareHands(ArrayList<Card> dealer, ArrayList<Card> player) {
        if (dealer == null || player == null || dealer.size() != 3 || player.size() != 3) {
            throw new IllegalArgumentException("Invalid hands provided");
        }

        int dealerHandType = evalHand(dealer);
        int playerHandType = evalHand(player);

        // Higher hand type wins
        if(dealerHandType < playerHandType) return 1;  // Dealer wins
        if(dealerHandType > playerHandType) return 2;  // Player wins

        // If same hand type, compare high cards
        ArrayList<Card> sortedDealer = new ArrayList<>(dealer);
        ArrayList<Card> sortedPlayer = new ArrayList<>(player);
        Collections.sort(sortedDealer, Comparator.comparing(Card::getValue).reversed());
        Collections.sort(sortedPlayer, Comparator.comparing(Card::getValue).reversed());

        for(int i = 0; i < 3; i++) {
            if(sortedDealer.get(i).getValue() > sortedPlayer.get(i).getValue()) return 1;
            if(sortedDealer.get(i).getValue() < sortedPlayer.get(i).getValue()) return 2;
        }

        return 0; // Tie
    }

    // ________________________________________________________________________
}
