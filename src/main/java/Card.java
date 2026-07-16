import java.io.Serializable;

// Game Object Class: Card
// Implements Serializable so a Card can be sent as part of a PokerInfo
// message over the Client/Server socket connection
public class Card implements Serializable {

    // Card's Variables: Suit and Value
    // ____________________________________
    private static final long serialVersionUID = 1L;
    private char suit;
    private int value;
    // ____________________________________


    // Card's Methods: Constructor, GetSuit(), GetValue(),
    // ToString(), Equals()
    // ________________________________________________________________________

    // Constructor: Sets the card's suit (always uppercase) and value (2-14)
    public Card(char suit, int value) {
        this.suit = Character.toUpperCase(suit);
        this.value = value;
    }

    // GetSuit() - Retrieve the card's suit
    public char getSuit() {
        return suit;
    }

    // GetValue() - Retrieve the card's numeric value (2-14, where 11=J, 12=Q, 13=K, 14=A)
    public int getValue() {
        return value;
    }

    // ToString() - Builds a readable label for the card, e.g. "AH" for Ace of Hearts
    @Override
    public String toString() {
        String valueStr;
        switch(value) {
            case 14: valueStr = "A"; break;
            case 13: valueStr = "K"; break;
            case 12: valueStr = "Q"; break;
            case 11: valueStr = "J"; break;
            default: valueStr = String.valueOf(value);
        }
        return valueStr + suit;
    }

    // Equals() - Two cards are equal if they share the same suit and value
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card other = (Card) obj;
        return suit == other.suit && value == other.value;
    }

    // ________________________________________________________________________
}
