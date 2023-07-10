package de.sep.gruppe04.utils;

import de.sep.gruppe04.objects.AppendType;
import de.sep.gruppe04.objects.Card;
import de.sep.gruppe04.objects.CardType;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.util.ArrayList;
import java.util.List;

public class PhaseValidator {
    /**
     * Validiert eine Liste an Karten für eine bestimme Phase
     *
     * @param phasePart1 Die Liste an Karten, welche validiert werden sollen und den ersten Teil einer Phase repräsentiert
     * @param phasePart2 Die Liste an Karten, welche validiert werden sollen und den zweiten Teil einer Phase repräsentiert
     * @param phase      Die Phase für die die Karten validiert werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    public static boolean validatePhase(List<Card> phasePart1, List<Card> phasePart2, Phase phase) {
        if (containsSkip(phasePart1) || containsSkip(phasePart2)) {
            return false;
        }

        return switch (phase) {
            case ONE ->
                    phasePart1.size() >= 3 && phasePart2.size() >= 3 && checkForSameNumber(phasePart1) && checkForSameNumber(phasePart2);
            case TWO ->
                    phasePart1.size() >= 3 && phasePart2.size() >= 4 && checkForSameNumber(phasePart1) && checkSequence(phasePart2);
            case THREE ->
                    phasePart1.size() >= 4 && phasePart2.size() >= 4 && checkForSameNumber(phasePart1) && checkSequence(phasePart2);
            case FOUR -> phasePart1.size() >= 7 && phasePart2.isEmpty() && checkSequence(phasePart1);
            case FIVE -> phasePart1.size() >= 8 && phasePart2.isEmpty() && checkSequence(phasePart1);
            case SIX -> phasePart1.size() >= 9 && phasePart2.isEmpty() && checkSequence(phasePart1);
            case SEVEN ->
                    phasePart1.size() >= 4 && phasePart2.size() >= 4 && checkForSameNumber(phasePart1) && checkForSameNumber(phasePart2);
            case EIGHT -> phasePart1.size() >= 7 && phasePart2.isEmpty() && checkSameColor(phasePart1);
            case NINE ->
                    phasePart1.size() >= 5 && phasePart2.size() >= 2 && checkForSameNumber(phasePart1) && checkForSameNumber(phasePart2);
            case TEN ->
                    phasePart1.size() >= 5 && phasePart2.size() >= 3 && checkForSameNumber(phasePart1) && checkForSameNumber(phasePart2);
        };
    }

    public static Result<AppendType> appendToPhase(List<Card> phasePart1, List<Card> phasePart2, Phase phase, Card cardToAppend, boolean appendToPart1, boolean appendToFront) {
        if (containsSkip(phasePart1) || containsSkip(phasePart2) || cardToAppend.type().equals(CardType.SKIP)) {
            return new Result<>("Die Phase enthält eine Aussetzen-Karte");
        }

        List<Card> phaseToAppendTo = appendToPart1 ? new ArrayList<>(phasePart1) : new ArrayList<>(phasePart2);

        return switch (phase) {
            case ONE, SEVEN, NINE, TEN -> appendToMultiple(phaseToAppendTo, cardToAppend, appendToFront);
            case TWO, THREE -> {
                if (appendToPart1) {
                    yield appendToMultiple(phaseToAppendTo, cardToAppend, appendToFront);
                } else {
                    yield appendToSequence(phaseToAppendTo, cardToAppend, appendToFront);
                }
            }
            case FOUR, FIVE, SIX -> appendToSequence(phaseToAppendTo, cardToAppend, appendToFront);
            case EIGHT -> appendToSameColor(phaseToAppendTo, cardToAppend, appendToFront);
        };
    }

    private static boolean checkForSameNumber(List<Card> phase) {
        for (Card card : phase) {
            if (card.type().equals(CardType.NUMBER_CARD)) {
                for (Card otherCard : phase) {
                    if (otherCard.type().equals(CardType.NUMBER_CARD) && otherCard.number().getValue() != card.number().getValue()) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private static boolean checkSequence(List<Card> phase) {
        int start = 0;
        int startIndex = 0;

        for (int i = 0; i < phase.size(); i++) {
            if (phase.get(i).type().equals(CardType.NUMBER_CARD)) {
                start = phase.get(i).number().getValue();
                startIndex = i;
                break;
            }
        }

        // Sequenz besteht nur aus Jokern oder aus max einer Zahlkarte
        if (start == 0 || startIndex + 1 == phase.size()) {
            return true;
        }

        int current = start;

        for (int i = startIndex + 1; i < phase.size(); i++) {
            if (phase.get(i).type().equals(CardType.JOKER) || phase.get(i).number().getValue() - current == 1) {
                current++;
            } else {
                return false;
            }
        }

        return true;
    }

    private static boolean checkSameColor(List<Card> phase) {
        for (Card card : phase) {
            if (card.type().equals(CardType.NUMBER_CARD)) {
                for (Card otherCard : phase) {
                    if (otherCard.type().equals(CardType.NUMBER_CARD) && !otherCard.color().equals(card.color())) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private static Result<AppendType> appendToMultiple(List<Card> phaseToAppendTo, Card cardToAppend, boolean appendToFront) {
        phaseToAppendTo.add(appendToFront ? 0 : phaseToAppendTo.size(), cardToAppend);

        if (checkForSameNumber(phaseToAppendTo)) {
            return new Result<>(AppendType.MULTIPLE);
        } else {
            return new Result<>("Karte hat nicht die selbe Zahl, wie Karten in der Phase");
        }
    }

    private static Result<AppendType> appendToSequence(List<Card> phaseToAppendTo, Card cardToAppend, boolean appendToFront) {
        phaseToAppendTo.add(appendToFront ? 0 : phaseToAppendTo.size(), cardToAppend);

        if (checkSequence(phaseToAppendTo)) {
            return new Result<>(appendToFront ? AppendType.SEQUENCE_FIRST : AppendType.SEQUENCE_END);
        } else {
            return new Result<>("Karte, kann weder am Anfang noch am Ende der Sequenz angedockt werden");
        }
    }

    private static Result<AppendType> appendToSameColor(List<Card> phaseToAppendTo, Card cardToAppend, boolean appendToFront) {
        phaseToAppendTo.add(appendToFront ? 0 : phaseToAppendTo.size(), cardToAppend);

        if (checkSameColor(phaseToAppendTo)) {
            return new Result<>(AppendType.COLOR);
        } else {
            return new Result<>("Karte hat nicht die selbe Farbe, wie Karten in der Phase");
        }
    }

    private static boolean containsSkip(List<Card> cards) {
        for (Card card : cards) {
            if (card.type().equals(CardType.SKIP)) {
                return true;
            }
        }

        return false;
    }
}
