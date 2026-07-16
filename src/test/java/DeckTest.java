import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class DeckTest {
    private Deck deck;

    @BeforeEach
    void setUp() {
        deck = new Deck();
    }

    @Test
    void testDeckSize() {
        assertEquals(52, deck.size());
    }

    @Test
    void testDeckUnique() {
        Set<String> uniqueCards = new HashSet<>();
        for(Card card : deck) {
            uniqueCards.add(card.toString());
        }
        assertEquals(52, uniqueCards.size());
    }

    @Test
    void testNewDeckAfterRemoval() {
        deck.remove(0);
        deck.newDeck();
        assertEquals(52, deck.size());
    }

    @Test
    void testAllSuits() {
        Set<Character> suits = new HashSet<>();
        for(Card card : deck) {
            suits.add(card.getSuit());
        }
        assertEquals(4, suits.size());
        assertTrue(suits.contains('H'));
        assertTrue(suits.contains('D'));
        assertTrue(suits.contains('C'));
        assertTrue(suits.contains('S'));
    }

    @Test
    void testAllValues() {
        Set<Integer> values = new HashSet<>();
        for(Card card : deck) {
            values.add(card.getValue());
        }
        assertEquals(13, values.size());
        for(int i = 2; i <= 14; i++) {
            assertTrue(values.contains(i));
        }
    }

    @Test
    void testShuffledDifferentOrder() {
        Deck deck2 = new Deck();
        boolean different = false;
        for(int i = 0; i < deck.size(); i++) {
            if(!deck.get(i).toString().equals(deck2.get(i).toString())) {
                different = true;
                break;
            }
        }
        assertTrue(different);
    }
}