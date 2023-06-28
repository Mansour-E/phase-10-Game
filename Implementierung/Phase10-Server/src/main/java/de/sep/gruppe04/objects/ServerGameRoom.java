package de.sep.gruppe04.objects;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class ServerGameRoom {
    private final List<Card> cards = new ArrayList<>();
    private final LocalDateTime startTime;
    private int currentPlayer = 0;
    private Stack<Card> drawPile = new Stack<>();
    private Stack<Card> discardPile = new Stack<>();

    private List<Player> players;

    /**
     * Erstellt einen neuen Spielraum mit Spielern
     * @param players Eine Liste der Spieler, die sich im Raum befinden
     */
    public ServerGameRoom(List<Player> players) {
        this.startTime = LocalDateTime.now();
        this.players = players;

        initializeCards();  // Initialisiert cards

        drawAll();  // packt alle Karten in den Ziehstapel
        shuffle(drawPile);

    }

    /**
     * Lässt einen Nutzer eine Karte ziehen
     * @param username Nutzer, der eine Karte zieht
     * @param fromDiscardPile Gibt an, ob vom Ablagestapel gezogen wurde
     */
    public void drawCard(String username, boolean fromDiscardPile) {
        // TODO
    }

    /**
     * Lässt einen Nutzer eine Karte ablegen
     * @param username Nutzer, der eine Karte ablegt
     * @param card Gibt an, welche Karte abgelegt wird
     */
    public void discardCard(String username, Card card) {
        // TODO
    }

    /**
     * Lässt einen Nutzer eine Karte an eine Phase anlegen
     * @param username Nutzer, der eine Karte ablegt
     * @param card Gibt an, welche Karte angelegt wird
     * @param usernameToDock Nutzer, an dessen Phase eine Karte angelegt wird
     */
    public void dockCard(String username, Card card, String usernameToDock) {
        // TODO
    }

    /**
     * Lässt einen Nutzer eine Phase ausspielen
     * @param username Nutzer, der eine Phase ausspielt
     * @param phaseToPlay Gibt an welche Karten als Phase ausgespielt werden sollen
     */
    public void playPhase(String username, List<Card> phaseToPlay) {
        // TODO
    }

    /**
     * Lässt einen Nutzer den Raum verlassen
     * @param username Nutzer, der den Raum verlässt
     */
    public void playerLeft(String username) {
        // TODO
    }

    /**
     * Hilfsfunktion initialisiert alle Karten und legt sie in cards
     */
    private void initializeCards() {
        // Iteriere über alle CardTypes
        for (CardType type : CardType.values()) {
            switch (type) {
                case JOKER -> {
                    Card jokerCard = new Card(type, null, null);
                    for (int i = 0; i < 8; i++) {
                        cards.add(jokerCard);
                    }
                }
                case SKIP -> {
                    Card skipCard = new Card(type, null, null);
                    for (int i = 0; i < 4; i++) {
                        cards.add(skipCard);
                    }
                }
                case NUMBER_CARD -> {
                    // Iteriere über alle CardNumbers
                    for (CardNumber number : CardNumber.values()) {
                        // Iteriere über alle CardColors
                        for (CardColor color : CardColor.values()) {
                            Card card = new Card(type, color, number);
                            cards.add(card);
                            cards.add(card);
                        }
                    }
                }
            }
        }
    }

    /**
     * Hilfsfunktion packt alle Karten in den Ziehstapel
     */
    private void drawAll() {
        for (Card card : cards) {
            drawPile.push(card);
        }
    }

    /**
     * shuffled einen Stack an Karten
     * @param stack zu shufflendes Deck an Karten
     */
    private void shuffle(Stack<Card> stack){
        List<Card> list = new ArrayList<>(stack);  // liste erstellen zum Shufflen
        Collections.shuffle(list);  // Shuffle die liste
        stack.clear();  // loesche momentanen stack

        for (Card card : list) {
            stack.push(card);  // packe geschufflte liste in den Stack
        }
    }
}
