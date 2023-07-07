package de.sep.gruppe04.objects;

public class Bot extends Player{
import de.sep.gruppe04.phase10shared.objects.Phase;

import java.util.ArrayList;
import java.util.List;

import static de.sep.gruppe04.objects.CardColor.*;
/**
 * Die Class "Bot" steht für den Bot-Spieler (nicht menschlicher Spieler) im Phase10
 * Der Bot-Spieler kann die Spielregeln simulieren und Entscheidungen auf der aktuellen Spielzustands treffen
 * Bot erbt von Class "Player"
 */
public class Bot extends Player {
    private final boolean isHard;
    private ServerGameRoom gameRoom;
    private int botStupidChance;

    /**
     * Erstellt einen neuen Bot
     * @param username Name des Bots
     * @param isHard Schwierigkeitslevel
     */
    public Bot(String username, boolean isHard) {
        super(username, true);

        this.isHard = isHard;
        this.botStupidChance = 50; // Wahrscheinlichkeit in %, dass der leichte Bot nur eine Karte aufnimmt und abwirft
    }

    /**
     * Legt den Spielraum, in dem sich dieser Bot befindet fest
     * @param gameRoom Der Spielraum des Bots
     */
    public void setGameRoom(ServerGameRoom gameRoom) {
        this.gameRoom = gameRoom;
    }

    /**
     * Lässt den Bot seinen Zug durchführen
     */

    public void doTurn() {
        int random = (int) (Math.random() * 100);

        if (isHard || random >= botStupidChance) {
            doTurnHard();
        }
        else {
            doTurnEasy();
        }
    }

    /**
     * Zieht eine Karte vom Aufnahmestapel und wirft eine zufaellige Karte ab (leichter Bot)
     */
    void doTurnEasy() {
        gameRoom.drawCard(username, false);
        discard();
    }

