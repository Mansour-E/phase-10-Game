package de.sep.gruppe04.objects;

import de.sep.gruppe04.phase10shared.objects.Phase;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
/**
 * Die Class "Bot" steht für den Bot-Spieler (nicht menschlicher Spieler) im Phase10
 * Der Bot-Spieler kann die Spielregeln simulieren und Entscheidungen auf der aktuellen Spielzustands treffen
 * Bot erbt von Class "Player"
 */
public class Bot extends Player {
    private final boolean isHard;
    private ServerGameRoom gameRoom;
    private final int botStupidChance;

    /**
     * Erstellt einen neuen Bot
     * @param username Name des Bots
     * @param isHard Schwierigkeitslevel
     */
    public Bot(String username, boolean isHard) {
        super(username);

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
        discard(this.getHand());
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

        List<Card> multiple;
        List<Card> sequence;

        List<List<Card>> phase = new ArrayList<>();

        // Viellinge finden
        multiple = extractMultiple(hand);

        for (Card card: multiple) {
            hand.remove(card);
        }

        sequence = extractSequence(hand);

        // Ausspielen, falls Phase bereits vollstaendig
        if (multiple.size() >= multipleCount && sequence.size() >= sequenceLength) {
            gameRoom.drawCard(username, false);
            phase.add(multiple.subList(0, multipleCount - 1));
            phase.add(sequence.subList(0, sequenceLength - 1));
            gameRoom.playPhase(username, phase);
            tryToDock();
        }
        else {
            // falls Karte auf Ablagestapel die gleiche Zahl wie die Viellinge auf der Hand, ziehe diese
            gameRoom.drawCard(username, (multiple.size() < multipleCount && multiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number())
                    || ((sequence.size() < sequenceLength && (sequence.get(0).number().isSuccTo(gameRoom.getTopCardFromDiscardPile().number()) ||
                    sequence.get(sequence.size() - 1).number().isPrevTo(gameRoom.getTopCardFromDiscardPile().number())))));

            // Handkarten aktualisieren
            hand = this.getHand();

            // Viellinge finden
            multiple = extractMultiple(hand);

            for (Card card: multiple) {
                hand.remove(card);
            }

            sequence = extractSequence(hand);

            // falls passende Karte gezogen, Phase ausspielen
            if (multiple.size() >= multipleCount && sequence.size() >= sequenceLength) {
                phase.add(multiple.subList(0, multipleCount - 1));
                phase.add(sequence.subList(0, sequenceLength - 1));
                gameRoom.playPhase(username, phase);
                tryToDock();
            }
            // sonst Karte abwerfen
            else {
                for (Card card: sequence) {
                    hand.remove(card);
                }
                // kein Anlegen, da Phase noch nicht ausgespielt
            }
        }
        discard(hand);
    }

