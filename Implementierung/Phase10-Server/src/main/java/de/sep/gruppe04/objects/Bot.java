package de.sep.gruppe04.objects;

import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Logger;

import java.util.*;
import java.util.logging.Level;

/**
 * Die Class "Bot" steht für den Bot-Spieler (nicht menschlicher Spieler) im Phase10.
 * Der Bot-Spieler kann die Spielregeln simulieren und Entscheidungen auf dem aktuellen Spielzustand treffen.
 * Bot erbt von Class "Player"
 */
public class Bot extends Player {
    private final boolean isHard;
    private final int botStupidChance;
    private final Random random = new Random();
    private ServerGameRoom gameRoom;

    /**
     * Erstellt einen neuen Bot
     *
     * @param username Name des Bots
     * @param isHard   Schwierigkeitslevel
     */
    public Bot(String username, boolean isHard) {
        super(username);

        this.isHard = isHard;
        this.botStupidChance = 50; // Wahrscheinlichkeit in %, dass der leichte Bot nur eine Karte aufnimmt und abwirft
    }

    /**
     * Legt den Spielraum, in dem sich dieser Bot befindet fest
     *
     * @param gameRoom Der Spielraum des Bots
     */
    public void setGameRoom(ServerGameRoom gameRoom) {
        this.gameRoom = gameRoom;
    }

    /**
     * Lässt den Bot seinen Zug durchführen
     */

    public void doTurn() {
        int randomNr = random.nextInt(100);

        if (isHard || randomNr >= botStupidChance) {
            doTurnHard();
        } else {
            doTurnEasy();
        }
    }

    /**
     * Zieht eine Karte vom Aufnahmestapel und wirft eine zufällige Karte ab (leichter Bot)
     */
    private void doTurnEasy() {
        waitTwoSeconds();
        Result<Player> drawResult = gameRoom.drawCard(username, false);

        if (drawResult.isSuccess()) {
            gameRoom.handleDraw(false, drawResult.getValue());
        }

        waitTwoSeconds();
        discard(this.getHand());
    }

