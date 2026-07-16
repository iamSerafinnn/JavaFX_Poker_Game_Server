import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class DealerTest {
    private Dealer dealer;

    @BeforeEach
    void setUp() {
        dealer = new Dealer();
    }

    @Test
    void testDealHand() {
        ArrayList<Card> hand = dealer.dealHand();
        assertEquals(3, hand.size());
    }

    @Test
    void testDealMultipleHands() {
        for(int i = 0; i < 10; i++) {
            ArrayList<Card> hand = dealer.dealHand();
            assertEquals(3, hand.size());
        }
    }

    @Test
    void testDealerHandInitiallyEmpty() {
        assertTrue(dealer.getDealersHand().isEmpty());
    }

    @Test
    void testSetDealersHand() {
        dealer.setDealersHand();
        assertEquals(3, dealer.getDealersHand().size());
    }

    @Test
    void testDeckReshuffleWhenLow() {
        // Deal enough hands to force a reshuffle
        for(int i = 0; i < 15; i++) {
            dealer.dealHand();
        }
        ArrayList<Card> hand = dealer.dealHand();
        assertEquals(3, hand.size());
    }

    @Test
    void testHasQueenHighTrue() {
        ArrayList<Card> queenHigh = new ArrayList<>();
        queenHigh.add(new Card('H', 12)); // Queen
        queenHigh.add(new Card('D', 5));
        queenHigh.add(new Card('S', 2));
        dealer.setDealersHand();
        assertTrue(dealer.hasQueenHigh());
    }

    @Test
    void testHasQueenHighFalse() {
        ArrayList<Card> noQueen = new ArrayList<>();
        noQueen.add(new Card('H', 10));
        noQueen.add(new Card('D', 5));
        noQueen.add(new Card('S', 2));
        dealer.setDealersHand();
        assertFalse(dealer.hasQueenHigh());
    }
}
