package de.sep.gruppe04.objects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CardNumberTest {
    @Test
    void getPath() {
        assertEquals("one.png", CardNumber.ONE.getPath());
        assertEquals("four.png", CardNumber.FOUR.getPath());
        assertEquals("seven.png", CardNumber.SEVEN.getPath());
        assertEquals("ten.png", CardNumber.TEN.getPath());
    }

    @Test
    void fromPath() {
        //When
        CardNumber number = CardNumber.fromPath("eleven.png");

        // Then
        assertEquals(CardNumber.ELEVEN, number);
    }

    @Test
    void fromPathInvalidPath() {
        //When
        CardNumber number = CardNumber.fromPath("noNumber");

        // Then
        assertNull(number);
    }

    @Test
    void getValue() {
        assertEquals(2, CardNumber.TWO.getValue());
        assertEquals(5, CardNumber.FIVE.getValue());
        assertEquals(8, CardNumber.EIGHT.getValue());
        assertEquals(11, CardNumber.ELEVEN.getValue());
    }

    @Test
    void isLess() {
        // Given
        CardNumber firstNumber = CardNumber.FIVE;

        // When
        boolean result1 = firstNumber.isLess(CardNumber.ELEVEN);
        boolean result2 = firstNumber.isLess(CardNumber.SIX);
        boolean result3 = firstNumber.isLess(CardNumber.NINE);

        // Then
        assertTrue(result1);
        assertTrue(result2);
        assertTrue(result3);
    }

    @Test
    void isLessFalse() {
        // Given
        CardNumber firstNumber = CardNumber.FIVE;

        // When
        boolean result1 = firstNumber.isLess(CardNumber.THREE);
        boolean result2 = firstNumber.isLess(CardNumber.TWO);
        boolean result3 = firstNumber.isLess(CardNumber.FOUR);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
    }

    @Test
    void isPrev() {
        // Given
        CardNumber firstNumber = CardNumber.FIVE;

        // When
        boolean result = firstNumber.isPrevTo(CardNumber.SIX);

        // Then
        assertTrue(result);
    }

    @Test
    void isPrevFalse() {
        // Given
        CardNumber firstNumber = CardNumber.FIVE;

        // When
        boolean result1 = firstNumber.isPrevTo(CardNumber.SEVEN);
        boolean result2 = firstNumber.isPrevTo(CardNumber.FOUR);

        // Then
        assertFalse(result1);
        assertFalse(result2);
    }
}
