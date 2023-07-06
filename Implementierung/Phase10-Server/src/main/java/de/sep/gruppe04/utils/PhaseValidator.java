package de.sep.gruppe04.utils;

import de.sep.gruppe04.objects.Card;
import de.sep.gruppe04.objects.CardColor;
import de.sep.gruppe04.objects.CardNumber;
import de.sep.gruppe04.objects.CardType;
import de.sep.gruppe04.phase10shared.objects.Phase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PhaseValidator {
    /**
     * Validiert eine Liste an Karten für eine bestimme Phase
     * @param cards Die Liste an Karten, welche validiert werden sollen
     * @param phase Die Phase für die die Karten validiert werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    public static boolean validatePhase(List<Card> cards, Phase phase) {
        if (containsSkip(cards)) {
            return false;
        }

        return switch (phase) {
            case ONE -> checkPhaseOne(cards);
            case TWO -> checkPhaseTwo(cards);
            case THREE -> checkPhaseThree(cards);
            case FOUR -> checkPhaseFour(cards);
            case FIVE -> checkPhaseFive(cards);
            case SIX -> checkPhaseSix(cards);
            case SEVEN -> checkPhaseSeven(cards);
            case EIGHT -> checkPhaseEight(cards);
            case NINE -> checkPhaseNine(cards);
            case TEN -> checkPhaseTen(cards);
        };
    }

    /**
     * Überprüft, ob die Karten Phase 1 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseOne(List<Card> cards) {
        int tripletSize = 3;

        // Mindestens 6 Karten werden benötigt
        if (cards.size() < tripletSize + tripletSize) {
            return false;
        }

        // Ersten Drilling aus den Karten entfernen
        List<Card> triplet1 = extractMultiple(cards, tripletSize);

        for (Card card : triplet1) {
            cards.remove(card);
        }

        // Zweiten Drilling aus den Karten entfernen
        List<Card> triplet2 = extractMultiple(cards, tripletSize);

        for (Card card : triplet2) {
            cards.remove(card);
        }

        // Überprüfen, ob alle anderen Karten einen der beiden Werte haben
        if (triplet1.size() == tripletSize && triplet2.size() == tripletSize) {
            CardNumber[] numbersOfTriplets = new CardNumber[] {triplet1.get(0).number(), triplet2.get(0).number()};
            for (Card card : cards) {
                if (!Arrays.asList(numbersOfTriplets).contains(card.number()) && !card.type().equals(CardType.JOKER)) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    /**
     * Überprüft, ob die Karten Phase 2 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseTwo(List<Card> cards) {
        int tripletSize = 3;
        int sequenceSize = 4;

        // Mindestens 7 Karten benötigt
        if (cards.size() < tripletSize + sequenceSize) {
            return false;
        }

        // Drilling suchen
        List<Card> triplet = extractMultiple(cards, tripletSize);

        // Alle Karten außer dem Drilling betrachten
        for (Card card : triplet) {
            cards.remove(card);
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        // Restliche Karten müssen Wert des Drillings haben
        for (Card card : sequence) {
            cards.remove(card);
        }

        CardNumber tripletNumber = triplet.get(0).number();

        if (triplet.size() == tripletSize && sequence.size() == sequenceSize) {
            for (Card card : cards) {
                if (!card.number().equals(tripletNumber) && !card.type().equals(CardType.JOKER)) {
                    return false;
                }
            }

            return true;
        }

        return true;
    }

    /**
     * Überprüft, ob die Karten Phase 3 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseThree(List<Card> cards) {
        int quadrupleSize = 4;
        int sequenceSize = 4;

        // Mindestens 8 Karten benötigt
        if (cards.size() < quadrupleSize + sequenceSize) {
            return false;
        }

        // Vierling suchen
        List<Card> quadruple = extractMultiple(cards, quadrupleSize);

        // Alle Karten außer dem Vierling betrachten
        for (Card card : quadruple) {
            cards.remove(card);
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        // Restliche Karten müssen Wert des Vierlings haben
        for (Card card : sequence) {
            cards.remove(card);
        }

        CardNumber quadrupleNumber = quadruple.get(0).number();

        if (quadruple.size() == quadrupleSize && sequence.size() == sequenceSize) {
            for (Card card : cards) {
                if (!card.number().equals(quadrupleNumber) && !card.type().equals(CardType.JOKER)) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    /**
     * Überprüft, ob die Karten Phase 4 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseFour(List<Card> cards) {
        int sequenceSize = 7;

        // Mindestens 7 Karten benötigt
        if (cards.size() < sequenceSize) {
            return false;
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        return sequence.size() >= sequenceSize;
    }

    /**
     * Überprüft, ob die Karten Phase 5 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseFive(List<Card> cards) {
        int sequenceSize = 8;

        // Mindestens 8 Karten benötigt
        if (cards.size() < sequenceSize) {
            return false;
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        return sequence.size() >= sequenceSize;
    }

    /**
     * Überprüft, ob die Karten Phase 6 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseSix(List<Card> cards) {
        int sequenceSize = 9;

        // Mindestens 9 Karten benötigt
        if (cards.size() < sequenceSize) {
            return false;
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        return sequence.size() >= sequenceSize;
    }

    /**
     * Überprüft, ob die Karten Phase 7 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseSeven(List<Card> cards) {
        int quadrupleSize = 4;

        // Mindestens 8 Karten werden benötigt
        if (cards.size() < quadrupleSize + quadrupleSize) {
            return false;
        }

        // Ersten Vierling aus den Karten entfernen
        List<Card> quadruple1 = extractMultiple(cards, quadrupleSize);

        for (Card card : quadruple1) {
            cards.remove(card);
        }

        // Zweiten Vierling aus den Karten entfernen
        List<Card> quadruple2 = extractMultiple(cards, quadrupleSize);

        for (Card card : quadruple2) {
            cards.remove(card);
        }

        // Überprüfen, ob alle anderen Karten einen der beiden Werte haben
        if (quadruple1.size() == quadrupleSize && quadruple2.size() == quadrupleSize) {
            CardNumber[] numbersOfQuadruples = new CardNumber[] {quadruple1.get(0).number(), quadruple2.get(0).number()};
            for (Card card : cards) {
                if (!Arrays.asList(numbersOfQuadruples).contains(card.number()) && !card.type().equals(CardType.JOKER)) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    /**
     * Überprüft, ob die Karten Phase 8 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseEight(List<Card> cards) {
        int colorsSize = 7;

        // Mindestens 7 Karten werden benötigt
        if (cards.size() < colorsSize) {
            return false;
        }

        return checkSameColor(cards);
    }

    /**
     * Überprüft, ob die Karten Phase 9 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseNine(List<Card> cards) {
        int tupleSize = 2;
        int quintupleSize = 5;

        // Mindestens 7 Karten werden benötigt
        if (cards.size() < tupleSize + quintupleSize) {
            return false;
        }

        // Zwilling aus den Karten entfernen
        List<Card> tuple = extractMultiple(cards, tupleSize);

        for (Card card : tuple) {
            cards.remove(card);
        }

        // Fünfling aus den Karten entfernen
        List<Card> quintuple = extractMultiple(cards, quintupleSize);

        for (Card card : quintuple) {
            cards.remove(card);
        }

        // Überprüfen, ob alle anderen Karten einen der beiden Werte haben
        if (tuple.size() == tupleSize && quintuple.size() == quintupleSize) {
            CardNumber[] numbersOfMultiples = new CardNumber[] {tuple.get(0).number(), quintuple.get(0).number()};
            for (Card card : cards) {
                if (!Arrays.asList(numbersOfMultiples).contains(card.number())  && !card.type().equals(CardType.JOKER)) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    /**
     * Überprüft, ob die Karten Phase 10 erfüllen
     * @param cards die Karten, welche überprüft werden sollen
     * @return True, falls die Karten der Phase entsprechen
     */
    private static boolean checkPhaseTen(List<Card> cards) {
        int tripletSize = 3;
        int quintupleSize = 5;

        // Mindestens 7 Karten werden benötigt
        if (cards.size() < tripletSize + quintupleSize) {
            return false;
        }

        // Drilling aus den Karten entfernen
        List<Card> triplet = extractMultiple(cards, tripletSize);

        for (Card card : triplet) {
            cards.remove(card);
        }

        // Fünfling aus den Karten entfernen
        List<Card> quintuple = extractMultiple(cards, quintupleSize);

        for (Card card : quintuple) {
            cards.remove(card);
        }

        // Überprüfen, ob alle anderen Karten einen der beiden Werte haben
        if (triplet.size() == tripletSize && quintuple.size() == quintupleSize) {
            CardNumber[] numbersOfMultiples = new CardNumber[] {triplet.get(0).number(), quintuple.get(0).number()};
            for (Card card : cards) {
                if (!Arrays.asList(numbersOfMultiples).contains(card.number()) && !card.type().equals(CardType.JOKER)) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    /**
     * Extrahiert einen Vielling aus einer Liste von Karten
     * @param cards Die Liste an Karten
     * @param multiple Die Zahl, aus wie vielen Karten der Vielling besteht
     * @return den extrahierten Vielling
     */
    private static List<Card> extractMultiple(List<Card> cards, int multiple) {
        for (CardNumber n : CardNumber.values()) {
            List<Card> cardsWithSameNumber = cards.stream().filter(card -> card.number().equals(n)).toList();

            if (cardsWithSameNumber.size() >= multiple) {
                return cardsWithSameNumber.subList(0, multiple);
            } else {
                List<Card> cardsWithSameNumberWithJoker = cards.stream().filter(card -> card.number().equals(n) || card.type().equals(CardType.JOKER)).toList();

                if (cardsWithSameNumberWithJoker.size() >= multiple) {
                    return cardsWithSameNumber.subList(0, multiple);
                }
            }
        }
        return new ArrayList<>();
    }

    /**
     * Extrahiert eine Folge aus einer Liste von Karten
     * @param cards Die Liste an Karten
     * @param lengthOfSequence Die Länge der Folge
     * @return die extrahierte Folge
     */
    private static List<Card> extractSequence(List<Card> cards, int lengthOfSequence) {
        // TODO: JOKER einbauen
        Card smallest = new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWELVE);

        for (Card card : cards) {
            if (card.number().isLess(smallest.number())) {
                smallest = card;
            }
        }

        // Folge ermitteln
        List<Card> sequence = new ArrayList<>();
        sequence.add(smallest);

        for (int i = 0; i < cards.size(); i++) {
            for (Card card : cards) {
                if (smallest.number().isPrevTo(card.number())) {
                    smallest = card;
                    sequence.add(card);
                    break;
                }
            }
        }

        if (sequence.size() >= lengthOfSequence) {
            return sequence;
        }

        return new ArrayList<>();
    }

    /**
     * Überprüft, ob alle Karten dieselbe Farbe haben
     * @param cards Die Liste an Karten
     * @return True, falls alle Karten dieselbe Farbe haben
     */
    private static boolean checkSameColor(List<Card> cards) {
        CardColor color = cards.get(0).color();

        for (Card card : cards) {
            if (!card.color().equals(color) || !card.type().equals(CardType.JOKER)) {
                return false;
            }
        }

        return true;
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
