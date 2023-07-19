package de.sep.gruppe04.utils;

import de.sep.gruppe04.objects.*;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Result;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PhaseValidatorTest {
    @Test
    void validateSkip() {
        // Given
        List<Card> part1 = List.of((new Card(CardType.SKIP, null, null)));
        List<Card> part2 = new ArrayList<>();

        List<Card> part1Alt = new ArrayList<>();
        ;
        List<Card> part2Alt = List.of((new Card(CardType.SKIP, null, null)));

        // When
        boolean result1 = PhaseValidator.validatePhase(part1, part2, Phase.ONE);
        boolean result2 = PhaseValidator.validatePhase(part1Alt, part2Alt, Phase.ONE);

        // Then
        assertFalse(result1);
        assertFalse(result2);
    }

    @Test
    void testPhase1Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        part2.add(new Card(CardType.JOKER, null, null));

        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.ONE);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase1Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        List<Card> run4part1 = new ArrayList<>();
        List<Card> run4part2 = new ArrayList<>();
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ELEVEN));

        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.ONE);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.ONE);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.ONE);
        boolean result4 = PhaseValidator.validatePhase(run4part1, run4part2, Phase.ONE);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
        assertFalse(result4);
    }

    @Test
    void testPhase2Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        part2.add(new Card(CardType.JOKER, null, null));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.TWO);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase2Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        List<Card> run4part1 = new ArrayList<>();
        List<Card> run4part2 = new ArrayList<>();
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.NINE));

        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.TWO);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.TWO);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.TWO);
        boolean result4 = PhaseValidator.validatePhase(run4part1, run4part2, Phase.TWO);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
        assertFalse(result4);
    }

    @Test
    void testPhase3Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.JOKER, null, null));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        part2.add(new Card(CardType.JOKER, null, null));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        part2.add(new Card(CardType.JOKER, null, null));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.THREE);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase3Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        List<Card> run4part1 = new ArrayList<>();
        List<Card> run4part2 = new ArrayList<>();
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part2.add(new Card(CardType.JOKER, null, null));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.NINE));

        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.THREE);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.THREE);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.THREE);
        boolean result4 = PhaseValidator.validatePhase(run4part1, run4part2, Phase.THREE);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
        assertFalse(result4);
    }

    @Test
    void testPhase4Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.JOKER, null, null));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE));
        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.FOUR);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase4Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.JOKER, null, null));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run2part1.add(new Card(CardType.JOKER, null, null));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE));
        run2part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.JOKER, null, null));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.NINE));


        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.FOUR);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.FOUR);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.FOUR);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
    }

    @Test
    void testPhase5Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.JOKER, null, null));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE));
        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.FIVE);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase5Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.JOKER, null, null));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run2part1.add(new Card(CardType.JOKER, null, null));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE));
        run2part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.JOKER, null, null));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.NINE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWELVE));


        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.FIVE);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.FIVE);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.FIVE);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
    }

    @Test
    void testPhase6Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.JOKER, null, null));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE));
        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.SIX);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase6Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.JOKER, null, null));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run2part1.add(new Card(CardType.JOKER, null, null));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE));
        run2part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.JOKER, null, null));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.NINE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWELVE));


        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.SIX);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.SIX);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.SIX);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
    }

    @Test
    void testPhase7Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.JOKER, null, null));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.SEVEN);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase7Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));

        List<Card> run4part1 = new ArrayList<>();
        List<Card> run4part2 = new ArrayList<>();
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ELEVEN));

        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.SEVEN);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.SEVEN);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.SEVEN);
        boolean result4 = PhaseValidator.validatePhase(run4part1, run4part2, Phase.SEVEN);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
        assertFalse(result4);
    }

    @Test
    void testPhase8Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        part1.add(new Card(CardType.JOKER, null, null));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TEN));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.ONE));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        part1.add(new Card(CardType.JOKER, null, null));

        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.EIGHT);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase8Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        run1part1.add(new Card(CardType.JOKER, null, null));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.JOKER, null, null));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.ONE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        run2part1.add(new Card(CardType.JOKER, null, null));
        run2part2.add(new Card(CardType.JOKER, null, null));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWELVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TEN));

        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.EIGHT);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.EIGHT);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.EIGHT);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
    }

    @Test
    void testPhase9Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part1.add(new Card(CardType.JOKER, null, null));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.NINE);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase9Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        List<Card> run4part1 = new ArrayList<>();
        List<Card> run4part2 = new ArrayList<>();
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TEN));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.NINE);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.NINE);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.NINE);
        boolean result4 = PhaseValidator.validatePhase(run4part1, run4part2, Phase.NINE);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
        assertFalse(result4);
    }

    @Test
    void testPhase10Valid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part1.add(new Card(CardType.JOKER, null, null));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        // When
        boolean result = PhaseValidator.validatePhase(part1, part2, Phase.TEN);

        // Then
        assertTrue(result);
    }

    @Test
    void testPhase10Invalid() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));

        List<Card> run4part1 = new ArrayList<>();
        List<Card> run4part2 = new ArrayList<>();
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TEN));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TEN));

        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.TEN);
        boolean result2 = PhaseValidator.validatePhase(run2part1, run2part2, Phase.TEN);
        boolean result3 = PhaseValidator.validatePhase(run3part1, run3part2, Phase.TEN);
        boolean result4 = PhaseValidator.validatePhase(run4part1, run4part2, Phase.TEN);

        // Then
        assertFalse(result1);
        assertFalse(result2);
        assertFalse(result3);
        assertFalse(result4);
    }

    @Test
    void checkSequenceEdgeCase() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.JOKER, null, null));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();

        // When
        boolean result1 = PhaseValidator.validatePhase(run1part1, run1part2, Phase.FOUR);
        Result<AppendType> result2 = PhaseValidator.appendToPhase(run2part1, run2part2, Phase.FOUR, new Card(CardType.JOKER, null, null), false, false);

        // Then
        assertTrue(result1);
        assertTrue(result2.isSuccess());
    }

    @Test
    void appendSkip() {
        // Given
        List<Card> run1part1 = List.of((new Card(CardType.SKIP, null, null)));
        List<Card> run1part2 = new ArrayList<>();

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = List.of(new Card(CardType.SKIP, null, null));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = List.of(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.ONE));

        // When
        Result<AppendType> result1 = PhaseValidator.appendToPhase(run1part1, run1part2, Phase.ONE, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TEN), false, false);
        Result<AppendType> result2 = PhaseValidator.appendToPhase(run2part1, run2part2, Phase.ONE, new Card(CardType.JOKER, null, null), false, false);
        Result<AppendType> result3 = PhaseValidator.appendToPhase(run3part1, run3part2, Phase.ONE, new Card(CardType.SKIP, null, null), false, false);

        // Then
        assertFalse(result1.isSuccess());
        assertFalse(result2.isSuccess());
        assertFalse(result3.isSuccess());
        assertEquals("Die Phase enthält eine Aussetzen-Karte", result1.getError());
        assertEquals("Die Phase enthält eine Aussetzen-Karte", result2.getError());
        assertEquals("Die Phase enthält eine Aussetzen-Karte", result3.getError());
    }

    @Test
    void appendToMultiples() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run1part2.add(new Card(CardType.JOKER, null, null));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run2part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part2.add(new Card(CardType.JOKER, null, null));
        run2part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run3part1.add(new Card(CardType.JOKER, null, null));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        List<Card> run4part1 = new ArrayList<>();
        List<Card> run4part2 = new ArrayList<>();
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run4part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run4part1.add(new Card(CardType.JOKER, null, null));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        run4part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));

        // When
        Result<AppendType> result1 = PhaseValidator.appendToPhase(run1part1, run1part2, Phase.ONE, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE), false, false);
        Result<AppendType> result2 = PhaseValidator.appendToPhase(run2part1, run2part2, Phase.SEVEN, new Card(CardType.JOKER, null, null), false, true);
        Result<AppendType> result3 = PhaseValidator.appendToPhase(run3part1, run3part2, Phase.NINE, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE), false, false);
        Result<AppendType> result4 = PhaseValidator.appendToPhase(run4part1, run4part2, Phase.TEN, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO), true, true);

        // Then
        assertTrue(result1.isSuccess());
        assertTrue(result2.isSuccess());
        assertTrue(result3.isSuccess());
        assertTrue(result4.isSuccess());
    }

    @Test
    void appendToMultipleInvalid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        part2.add(new Card(CardType.JOKER, null, null));


        // When
        Result<AppendType> result = PhaseValidator.appendToPhase(part1, part2, Phase.ONE, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SIX), false, false);

        // Then
        assertFalse(result.isSuccess());
        assertEquals("Karte hat nicht die selbe Zahl, wie Karten in der Phase", result.getError());
    }

    @Test
    void appendToSequences() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.JOKER, null, null));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run2part1.add(new Card(CardType.JOKER, null, null));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE));

        List<Card> run3part1 = new ArrayList<>();
        List<Card> run3part2 = new ArrayList<>();
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run3part1.add(new Card(CardType.JOKER, null, null));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));
        run3part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE));

        // When
        Result<AppendType> result1 = PhaseValidator.appendToPhase(run1part1, run1part2, Phase.FOUR, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE), true, false);
        Result<AppendType> result2 = PhaseValidator.appendToPhase(run2part1, run2part2, Phase.FIVE, new Card(CardType.JOKER, null, null), true, true);
        Result<AppendType> result3 = PhaseValidator.appendToPhase(run3part1, run3part2, Phase.SIX, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TEN), false, false);

        // Then
        assertTrue(result1.isSuccess());
        assertTrue(result2.isSuccess());
        assertTrue(result3.isSuccess());
    }

    @Test
    void appendToSequenceInvalid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.JOKER, null, null));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FOUR));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SIX));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.EIGHT));

        // When
        Result<AppendType> result = PhaseValidator.appendToPhase(part1, part2, Phase.FOUR, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN), true, false);

        // Then
        assertFalse(result.isSuccess());
        assertEquals("Karte, kann weder am Anfang noch am Ende der Sequenz angedockt werden", result.getError());
    }

    @Test
    void appendToColor() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        part1.add(new Card(CardType.JOKER, null, null));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TEN));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.ONE));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        part1.add(new Card(CardType.JOKER, null, null));

        // When
        Result<AppendType> result = PhaseValidator.appendToPhase(part1, part2, Phase.EIGHT, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.NINE), true, false);

        // Then
        assertTrue(result.isSuccess());
    }

    @Test
    void appendToColorInvalid() {
        // Given
        List<Card> part1 = new ArrayList<>();
        List<Card> part2 = new ArrayList<>();
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        part1.add(new Card(CardType.JOKER, null, null));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TEN));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.ONE));
        part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        part1.add(new Card(CardType.JOKER, null, null));

        // When
        Result<AppendType> result = PhaseValidator.appendToPhase(part1, part2, Phase.EIGHT, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.NINE), true, true);

        // Then
        assertFalse(result.isSuccess());
        assertEquals("Karte hat nicht die selbe Farbe, wie Karten in der Phase", result.getError());
    }

    @Test
    void appendToMixture() {
        // Given
        List<Card> run1part1 = new ArrayList<>();
        List<Card> run1part2 = new ArrayList<>();
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        run1part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        run1part2.add(new Card(CardType.JOKER, null, null));
        run1part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        List<Card> run2part1 = new ArrayList<>();
        List<Card> run2part2 = new ArrayList<>();
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        run2part1.add(new Card(CardType.JOKER, null, null));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run2part1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        run2part2.add(new Card(CardType.JOKER, null, null));
        run2part2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.SIX));
        run2part2.add(new Card(CardType.JOKER, null, null));
        run2part2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.EIGHT));

        // When
        Result<AppendType> result1 = PhaseValidator.appendToPhase(run1part1, run1part2, Phase.TWO, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO), true, false);
        Result<AppendType> result2 = PhaseValidator.appendToPhase(run2part1, run2part2, Phase.THREE, new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FOUR), false, true);

        // Then
        assertTrue(result1.isSuccess());
        assertTrue(result2.isSuccess());
    }
}
