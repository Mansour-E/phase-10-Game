package de.sep.gruppe04.objects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class CardColorTest {
    @Test
    void getPath() {
        assertEquals("red/", CardColor.RED.getPath());
        assertEquals("green/", CardColor.GREEN.getPath());
        assertEquals("purple/", CardColor.PURPLE.getPath());
        assertEquals("yellow/", CardColor.YELLOW.getPath());
    }

    @Test
    void fromPath() {
        //When
        CardColor color = CardColor.fromPath("green/");

        // Then
        assertEquals(CardColor.GREEN, color);
    }

    @Test
    void fromPathInvalidPath() {
        //When
        CardColor color = CardColor.fromPath("noColor");

        // Then
        assertNull(color);
    }
}
