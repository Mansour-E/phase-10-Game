package de.sep.gruppe04.objects;

import de.sep.gruppe04.implementations.GameRoom;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.StatePlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

import static de.sep.gruppe04.objects.CardColor.*;

public class Bot extends Player {
    private final boolean isHard;
    private ServerGameRoom gameRoom;

    /**
     * Erstellt einen neuen Bot
     * @param username Name des Bots
     * @param isHard Schwierigkeitslevel
     */
    public Bot(String username, boolean isHard) {
        super(username, true);

        this.isHard = isHard;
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

        List<Card> hand = Player.getHand(username);
        List<Card> ownPhase = Player.getPhase(username);
        Phase currentPhase = Player.getCurrentPhase(username);

        // falls Phase bereits ausgelegt, ziehe vom Aufnahmestapel und versuche, anzulegen
        if (!ownPhase.isEmpty()) {
            ServerGameRoom.drawCard(username, false);
            tryToDock();
            ServerGameRoom.discardCard(username, hand.get(0));
        }
        // sonst betrachte auch Ablagestapel und versuche, Phase auszuspielen
        else {
            switch (currentPhase) {
                case ONE -> doTurnONE(hand);
                case TWO -> doTurnTWO(hand);
                case THREE -> doTurnTHREE(hand);
                case FOUR -> doTurnFOUR(hand);
                case FIVE -> doTurnFIVE(hand);
                case SIX -> doTurnSIX(hand);
                case SEVEN -> doTurnSEVEN(hand);
                case EIGHT -> doTurnEIGHT(hand);
                case NINE -> doTurnNINE(hand);
                case TEN -> doTurnTEN(hand);
            }
        }
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 1 aus (zwei Drillinge)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnONE(List<Card> hand) {
        // wie TEN
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 2 aus (1 Drilling + 1 Viererfolge)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnTWO(List<Card> hand) {
        // wie THREE
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 3 aus (1 Vierling + 1 Viererfolge)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnTHREE(List<Card> hand) {

        List<Card> multiple = null;
        List<Card> sequence = null;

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

        // Ausspielen, falls Phase bereits vollstaendig
        if (multiple.size() == 4 && sequence.size() == 4) {
            ServerGameRoom.drawCard(username, false);
            ServerGameRoom.playPhase(username, multiple);
            ServerGameRoom.playPhase(username, sequence); // ggf Liste anhaengen falls erforderlich
            tryToDock();
            ServerGameRoom.discardCard(username, hand.get(0));
        }
        else {
            // falls Karte auf Ablagestapel die gleiche Zahl wie die Viellinge auf der Hand, ziehe diese
            if ((multiple.size() < 4 && multiple.get(0).number() == discardPile.number())
                || ((sequence.size() < 4 && (sequence.get(0).number().isSuccTo(discardPile.number()) ||
                    sequence.get(sequence.size()-1).number().isPrevTo(discardPile.number()))))) {
                ServerGameRoom.drawCard(username, true);
            } else {
                ServerGameRoom.drawCard(username, false);
            }

            // Handkarten aktualisieren
            hand = Player.updateHand();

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
                ServerGameRoom.playPhase(username, multiple);
                ServerGameRoom.playPhase(username, sequence); // ggf Liste anhaengen falls erforderlich
                tryToDock();
                ServerGameRoom.discardCard(username, hand.get(0));
            }
            // sonst Karte abwerfen
            else {
                for (Card card: sequence) {
                    hand.remove(card);
                }
                // kein Anlegen, da Phase noch nicht ausgespielt
                ServerGameRoom.discardCard(username, hand.get(0));
            }
        }



    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 4 aus (1 Siebenerfolge)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnFOUR(List<Card> hand) {
        // wie SIX
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 5 aus (1 Achterfolge)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnFIVE(List<Card> hand) {
        // wie SIX
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 6 aus (1 Neunerfolge)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnSIX(List<Card> hand) {

            List<Card> longestSequence;

            // Karte ziehen:
            // bestimme laengste Sequenz, falls Leange der Phase entspricht, lege sie aus
            // falls oberste Karte auf Ablagestapel an die unvollstaendige Sequenz passt, ziehe diese
            // sonst ziehe vom Aufnahmestapel
            for (int i = 9; i > 0; i--) {
                longestSequence = extractSequence(hand, i);
                if (!longestSequence.isEmpty()) {
                    if (longestSequence.size() == 9) {
                        ServerGameRoom.drawCard(username, false);
                        ServerGameRoom.playPhase(username, longestSequence);
                        tryToDock();
                        ServerGameRoom.discardCard(username, hand.get(0));
                        break;
                    } else {
                        if (longestSequence.get(0).number().isSuccTo(discardPile.number()) || longestSequence.get(longestSequence.size() - 1).number().isPrevTo(discardPile.number())) {
                            ServerGameRoom.drawCard(username, true);
                        } else {
                            ServerGameRoom.drawCard(username, false); // warten?
                        }

                        // Handkarten aktualisieren
                        hand = Player.updateHand();

                        // falls aufgenommene Karte die Folge vervollstaendigt, spiele sie aus
                        longestSequence = extractSequence(hand, 9);
                        if (!longestSequence.isEmpty()) {
                            ServerGameRoom.playPhase(username, longestSequence);
                            tryToDock();
                            ServerGameRoom.discardCard(username, hand.get(0));
                            break;
                        }
                        // sonst Karte abwerfen
                        else {
                            // laengste Folge entfernen, uebrig bleiben "nutzlose" Karten
                            for (Card card: longestSequence) {
                                hand.remove(card);
                            }
                            // kein Anlegen, da Phase noch nicht ausgespielt
                            ServerGameRoom.discardCard(username, hand.get(0));
                            break;
                        }
                    }
                }
                hand = Player.getHand(username);
            }
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 7 aus (2 Vierlinge)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnSEVEN(List<Card> hand) {
        // wie TEN
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 8 aus (7 Karten einer Farbe)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnEIGHT(List<Card> hand) {

        // ermittle die meisten Karten einer Farbe auf der Hand
        List<Card> mostCardsOfSameColor = extractColor(hand);

        // Ausspielen, falls Phase bereits vollstaendig
        if (mostCardsOfSameColor.size() >= 7) {
            ServerGameRoom.drawCard(username, false);
            ServerGameRoom.playPhase(username, mostCardsOfSameColor.subList(0, 6));
            tryToDock();
            ServerGameRoom.discardCard(username, hand.get(0));
        }
        else {
            // falls Karte auf Ablagestapel die gleiche Farbe wie die meisten Handkarten, ziehe diese
            if (mostCardsOfSameColor.get(0).color() == discardPile.color()) {
                ServerGameRoom.drawCard(username, true);
            }
            else {
                ServerGameRoom.drawCard(username, false);
            }

            // Handkarten aktualisieren
            hand = Player.updateHand();
            mostCardsOfSameColor = extractColor(hand);

            // falls passende Karte gezogen, Phase ausspielen
            if (mostCardsOfSameColor.size() >= 7) {
                ServerGameRoom.playPhase(username, mostCardsOfSameColor.subList(0, 6));
                tryToDock();
                ServerGameRoom.discardCard(username, hand.get(0));
            }
            // sonst Karte abwerfen
            else {
                // laengste Folge entfernen, uebrig bleiben "nutzlose" Karten
                for (Card card: mostCardsOfSameColor) {
                    hand.remove(card);
                }
                // kein Anlegen, da Phase noch nicht ausgespielt
                ServerGameRoom.discardCard(username, hand.get(0));
            }
        }
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 9 aus (1 Fuenfling + 1 Zwilling)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnNINE(List<Card> hand) {
        // wie TEN
    }

    /**
     * Fuehrt einen Zug angepasst auf Phase 10 aus (1 Fuenfling + 1 Drilling)
     * @param hand Die Handkarten des Bots
     */
    private void doTurnTEN(List<Card> hand) {

        List<Card> bigMultiple = null;
        List<Card> smallMultiple = null;

        // Viellinge finden
        for (int i = 5; i > 0; i--) {
            if (!extractMultiple(hand, i).isEmpty()) {
                bigMultiple = extractMultiple(hand, i);
            }
        }

        for (Card card: bigMultiple) {
            hand.remove(card);
        }

        for (int i = 3; i > 0; i--) {
            if (!extractMultiple(hand, i).isEmpty()) {
                smallMultiple = extractMultiple(hand, i);
            }
        }

        // Ausspielen, falls Phase bereits vollstaendig
        if (bigMultiple.size() == 5 && smallMultiple.size() == 3) {
            ServerGameRoom.drawCard(username, false);
            ServerGameRoom.playPhase(username, bigMultiple);
            ServerGameRoom.playPhase(username, smallMultiple); // ggf Liste anhaengen falls erforderlich
            tryToDock();
            ServerGameRoom.discardCard(username, hand.get(0));
        }
        else {
            // falls Karte auf Ablagestapel die gleiche Zahl wie die Viellinge auf der Hand, ziehe diese
            if ((bigMultiple.size() < 5 && bigMultiple.get(0).number() == discardPile.number()) ||
                    (smallMultiple.size() < 3 && smallMultiple.get(0).number() == discardPile.number())) {
                ServerGameRoom.drawCard(username, true);
            } else {
                ServerGameRoom.drawCard(username, false);
            }

            // Handkarten aktualisieren
            hand = Player.updateHand();

            // Viellinge finden
            for (int i = 5; i > 0; i--) {
                if (!extractMultiple(hand, i).isEmpty()) {
                    bigMultiple = extractMultiple(hand, i);
                }
            }

            for (Card card: bigMultiple) {
                hand.remove(card);
            }

            for (int i = 3; i > 0; i--) {
                if (!extractMultiple(hand, i).isEmpty()) {
                    smallMultiple = extractMultiple(hand, i);
                }
            }

            // falls passende Karte gezogen, Phase ausspielen
            if (bigMultiple.size() == 5 && smallMultiple.size() == 3) {
                ServerGameRoom.playPhase(username, bigMultiple);
                ServerGameRoom.playPhase(username, smallMultiple); // ggf Liste anhaengen falls erforderlich
                tryToDock();
                ServerGameRoom.discardCard(username, hand.get(0));
            }
            // sonst Karte abwerfen
            else {
                for (Card card: smallMultiple) {
                    hand.remove(card);
                }
                // kein Anlegen, da Phase noch nicht ausgespielt
                ServerGameRoom.discardCard(username, hand.get(0));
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
     * Versucht, verbliebene Handkarten an bereits ausgelegte Phasen anzulegen
     * Laueft ggf. solange, bis nur noch eine Karte auf der Hand verbleibt
     */
    private void tryToDock() {
        List<Card> hand = Player.getHand(username);

        for (Card c : hand) {
            if (hand.size() == 1) {
                break;
            }
            // versuchen, an eigene Phase anzulegen
            if (ServerGameRoom.dockCard(username, c, username)) {
                continue;
            }
            // versuchen, an die Phasen der anderen Spieler anzulegen
            for (Player p : ServerGameRoom.getPlayerList()) {
                if (ServerGameRoom.dockCard(username, c, p)) {
                    break;
                }
            }
        }
    }

}
