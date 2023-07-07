package de.sep.gruppe04.objects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class CardTypeTest {
    @Test
    void getPath() {
        assertEquals("joker.png", CardType.JOKER.getPath());
        assertEquals("skip.png", CardType.SKIP.getPath());
        assertEquals("number/", CardType.NUMBER_CARD.getPath());
    }

    @Test
    void fromPath() {
        //When
        CardType type = CardType.fromPath("joker.png");

        // Then
        assertEquals(CardType.JOKER, type);
    }

    @Test
    void fromPathInvalidPath() {
        //When
        CardType type = CardType.fromPath("noCard");

        // Then
        assertNull(type);
    }
}
