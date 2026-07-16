import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.ArrayList;

import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ThreeCardLogicTest {
	private ArrayList<Card> hand;

	@BeforeEach
	void setUp() {
		hand = new ArrayList<>();
	}

	// evalHand Tests

	@Test
	void testEvalHandStraightFlush() {
		hand.add(new Card('H', 7));
		hand.add(new Card('H', 8));
		hand.add(new Card('H', 9));
		assertEquals(1, ThreeCardLogic.evalHand(hand));
	}

	@Test
	void testEvalHandAceLowStraightFlush() {
		hand.add(new Card('H', 2));
		hand.add(new Card('H', 3));
		hand.add(new Card('H', 14)); // Ace
		assertEquals(1, ThreeCardLogic.evalHand(hand));
	}

	@Test
	void testEvalHandThreeOfAKind() {
		hand.add(new Card('H', 7));
		hand.add(new Card('D', 7));
		hand.add(new Card('S', 7));
		assertEquals(2, ThreeCardLogic.evalHand(hand));
	}

	@Test
	void testEvalHandStraight() {
		hand.add(new Card('H', 3));
		hand.add(new Card('D', 4));
		hand.add(new Card('S', 5));
		assertEquals(3, ThreeCardLogic.evalHand(hand));
	}

	@Test
	void testEvalHandAceLowStraight() {
		hand.add(new Card('H', 2));
		hand.add(new Card('D', 3));
		hand.add(new Card('S', 14)); // Ace
		assertEquals(3, ThreeCardLogic.evalHand(hand));
	}

	@Test
	void testEvalHandFlush() {
		hand.add(new Card('H', 2));
		hand.add(new Card('H', 5));
		hand.add(new Card('H', 9));
		assertEquals(4, ThreeCardLogic.evalHand(hand));
	}

	@Test
	void testEvalHandPair() {
		hand.add(new Card('H', 7));
		hand.add(new Card('D', 7));
		hand.add(new Card('S', 9));
		assertEquals(5, ThreeCardLogic.evalHand(hand));
	}

	@Test
	void testEvalHandHighCard() {
		hand.add(new Card('H', 2));
		hand.add(new Card('D', 7));
		hand.add(new Card('S', 9));
		assertEquals(0, ThreeCardLogic.evalHand(hand));
	}

	@Test
	void testEvalHandNull() {
		assertEquals(0, ThreeCardLogic.evalHand(null));
	}

	@Test
	void testEvalHandInvalidSize() {
		hand.add(new Card('H', 2));
		hand.add(new Card('D', 7));
		assertEquals(0, ThreeCardLogic.evalHand(hand));
	}

	// evalPPWinnings Tests

	@Test
	void testEvalPPWinningsStraightFlush() {
		hand.add(new Card('H', 7));
		hand.add(new Card('H', 8));
		hand.add(new Card('H', 9));
		assertEquals(200, ThreeCardLogic.evalPPWinnings(hand, 5));
	}

	@Test
	void testEvalPPWinningsThreeOfAKind() {
		hand.add(new Card('H', 7));
		hand.add(new Card('D', 7));
		hand.add(new Card('S', 7));
		assertEquals(150, ThreeCardLogic.evalPPWinnings(hand, 5));
	}

	@Test
	void testEvalPPWinningsStraight() {
		hand.add(new Card('H', 3));
		hand.add(new Card('D', 4));
		hand.add(new Card('S', 5));
		assertEquals(30, ThreeCardLogic.evalPPWinnings(hand, 5));
	}

	@Test
	void testEvalPPWinningsFlush() {
		hand.add(new Card('H', 2));
		hand.add(new Card('H', 5));
		hand.add(new Card('H', 9));
		assertEquals(15, ThreeCardLogic.evalPPWinnings(hand, 5));
	}

	@Test
	void testEvalPPWinningsPair() {
		hand.add(new Card('H', 7));
		hand.add(new Card('D', 7));
		hand.add(new Card('S', 9));
		assertEquals(5, ThreeCardLogic.evalPPWinnings(hand, 5));
	}

	@Test
	void testEvalPPWinningsLoss() {
		hand.add(new Card('H', 2));
		hand.add(new Card('D', 7));
		hand.add(new Card('S', 9));
		assertEquals(-5, ThreeCardLogic.evalPPWinnings(hand, 5));
	}

	@Test
	void testEvalPPWinningsZeroBet() {
		hand.add(new Card('H', 2));
		hand.add(new Card('D', 7));
		hand.add(new Card('S', 9));
		assertEquals(0, ThreeCardLogic.evalPPWinnings(hand, 0));
	}

	// compareHands Tests

	@Test
	void testCompareHandsDealerWinsHighCard() {
		ArrayList<Card> dealer = new ArrayList<>();
		dealer.add(new Card('H', 10));
		dealer.add(new Card('D', 8));
		dealer.add(new Card('S', 6));

		ArrayList<Card> player = new ArrayList<>();
		player.add(new Card('H', 9));
		player.add(new Card('D', 7));
		player.add(new Card('S', 5));

		assertEquals(1, ThreeCardLogic.compareHands(dealer, player));
	}

	@Test
	void testCompareHandsPlayerWinsHighCard() {
		ArrayList<Card> dealer = new ArrayList<>();
		dealer.add(new Card('H', 9));
		dealer.add(new Card('D', 7));
		dealer.add(new Card('S', 5));

		ArrayList<Card> player = new ArrayList<>();
		player.add(new Card('H', 10));
		player.add(new Card('D', 8));
		player.add(new Card('S', 6));

		assertEquals(2, ThreeCardLogic.compareHands(dealer, player));
	}

	@Test
	void testCompareHandsTie() {
		ArrayList<Card> dealer = new ArrayList<>();
		dealer.add(new Card('H', 10));
		dealer.add(new Card('D', 8));
		dealer.add(new Card('S', 6));

		ArrayList<Card> player = new ArrayList<>();
		player.add(new Card('C', 10));
		player.add(new Card('C', 8));
		player.add(new Card('C', 6));

		assertEquals(0, ThreeCardLogic.compareHands(dealer, player));
	}

	@Test
	void testCompareHandsDealerWinsBetterHand() {
		ArrayList<Card> dealer = new ArrayList<>();
		dealer.add(new Card('H', 7));
		dealer.add(new Card('H', 8));
		dealer.add(new Card('H', 9)); // Straight Flush

		ArrayList<Card> player = new ArrayList<>();
		player.add(new Card('H', 7));
		player.add(new Card('D', 7));
		player.add(new Card('S', 7)); // Three of a Kind

		assertEquals(1, ThreeCardLogic.compareHands(dealer, player));
	}
}