    /**
     * Betrachtet Ablagestapel zum Aufnehmen und spielt ggf. Phasen aus (schwerer Bot)
     */
    private void doTurnHard() {
        List<Card> hand = this.getHand();
        List<List<Card>> ownPhase = this.getPhase();
        Phase currentPhase = this.getCurrentPhase();

        // Falls Phase bereits ausgelegt, ziehe vom Aufnahmestapel und versuche, anzulegen
        if (!ownPhase.get(0).isEmpty()) {
            waitTwoSeconds();
            Result<Player> drawResult = gameRoom.drawCard(username, false);

            if (drawResult.isSuccess()) {
                gameRoom.handleDraw(false, drawResult.getValue());
            }
            waitTwoSeconds();
            tryToDock();
            hand = this.getHand();
            waitTwoSeconds();
            Result<Player> discardResult = gameRoom.discardCard(username);

            if (discardResult.isSuccess()) {
                gameRoom.handleDiscard(discardResult.getValue(), hand.get(0), "");
            }
        }
        // Sonst betrachte auch Ablagestapel und versuche, Phase auszuspielen
        else {
            waitTwoSeconds();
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
     * Führt einen Zug angepasst auf Phase 3 aus (1 Vierling + 1 Viererfolge)
     *
     * @param hand           Die Handkarten des Bots
     * @param multipleCount  Die geforderte Anzahl des ersten Viellings
     * @param sequenceLength Die geforderte Länge der Folge
     */
    private void doTurnMultipleSequence(List<Card> hand, int multipleCount, int sequenceLength) {
        List<Card> multiple;
        List<Card> sequence;
        List<List<Card>> phase = new ArrayList<>();

        // Viellinge finden
        multiple = extractMultiple(hand, multipleCount);

        for (Card card : multiple) {
            hand.remove(card);
        }

        sequence = extractSequence(hand, sequenceLength);

        // Falls Karte auf Ablagestapel die gleiche Zahl wie die Viellinge auf der Hand oder in Folge passt, ziehe diese
        boolean fromDiscard = gameRoom.getTopCardFromDiscardPile().type().equals(CardType.JOKER) || gameRoom.getTopCardFromDiscardPile().type().equals(CardType.SKIP) || multiple.size() < multipleCount && multiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number()
                || (sequence.size() < sequenceLength && (sequence.get(0).number().isSuccTo(gameRoom.getTopCardFromDiscardPile().number()) || sequence.get(sequence.size() - 1).number().isPrevTo(gameRoom.getTopCardFromDiscardPile().number())));

        Result<Player> drawResult = gameRoom.drawCard(username, fromDiscard);

        if (drawResult.isSuccess()) {
            gameRoom.handleDraw(fromDiscard, drawResult.getValue());
        }


        // Handkarten aktualisieren
        hand = this.getHand();

        // Viellinge finden
        multiple = extractMultiple(hand, multipleCount);

        for (Card card : multiple) {
            hand.remove(card);
        }

        sequence = extractSequence(hand, sequenceLength);

        // Falls passende Karte gezogen, Phase ausspielen
        if (multiple.size() == multipleCount && sequence.size() == sequenceLength) {
            phase.add(multiple);
            phase.add(sequence);

            Result<PhaseWithUser> playPhaseResult = gameRoom.playPhase(username, phase);

            if (playPhaseResult.isSuccess()) {
                gameRoom.handlePlayPhase(playPhaseResult.getValue().player(), playPhaseResult.getValue().phaseToPlay());
            }

            waitTwoSeconds();
            tryToDock();
            hand = this.getHand();
        }
        // "Brauchbare" Karten aussortieren
        else {
            hand = this.getHand();
            for (Card card : multiple) {
                hand.remove(card);
            }
            for (Card card : sequence) {
                hand.remove(card);
            }
        }

        waitTwoSeconds();
        discard(hand);
    }

    /**
     * Führt einen Zug angepasst auf Phasen mit einer Zahlenfolge durch
     *
     * @param hand           Die Handkarten des Bots
     * @param sequenceLength Die geforderte Länge der Folge
     */
    private void doTurnSequence(List<Card> hand, int sequenceLength) {
        List<Card> longestSequence;

        List<List<Card>> phase = new ArrayList<>(List.of(new ArrayList<>(), new ArrayList<>()));

        // Karte ziehen:
        // Bestimme längste Sequenz.
        // Falls oberste Karte auf Ablagestapel an die Sequenz passt, ziehe diese.
        // Sonst ziehe vom Aufnahmestapel.
        longestSequence = extractSequence(hand, sequenceLength);

        boolean fromDiscard = gameRoom.getTopCardFromDiscardPile().type().equals(CardType.JOKER) || gameRoom.getTopCardFromDiscardPile().type().equals(CardType.SKIP) || longestSequence.get(0).number().isSuccTo(gameRoom.getTopCardFromDiscardPile().number())
                || longestSequence.get(longestSequence.size() - 1).number().isPrevTo(gameRoom.getTopCardFromDiscardPile().number());

        Result<Player> drawResult = gameRoom.drawCard(username, fromDiscard);

        if (drawResult.isSuccess()) {
            gameRoom.handleDraw(fromDiscard, drawResult.getValue());
        }

        // Handkarten aktualisieren
        hand = this.getHand();

        // Falls aufgenommene Karte die Folge vervollständigt, spiele sie aus
        longestSequence = extractSequence(hand, sequenceLength);
        if (longestSequence.size() == sequenceLength) {
            phase.set(0, longestSequence);
            Result<PhaseWithUser> playPhaseResult = gameRoom.playPhase(username, phase);

            if (playPhaseResult.isSuccess()) {
                gameRoom.handlePlayPhase(playPhaseResult.getValue().player(), playPhaseResult.getValue().phaseToPlay());
            }

            waitTwoSeconds();
            tryToDock();
            hand = this.getHand();
        }
        // Sonst Karte abwerfen
        else {
            hand = this.getHand();
            // "Brauchbare" Karten aussortieren
            for (Card card : longestSequence) {
                hand.remove(card);
            }
        }

        waitTwoSeconds();
        discard(hand);
    }

    /**
     * Führt einen Zug angepasst auf Phasen mit Karten einer Farbe durch
     *
     * @param hand       Die Handkarten des Bots
     * @param colorCount Die geforderte Anzahl der Karten einer Farbe
     */
    private void doTurnSameColor(List<Card> hand, int colorCount) {
        // Ermittle die meisten Karten einer Farbe auf der Hand
        List<Card> mostCardsOfSameColor;

        List<List<Card>> phase = new ArrayList<>(List.of(new ArrayList<>(), new ArrayList<>()));

        mostCardsOfSameColor = extractColor(hand, colorCount);

        // Falls Karte auf Ablagestapel die gleiche Farbe wie die meisten Handkarten, ziehe diese
        boolean fromDiscard = gameRoom.getTopCardFromDiscardPile().type().equals(CardType.JOKER) || gameRoom.getTopCardFromDiscardPile().type().equals(CardType.SKIP) || mostCardsOfSameColor.get(0).color() == gameRoom.getTopCardFromDiscardPile().color();

        Result<Player> drawResult = gameRoom.drawCard(username, fromDiscard);

        if (drawResult.isSuccess()) {
            gameRoom.handleDraw(fromDiscard, drawResult.getValue());
        }

        // Handkarten aktualisieren
        hand = this.getHand();
        mostCardsOfSameColor = extractColor(hand, colorCount);

        // Falls passende Karte gezogen, Phase ausspielen
        if (mostCardsOfSameColor.size() == colorCount) {
            phase.set(0, mostCardsOfSameColor);
            Result<PhaseWithUser> playPhaseResult = gameRoom.playPhase(username, phase);

            if (playPhaseResult.isSuccess()) {
                gameRoom.handlePlayPhase(playPhaseResult.getValue().player(), playPhaseResult.getValue().phaseToPlay());
            }

            waitTwoSeconds();
            tryToDock();
            hand = this.getHand();
        }
        // Sonst Karte abwerfen
        else {
            hand = this.getHand();
            // "Brauchbare" Karten aussortieren
            for (Card card : mostCardsOfSameColor) {
                hand.remove(card);
            }
        }
        waitTwoSeconds();
        discard(hand);
    }

    /**
     * Führt einen Zug angepasst auf Phasen mit zwei Viellingen durch (1, 9, 10)
     *
     * @param hand      Die Handkarten des Bots
     * @param multiple1 Die geforderte Anzahl des ersten Viellings
     * @param multiple2 Die geforderte Anzahl des zweiten Viellings
     */
    private void doTurnMultipleMultiple(List<Card> hand, int multiple1, int multiple2) {
        List<Card> bigMultiple;
        List<Card> smallMultiple;

        List<List<Card>> phase = new ArrayList<>();

        // Viellinge finden
        bigMultiple = extractMultiple(hand, multiple1);

        for (Card card : bigMultiple) {
            hand.remove(card);
        }

        smallMultiple = extractMultiple(hand, multiple2);

        // Falls Karte auf Ablagestapel die gleiche Zahl wie die Viellinge auf der Hand, ziehe diese
        boolean fromDiscard = gameRoom.getTopCardFromDiscardPile().type().equals(CardType.JOKER) || gameRoom.getTopCardFromDiscardPile().type().equals(CardType.SKIP) || (bigMultiple.size() < multiple1 && bigMultiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number())
                || (smallMultiple.size() < multiple2 && smallMultiple.get(0).number() == gameRoom.getTopCardFromDiscardPile().number());

        Result<Player> drawResult = gameRoom.drawCard(username, fromDiscard);

        if (drawResult.isSuccess()) {
            gameRoom.handleDraw(fromDiscard, drawResult.getValue());
        }

        // Handkarten aktualisieren
        hand = this.getHand();

        // Viellinge finden
        bigMultiple = extractMultiple(hand, multiple1);

        for (Card card : bigMultiple) {
            hand.remove(card);
        }

        smallMultiple = extractMultiple(hand, multiple2);

        // falls passende Karte gezogen, Phase ausspielen
        if (bigMultiple.size() == multiple1 && smallMultiple.size() == multiple2) {
            phase.add(bigMultiple.subList(0, multiple1));
            phase.add(smallMultiple.subList(0, multiple2));
            Result<PhaseWithUser> playPhaseResult = gameRoom.playPhase(username, phase);

            if (playPhaseResult.isSuccess()) {
                gameRoom.handlePlayPhase(playPhaseResult.getValue().player(), playPhaseResult.getValue().phaseToPlay());
            }

            waitTwoSeconds();
            tryToDock();
            hand = this.getHand();
        }
        // "Brauchbare" Karten aussortieren
        else {
            hand = this.getHand();
            for (Card card : bigMultiple) {
                hand.remove(card);
            }
            for (Card card : smallMultiple) {
                hand.remove(card);
            }
        }

        waitTwoSeconds();
        discard(hand);
    }

    /**
     * Extrahiert den groessten Vielling aus einer Liste von Karten
     *
     * @param cards Die Liste an Karten
     * @param max   maximale Anzahl Karten des gesuchten Viellings
     * @return den extrahierten Vielling
     */
    private List<Card> extractMultiple(List<Card> cards, int max) {
        List<Card> result = new ArrayList<>();
        int jokerCount;
        jokerCount = (int) cards.stream().filter(c -> CardType.JOKER.equals(c.type())).count();

        // Aussetzen und Joker aussortieren
        cards.removeIf(c -> c.type().equals(CardType.JOKER));
        cards.removeIf(c -> c.type().equals(CardType.SKIP));

        for (CardNumber c : CardNumber.values()) {
            List<Card> cardsWithSameNumber = new ArrayList<>(cards.stream().filter(card -> card.number().equals(c)).toList());
            if (cardsWithSameNumber.size() > result.size()) {
                result = cardsWithSameNumber;
                if (result.size() + jokerCount >= max) {
                    for (int i = 0; i < jokerCount; i++) {
                        result.add(new Card(CardType.JOKER, result.get(0).color(), result.get(0).number()));
                    }
                    return result.subList(0, max);
                }
            }
        }
        for (int i = 0; i < jokerCount; i++) {
            result.add(new Card(CardType.JOKER, result.get(0).color(), result.get(0).number()));
        }
        return result;
    }

    /**
     * Extrahiert die längste Folge aus einer Liste von Karten
     *
     * @param cards Die Liste an Karten
     * @param max   maximale Anzahl Karten der gesuchten Folge
     * @return die extrahierte Folge
     */
    private List<Card> extractSequence(List<Card> cards, int max) {
        String methodSource = "Bot - extractSequence";

        List<Card> result = new ArrayList<>();
        int jokerCount;
        jokerCount = (int) cards.stream().filter(c -> CardType.JOKER.equals(c.type())).count();

        // Aussetzen und Joker aussortieren
        cards.removeIf(c -> c.type().equals(CardType.JOKER));
        cards.removeIf(c -> c.type().equals(CardType.SKIP));

        // Gleiche Zahlen entfernen, dann sortieren
        HashSet<CardNumber> seen = new HashSet<>();
        cards.removeIf(c -> !seen.add(c.number()));
        cards.sort(Comparator.comparingInt(a -> a.number().getValue()));


        for (int i = 0; i < cards.size(); i++) {
            int x = jokerCount;
            List<Card> sequence = new ArrayList<>();
            sequence.add(cards.get(i));

            int j = i + 1;
            int k = 0;
            while (j < cards.size()) {
                if (cards.get(j).number().isSuccTo(sequence.get(k).number())) {
                    sequence.add(cards.get(j));
                    j++;
                    k++;
                } else if (x > 0) {
                    switch (sequence.get(k).number().getValue() + 1) {
                        case 1 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.ONE));
                        case 2 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.TWO));
                        case 3 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.THREE));
                        case 4 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.FOUR));
                        case 5 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.FIVE));
                        case 6 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.SIX));
                        case 7 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.SEVEN));
                        case 8 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.EIGHT));
                        case 9 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.NINE));
                        case 10 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.TEN));
                        case 11 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.ELEVEN));
                        case 12 -> sequence.add(new Card(CardType.JOKER, CardColor.GREEN, CardNumber.TWELVE));
                        default -> Logger.log(Level.WARNING, methodSource, "Keine Karte mit Wert " + j + " vorhanden");
                    }
                    x--;
                    k++;
                } else {
                    break;
                }
            }
            if (sequence.size() > result.size()) {
                result = sequence;
                if (result.size() >= max) {
                    return result.subList(0, max);
                }
            }
        }

        return result;
    }

    /**
     * Extrahiert die meisten Karten einer Farbe (inklusive Joker)
     *
     * @param cards Die Liste an Karten
     * @param max   maximale Anzahl Karten derselben Farbe
     * @return Eine Liste mit den meisten Karten einer Farbe (inklusive Joker)
     */
    private List<Card> extractColor(List<Card> cards, int max) {
        List<Card> result = new ArrayList<>();
        int jokerCount;
        jokerCount = (int) cards.stream().filter(c -> CardType.JOKER.equals(c.type())).count();

        // Aussetzen und Joker aussortieren
        cards.removeIf(c -> c.type().equals(CardType.JOKER));
        cards.removeIf(c -> c.type().equals(CardType.SKIP));

        for (CardColor c : CardColor.values()) {
            List<Card> cardsWithSameColor = new ArrayList<>(cards.stream().filter(card -> card.color().equals(c)).toList());
            if (cardsWithSameColor.size() > result.size()) {
                result = cardsWithSameColor;
                if (result.size() + jokerCount >= max) {
                    for (int i = 0; i < jokerCount; i++) {
                        result.add(new Card(CardType.JOKER, result.get(0).color(), result.get(0).number()));
                    }
                    return result.subList(0, max);
                }
            }
        }
        for (int i = 0; i < jokerCount; i++) {
            result.add(new Card(CardType.JOKER, result.get(0).color(), result.get(0).number()));
        }
        return result;
    }

    /**
     * Wirft die Karte ab und wählt ggf. einen Spieler aus, falls es sich um eine "Aussetzen"-Karte handelt.
     * Versucht, Joker nicht abzuwerfen
     * Default: Erste Karte (mit Index 0)
     *
     * @param cards Liste an Karten, die für das Abwerfen infrage kommen
     */
    private void discard(List<Card> cards) {
        List<Player> players = gameRoom.getPlayers();

        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i).type() == CardType.SKIP) {
                // falls ein Spieler bereits eine Phase ausgelegt hat, wähle diesen als Ziel
                for (Player p : players) {
                    if (!p.getPhase().get(0).isEmpty() && !p.username.equals(this.username)) {
                        Result<Player> discardResult = gameRoom.discardCard(username);

                        if (discardResult.isSuccess()) {
                            gameRoom.handleDiscard(discardResult.getValue(), this.getHand().get(i), p.username);
                        }

                        return;
                    }
                }
                // Sonst wähle zufälligen Spieler als Ziel aus
                while (true) {
                    int randomNr = random.nextInt(players.size());
                    if (!players.get(randomNr).username.equals(this.username)) {
                        Result<Player> discardResult = gameRoom.discardCard(username);

                        if (discardResult.isSuccess()) {
                            gameRoom.handleDiscard(discardResult.getValue(), this.getHand().get(i), players.get(randomNr).username);
                        }

                        return;
                    }
                }
            } else if (cards.get(i).type() == CardType.NUMBER_CARD) {
                Result<Player> discardResult = gameRoom.discardCard(username);

                if (discardResult.isSuccess()) {
                    gameRoom.handleDiscard(discardResult.getValue(), this.getHand().get(i), "");
                }
                return;
            }
        }
    }

    /**
     * Versucht, verbliebene Handkarten an bereits ausgelegte Phasen anzulegen.
     * Läuft ggf. solange, bis nur noch eine Karte auf der Hand verbleibt
     */
    private void tryToDock() {
        List<Card> hand = this.getHand();

        for (Card c : hand) {
            hand = this.getHand();
            if (hand.size() == 1) {
                break;
            }

            boolean[][] possibleDockPositions = new boolean[][]{new boolean[]{true, true}, new boolean[]{true, false}, new boolean[]{false, true}, new boolean[]{false, false}};

            // Versuchen, an die Phasen aller Spieler anzulegen
            playerLoop:
            for (Player p : gameRoom.getPlayers()) {
                for (boolean[] dockPosition : possibleDockPositions) {
                    Result<DockWithPlayers> dockResult = gameRoom.dockCard(username, c, p.username, dockPosition[0], dockPosition[1]);

                    if (dockResult.isSuccess()) {
                        gameRoom.handleDock(dockResult.getValue().player(), dockResult.getValue().otherPlayer(), c, dockPosition[0], dockPosition[1]);
                        break playerLoop;
                    }
                }
            }
        }
    }

    private void waitTwoSeconds() {
        String methodSource = "Bot - waitTwoSeconds";

        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();

        // Während den Tests soll nicht
        if (!stackTrace[stackTrace.length - 1].toString().contains("JUnit")) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Logger.log(Level.WARNING, methodSource, "Sleep interrupted");
            }
        }
    }
}
