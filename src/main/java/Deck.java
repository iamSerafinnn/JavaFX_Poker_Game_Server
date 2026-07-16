import java.util.ArrayList;
import java.util.Collections;

// Game Object Class: Deck
// Extends ArrayList<Card> so the deck itself behaves like a list of cards
public class Deck extends ArrayList<Card> {

    // Deck's Methods: Constructor, NewDeck()
    // ________________________________________________________________________

    // Constructor: Builds a fresh, shuffled 52-card deck
    public Deck() {
        newDeck();
    }

    // NewDeck() - Clears the deck and refills it with all 52 cards (4 suits x 13 values), then shuffles
    public void newDeck() {
        this.clear();
        char[] suits = {'H', 'D', 'C', 'S'};

        for(char suit : suits) {
            for(int value = 2; value <= 14; value++) {
                this.add(new Card(suit, value));
            }
        }
        Collections.shuffle(this);
    }

    // ________________________________________________________________________
}