    /**
     * Fuehrt einen Zug angepasst auf Phasen mit einer Zahlenfolge durch
     * @param hand Die Handkarten des Bots
     * @param sequenceLength Die geforderte Laenge der Folge
     */
    private void doTurnSequence(List<Card> hand, int sequenceLength) {

        List<Card> longestSequence;

        List<List<Card>> phase = new ArrayList<>();

        // Karte ziehen:
        // bestimme laengste Sequenz, falls Leange der Phase entspricht, lege sie aus
        // falls oberste Karte auf Ablagestapel an die unvollstaendige Sequenz passt, ziehe diese
        // sonst ziehe vom Aufnahmestapel
        longestSequence = extractSequence(hand);
        if (longestSequence.size() >= sequenceLength) {
            gameRoom.drawCard(username, false);
            phase.add(longestSequence.subList(0, sequenceLength - 1));
            gameRoom.playPhase(username, phase);
            tryToDock();
        } else {
            gameRoom.drawCard(username, longestSequence.get(0).number().isSuccTo(gameRoom.getTopCardFromDiscardPile().number()) ||
                    longestSequence.get(longestSequence.size() - 1).number().isPrevTo(gameRoom.getTopCardFromDiscardPile().number()));

            // Handkarten aktualisieren
            hand = this.getHand();

            // falls aufgenommene Karte die Folge vervollstaendigt, spiele sie aus
            longestSequence = extractSequence(hand);
            if (longestSequence.size() >= sequenceLength) {
                phase.add(longestSequence.subList(0, sequenceLength - 1));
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
        discard(hand);
    }

    /**
     * Fuehrt einen Zug angepasst auf Phasen mit Karten einer Farbe durch
     * @param hand Die Handkarten des Bots
     * @param colorCount Die geforderte Anzahl der Karten einer Farbe
     */
    private void doTurnSameColor(List<Card> hand, int colorCount) {

        // ermittle die meisten Karten einer Farbe auf der Hand
        List<Card> mostCardsOfSameColor = extractColor(hand);

        List<List<Card>> phase = new ArrayList<>();

        // Ausspielen, falls Phase bereits vollstaendig
        if (mostCardsOfSameColor.size() >= colorCount) {
            gameRoom.drawCard(username, false);
            phase.add(mostCardsOfSameColor.subList(0, colorCount - 1));
            gameRoom.playPhase(username, phase);
            tryToDock();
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
            }
            // sonst Karte abwerfen
            else {
                // laengste Folge entfernen, uebrig bleiben "nutzlose" Karten
                for (Card card: mostCardsOfSameColor) {
                    hand.remove(card);
                }
            }
        }
        discard(hand);
    }

    /**
     * Fuehrt einen Zug angepasst auf Phasen mit zwei Viellingen durch (1, 9, 10)
     * @param hand Die Handkarten des Bots
     * @param multiple1 Die geforderte Anzahl des ersten Viellings
     * @param multiple2 Die geforderte Anzahl des zweiten Viellings
     */
    private void doTurnMultipleMultiple(List<Card> hand, int multiple1, int multiple2) {

        List<Card> bigMultiple;
        List<Card> smallMultiple;

        List<List<Card>> phase = new ArrayList<>();

        // Viellinge finden
        bigMultiple = extractMultiple(hand);


        for (Card card: bigMultiple) {
            hand.remove(card);
        }

        smallMultiple = extractMultiple(hand);


        // Ausspielen, falls Phase bereits vollstaendig
        if (bigMultiple.size() >= multiple1 && smallMultiple.size() >= multiple2) {
            gameRoom.drawCard(username, false);
            phase.add(bigMultiple.subList(0, multiple1 - 1));
            phase.add(smallMultiple.subList(0, multiple2 - 1));
            gameRoom.playPhase(username, phase);
            tryToDock();
        }
        else {
            // falls Karte auf Ablagestapel die gleiche Zahl wie die Viellinge auf der Hand, ziehe diese
            gameRoom.drawCard(username, (bigMultiple.size() < multiple1 && bigMultiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number()) ||
                    (smallMultiple.size() < multiple2 && smallMultiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number()));

            // Handkarten aktualisieren
            hand = this.getHand();

            // Viellinge finden
            bigMultiple = extractMultiple(hand);

            for (Card card: bigMultiple) {
                hand.remove(card);
            }

            smallMultiple = extractMultiple(hand);

            // falls passende Karte gezogen, Phase ausspielen
            if (bigMultiple.size() >= multiple1 && smallMultiple.size() >= multiple2) {
                phase.add(bigMultiple.subList(0, multiple1 - 1));
                phase.add(smallMultiple.subList(0, multiple2 - 1));
                gameRoom.playPhase(username, phase);
                tryToDock();
            }
            // sonst Karte abwerfen
            else {
                for (Card card: smallMultiple) {
                    hand.remove(card);
                }
            }
        }
        discard(hand);
    }

    /**
     * Extrahiert den groessten Vielling aus einer Liste von Karten
     * @param cards Die Liste an Karten
     * @return den extrahierten Vielling
     */
    private static List<Card> extractMultiple(List<Card> cards) {
        List<Card> result = new ArrayList<>();

        for (CardNumber c : CardNumber.values()) {
            List<Card> cardsWithSameNumber = new ArrayList<>(cards.stream().filter(card -> card.number().equals(c)).toList());
            cardsWithSameNumber.addAll(cards.stream().filter(card -> card.type().equals(CardType.JOKER)).toList());
            if (cardsWithSameNumber.size() > result.size()) {
                result = cardsWithSameNumber;
            }
        }
        return result;
    }

    /**
     * Extrahiert die laengste Folge aus einer Liste von Karten
     * @param cards Die Liste an Karten
     * @return die extrahierte Folge
     */
    private List<Card> extractSequence(List<Card> cards) {
        List<Card> result = new ArrayList<>();
        List<Card> sequence = new ArrayList<>();
        int jokerCount = 0;

        // Aussetzen und Joker aussortieren
        for (Card card : cards) {
            if (card.type() == CardType.JOKER) {
                cards.remove(card);
                jokerCount++;
            }
            else if (card.type() == CardType.SKIP) {
                cards.remove(card);
            }
        }

        // gleiche Zahlen entfernen, dann sortieren
        cards.stream().collect(Collectors.toMap(Card::getValue, p -> p, (p, q) -> p)).values();
        cards.sort((a, b) -> b.getValue() - a.getValue());


        for (int i = 0; i < cards.size(); i++) {
            int x = jokerCount;
            sequence.clear();
            sequence.add(cards.get(i));

            for (int j = i + 1; j < cards.size(); j++) {
                if (cards.get(j).number().isSuccTo(cards.get(i).number())) {
                    sequence.add(cards.get(j));
                } else if (x > 0) {
                    sequence.add(new Card(CardType.JOKER, null, null));
                    x--;
                } else {
                    break;
                }
            }

            if (sequence.size() > result.size()) {
                result = sequence;
            }
        }

        return result;
    }

    /**
     * Extrahiert die meisten Karten einer Farbe (inklusive Joker)
     * @param cards Die Liste an Karten
     * @return Eine Liste mit den meisten Karten einer Farbe (inklusive Joker)
     */
    private static List<Card> extractColor(List<Card> cards) {
        List<Card> result = new ArrayList<>();

        for (CardColor c : CardColor.values()) {
            List<Card> cardsWithSameColor = new ArrayList<>(cards.stream().filter(card -> card.color().equals(c)).toList());
            cardsWithSameColor.addAll(cards.stream().filter(card -> card.type().equals(CardType.JOKER)).toList());
            if (cardsWithSameColor.size() > result.size()) {
                result = cardsWithSameColor;
            }
        }
        return result;
    }

    /**
     * Wirft die Karte ab und waehlt ggf. einen Spieler aus, falls es sich um eine "Aussetzen"-Karte handelt
     * Versucht, Joker nicht abzuwerfen
     * Default: Erste Karte (mit Index 0)
     * @param cards Liste an Karten, die fuer das Abwerfen infrage kommen
     */
    private void discard(List<Card> cards) {
        List<Player> players = gameRoom.getPlayers();

        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i).type() == CardType.SKIP) {
                // falls ein Spieler bereits eine Phase ausgelegt hat, waehle diesen als Ziel
                for (Player p : players) {
                    if (p.getPhase() != null && !p.username.equals(this.username)) {
                        gameRoom.discardCard(username, this.getHand().get(i), p.username);
                    }
                }
                // sonst waehle zufaelligen Spieler als Ziel aus
                boolean running = true;
                while (running) {
                    int random = (int) (Math.random() * players.size());
                    if (!players.get(random).username.equals(this.username)) {
                        running = false;
                        gameRoom.discardCard(username, this.getHand().get(i), players.get(random).username);
                    }
                }
            }
            if (cards.get(i).type() == CardType.NUMBER_CARD){
                gameRoom.discardCard(username, cards.get(i), null);
            }
        }
        // erste Karte abwerfen, falls keine passende Karte gefunden (default)
        gameRoom.discardCard(username, cards.get(0), null);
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
