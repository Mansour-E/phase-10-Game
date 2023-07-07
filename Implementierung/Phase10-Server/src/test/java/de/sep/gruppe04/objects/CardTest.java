package de.sep.gruppe04.objects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CardTest {
    @Test
    void equalsTest() {
        // Given
        Card card1 = new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FOUR);
        Card card2 = new Card(CardType.JOKER, null, null);
        Card otherCard1 = new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FOUR);
        Card otherCard2 = new Card(CardType.JOKER, null, null);

        // When
        boolean result1 = card1.equals(otherCard1);
        boolean result2 = card2.equals(otherCard2);

        // Then
        assertTrue(result1);
        assertTrue(result2);
    }

    @Test
    void equalsTestWithNull() {
        // Given
        Card card = new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FOUR);

        // When
        boolean result = card.equals(null);

        // Then
        assertFalse(result);
    }

    @Test
    void equalsTestWithOtherObject() {
        // Given
        Card card = new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FOUR);

        // When
        boolean result = card.equals(new Object());

        // Then
        assertFalse(result);
    }

    @Test
    void equalsTestWithDifferentCards() {
        // Given
        Card card1 = new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FOUR);
        Card card2 = new Card(CardType.JOKER, null, null);
        Card card3 = new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FOUR);
        Card card4 = new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.NINE);

        // When
        boolean result1 = card1.equals(card2);
        boolean result2 = card2.equals(card3);
        boolean result3 = card3.equals(card4);
        boolean result4 = card1.equals(card3);
        boolean result5 = card1.equals(card4);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
        assertFalse(result4);
        assertFalse(result5);
    }

    @Test
    void valueTest() {
        // Given
        Card card1 = new Card(CardType.JOKER, null, null);
        Card card2 = new Card(CardType.SKIP, null, null);
        Card card3 = new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.ELEVEN);
        Card card4 = new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE);


        // When
        int value1 = card1.getValue();
        int value2 = card2.getValue();
        int value3 = card3.getValue();
        int value4 = card4.getValue();

        // Then
        assertEquals(20, value1);
        assertEquals(15, value2);
        assertEquals(10, value3);
        assertEquals(5, value4);
    }
}