    /**
     * Betrachtet Ablagestapel zum Aufnehmen und spielt ggf. Phasen aus (schwerer Bot)
     */
    public void doTurnHard() {

        List<Card> hand = this.getHand();
        List<List<Card>> ownPhase = this.getPhase();
        Phase currentPhase = this.getCurrentPhase();

        // falls Phase bereits ausgelegt, ziehe vom Aufnahmestapel und versuche, anzulegen
        if (!ownPhase.isEmpty()) {
            gameRoom.drawCard(username, false);
            tryToDock();
            gameRoom.discardCard(username, hand.get(0), null);
        }
        // sonst betrachte auch Ablagestapel und versuche, Phase auszuspielen
        else {
            switch (currentPhase) {
                case ONE -> doTurnMultipleMultiple(hand, 3, 3);
                case TWO -> doTurnMultipleSequence(hand, 3, 4);
                case THREE -> doTurnMultipleSequence(hand, 4, 4);
                case FOUR -> doTurnSequence(hand, 7);
                case FIVE -> doTurnSequence(hand, 8);
                case SIX -> doTurnSequence(hand, 9);
                case SEVEN -> doTurnMultipleMultiple(hand, 4, 4);
                case EIGHT -> doTurnSameColor(hand, 7);
                case NINE -> doTurnMultipleMultiple(hand, 5, 2);
                case TEN -> doTurnMultipleMultiple(hand, 5, 3);
            }
        }
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 3 aus (1 Vierling + 1 Viererfolge)
     * @param hand Die Handkarten des Bots
     * @param multipleCount Die geforderte Anzahl des ersten Viellings
     * @param sequenceLength Die geforderte Laenge der Folge
     */
    private void doTurnMultipleSequence(List<Card> hand, int multipleCount, int sequenceLength) {

        List<Card> multiple = null;
        List<Card> sequence = null;

        List<List<Card>> phase = null;

        // Viellinge finden
        for (int i = multipleCount; i > 0; i--) {
            if (!extractMultiple(hand, i).isEmpty()) {
                multiple = extractMultiple(hand, i);
            }
        }

        for (Card card: multiple) {
            hand.remove(card);
        }

        for (int i = sequenceLength; i > 0; i--) {
            if (!extractSequence(hand, i).isEmpty()) {
                sequence = extractSequence(hand, i);
            }
        }

        // Ausspielen, falls Phase bereits vollstaendig
        if (multiple.size() == multipleCount && sequence.size() == sequenceLength) {
            gameRoom.drawCard(username, false);
            phase.add(multiple);
            phase.add(sequence);
            gameRoom.playPhase(username, phase);
            tryToDock();
            discard();
        }
        else {
            // falls Karte auf Ablagestapel die gleiche Zahl wie die Viellinge auf der Hand, ziehe diese
            gameRoom.drawCard(username, (multiple.size() < 4 && multiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number())
                    || ((sequence.size() < 4 && (sequence.get(0).number().isSuccTo(gameRoom.getTopCardFromDiscardPile().number()) ||
                    sequence.get(sequence.size() - 1).number().isPrevTo(gameRoom.getTopCardFromDiscardPile().number())))));

            // Handkarten aktualisieren
            hand = this.getHand();

            // Viellinge finden
            for (int i = 4; i > 0; i--) {
                if (!extractMultiple(hand, i).isEmpty()) {
                    multiple = extractMultiple(hand, i);
                }
            }

            for (Card card: multiple) {
                hand.remove(card);
            }

            for (int i = 4; i > 0; i--) {
                if (!extractSequence(hand, i).isEmpty()) {
                    sequence = extractSequence(hand, i);
                }
            }

            // falls passende Karte gezogen, Phase ausspielen
            if (multiple.size() == 4 && sequence.size() == 4) {
                phase.add(multiple);
                phase.add(sequence);
                gameRoom.playPhase(username, phase);
                tryToDock();
                discard();
            }
            // sonst Karte abwerfen
            else {
                for (Card card: sequence) {
                    hand.remove(card);
                }
                // kein Anlegen, da Phase noch nicht ausgespielt
                discard();
            }
        }



    }

    /**
     * Fuehrt einen Zug angepasst auf Phasen mit einer Zahlenfolge durch
     * @param hand Die Handkarten des Bots
     * @param sequenceLength Die geforderte Laenge der Folge
     */
    private void doTurnSequence(List<Card> hand, int sequenceLength) {

        List<Card> longestSequence;

        List<List<Card>> phase = null;

        // Karte ziehen:
        // bestimme laengste Sequenz, falls Leange der Phase entspricht, lege sie aus
        // falls oberste Karte auf Ablagestapel an die unvollstaendige Sequenz passt, ziehe diese
        // sonst ziehe vom Aufnahmestapel
        for (int i = sequenceLength; i > 0; i--) {
            longestSequence = extractSequence(hand, i);
            if (!longestSequence.isEmpty()) {
                if (longestSequence.size() == sequenceLength) {
                    gameRoom.drawCard(username, false);
                    phase.add(longestSequence);
                    gameRoom.playPhase(username, phase);
                    tryToDock();
                } else {
                    // warten?
                    gameRoom.drawCard(username, longestSequence.get(0).number().isSuccTo(gameRoom.getTopCardFromDiscardPile().number()) ||
                            longestSequence.get(longestSequence.size() - 1).number().isPrevTo(gameRoom.getTopCardFromDiscardPile().number()));

                    // Handkarten aktualisieren
                    hand = this.getHand();

                    // falls aufgenommene Karte die Folge vervollstaendigt, spiele sie aus
                    longestSequence = extractSequence(hand, sequenceLength);
                    if (longestSequence.size() == sequenceLength) {
                        phase.add(longestSequence);
                        gameRoom.playPhase(username, phase);
                        tryToDock();
                    }
                    // sonst Karte abwerfen
                    else {
                        // laengste Folge entfernen, uebrig bleiben "nutzlose" Karten
                        for (Card card: longestSequence) {
                            hand.remove(card);
                        }
                        // kein Anlegen, da Phase noch nicht ausgespielt
                    }
                }
                discard();
                break;
            }
            hand = this.getHand();
        }
    }

    /**
     * Fuehrt einen Zug angepasst auf Phasen mit Karten einer Farbe durch
     * @param hand Die Handkarten des Bots
     * @param colorCount Die geforderte Anzahl der Karten einer Farbe
     */
    private void doTurnSameColor(List<Card> hand, int colorCount) {

        // ermittle die meisten Karten einer Farbe auf der Hand
        List<Card> mostCardsOfSameColor = extractColor(hand);

        List<List<Card>> phase = null;

        // Ausspielen, falls Phase bereits vollstaendig
        if (mostCardsOfSameColor.size() >= colorCount) {
            gameRoom.drawCard(username, false);
            phase.add(mostCardsOfSameColor.subList(0, colorCount - 1));
            gameRoom.playPhase(username, phase);
            tryToDock();
            discard();
        }
        else {
            // falls Karte auf Ablagestapel die gleiche Farbe wie die meisten Handkarten, ziehe diese
            gameRoom.drawCard(username, mostCardsOfSameColor.get(0).color() == gameRoom.getTopCardFromDiscardPile().color());

            // Handkarten aktualisieren
            hand = this.getHand();
            mostCardsOfSameColor = extractColor(hand);

            // falls passende Karte gezogen, Phase ausspielen
            if (mostCardsOfSameColor.size() >= colorCount) {
                phase.add(mostCardsOfSameColor.subList(0, colorCount - 1));
                gameRoom.playPhase(username, phase);
                tryToDock();
                discard();
            }
            // sonst Karte abwerfen
            else {
                // laengste Folge entfernen, uebrig bleiben "nutzlose" Karten
                for (Card card: mostCardsOfSameColor) {
                    hand.remove(card);
                }
                // kein Anlegen, da Phase noch nicht ausgespielt
                discard();
            }
        }
    }

    /**
     * Fuehrt einen Zug angepasst auf Phasen mit zwei Viellingen durch (1, 9, 10)
     * @param hand Die Handkarten des Bots
     * @param multiple1 Die geforderte Anzahl des ersten Viellings
     * @param multiple2 Die geforderte Anzahl des zweiten Viellings
     */
    private void doTurnMultipleMultiple(List<Card> hand, int multiple1, int multiple2) {

        List<Card> bigMultiple = null;
        List<Card> smallMultiple = null;

        List<List<Card>> phase = null;

        // Viellinge finden
        for (int i = multiple1; i > 0; i--) {
            if (!extractMultiple(hand, i).isEmpty()) {
                bigMultiple = extractMultiple(hand, i);
            }
        }

        for (Card card: bigMultiple) {
            hand.remove(card);
        }

        for (int i = multiple2; i > 0; i--) {
            if (!extractMultiple(hand, i).isEmpty()) {
                smallMultiple = extractMultiple(hand, i);
            }
        }

        // Ausspielen, falls Phase bereits vollstaendig
        if (bigMultiple.size() == multiple1 && smallMultiple.size() == multiple2) {
            gameRoom.drawCard(username, false);
            phase.add(bigMultiple);
            phase.add(smallMultiple);
            gameRoom.playPhase(username, phase);
            tryToDock();
            discard();
        }
        else {
            // falls Karte auf Ablagestapel die gleiche Zahl wie die Viellinge auf der Hand, ziehe diese
            gameRoom.drawCard(username, (bigMultiple.size() < 5 && bigMultiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number()) ||
                    (smallMultiple.size() < 3 && smallMultiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number()));

            // Handkarten aktualisieren
            hand = this.getHand();

            // Viellinge finden
            for (int i = multiple1; i > 0; i--) {
                if (!extractMultiple(hand, i).isEmpty()) {
                    bigMultiple = extractMultiple(hand, i);
                }
            }

            for (Card card: bigMultiple) {
                hand.remove(card);
            }

            for (int i = multiple2; i > 0; i--) {
                if (!extractMultiple(hand, i).isEmpty()) {
                    smallMultiple = extractMultiple(hand, i);
                }
            }

            // falls passende Karte gezogen, Phase ausspielen
            if (bigMultiple.size() == 5 && smallMultiple.size() == 3) {
                phase.add(bigMultiple);
                phase.add(smallMultiple);
                gameRoom.playPhase(username, phase);
                tryToDock();
                discard();
            }
            // sonst Karte abwerfen
            else {
                for (Card card: smallMultiple) {
                    hand.remove(card);
                }
                // kein Anlegen, da Phase noch nicht ausgespielt
                discard();
            }
        }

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
    private List<Card> extractSequence(List<Card> cards, int lengthOfSequence) {
        Card smallest = new Card(CardType.NUMBER_CARD, RED, CardNumber.TWELVE);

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
    private static List<Card> extractColor(List<Card> cards) {
        List<Card> result = null;

        List<CardColor> colorList = new ArrayList<>();
        colorList.add(RED);
        colorList.add(YELLOW);
        colorList.add(GREEN);
        colorList.add(PURPLE);

        for (CardColor c : colorList) {
            List<Card> cardsWithSameColor = cards.stream().filter(card -> card.color().equals(c)).toList();
            if (cardsWithSameColor.size() > result.size()) {
                result = cardsWithSameColor;
            }
        }
        return result;
    }

    /**
     * Wirft die Karte mit Index 0 ab und waehlt ggf. einen Spieler aus, falls es sich um eine "Aussetzen"-Karte handelt
     */
    private void discard() {
        List<Player> players = gameRoom.getPlayers();

        if (this.getHand().get(0).type() == CardType.SKIP) {
            // falls ein SPieler bereits eine Phase ausgelegt hat, waehle diesen als Ziel
            for (Player p : players) {
                if (p.getPhase() != null && !p.username.equals(this.username)) {
                    gameRoom.discardCard(username, this.getHand().get(0), p.username);
                }
            }
            // sonst waehle zufaelligen Spieler als Ziel aus
            boolean running = true;
            while (running) {
                int random = (int) (Math.random() * players.size());
                if (!players.get(random).username.equals(this.username)) {
                    running = false;
                    gameRoom.discardCard(username, this.getHand().get(0), players.get(random).username);
                }
            }
        }
        else {
            gameRoom.discardCard(username, this.getHand().get(0), null);
        }
    }

    /**
     * Versucht, verbliebene Handkarten an bereits ausgelegte Phasen anzulegen
     * Laueft ggf. solange, bis nur noch eine Karte auf der Hand verbleibt
     */
    private void tryToDock() {
        List<Card> hand = this.getHand();

        for (Card c : hand) {
            if (hand.size() == 1) {
                break;
            }

            // versuchen, an die Phasen aller Spieler anzulegen
            for (Player p : gameRoom.getPlayers()) {
                if (gameRoom.dockCard(username, c, p.username, true, true).isSuccess()) {
                    break;
                }
                else if (gameRoom.dockCard(username, c, p.username, true, false).isSuccess()) {
                    break;
                }
                else if (gameRoom.dockCard(username, c, p.username, false, true).isSuccess()) {
                    break;
                }
                else if (gameRoom.dockCard(username, c, p.username, false, false).isSuccess()) {
                    break;
                }
            }
        }
    }
}
