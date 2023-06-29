package de.sep.gruppe04.objects;

import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Turn;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
        Player player = null;

        for (Player p : players) {
            if (p.username.equals(username)) {
                player = p;
            }
        }

        if (player != null && player.getOwnTurn() == Turn.DRAW) {
            List<Card> hand = player.getHand();

            if (fromDiscardPile) {
                hand.add(discardPile.pop());
            } else {
                hand.add(drawPile.pop());
            }
        }
    }

    /**
     * Lässt einen Nutzer eine Karte ablegen
     * @param username Nutzer, der eine Karte ablegt
     * @param card Gibt an, welche Karte abgelegt wird
     */
    public void discardCard(String username, Card card) {
        Player player = null;

        for (Player p : players) {
            if (p.username.equals(username)) {
                player = p;
            }
        }

        if (player != null && player.getOwnTurn() == Turn.AFTER_DRAW) {
            player.getHand().remove(card);
        }
    }

    /**
     * Lässt einen Nutzer eine Karte an eine Phase anlegen
     * @param username Nutzer, der eine Karte ablegt
     * @param card Gibt an, welche Karte angelegt wird
     * @param usernameToDock Nutzer, an dessen Phase eine Karte angelegt wird
     */
    public void dockCard(String username, Card card, String usernameToDock) {
        Player player = null;
        Player otherPlayer = null;

        for (Player p : players) {
            if (p.username.equals(username)) {
                player = p;
            }

            if (p.username.equals(usernameToDock)) {
                otherPlayer = p;
            }
        }

        if (player != null && player.getOwnTurn() == Turn.AFTER_DRAW && otherPlayer != null && !otherPlayer.getPhase().isEmpty()) {
            player.getHand().remove(card);
            otherPlayer.getPhase().add(card);
        }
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

    private boolean validatePhase(List<Card> cards, Phase phase) {
        return switch (phase) {
            case ONE -> checkPhaseOne(cards);
            case TWO -> checkPhaseTwo(cards);
            case THREE -> false;
            case FOUR -> false;
            case FIVE -> false;
            case SIX -> false;
            case SEVEN -> false;
            case EIGHT -> false;
            case NINE -> false;
            case TEN -> false;
        };
    }

    private boolean checkPhaseOne(List<Card> cards) {
        // Mindestens 6 Karten werden benötigt
        if (cards.size() < 6) {
            return false;
        }

        // Drillinge zählen (Auch Vierlinge oder mehr sind erlaubt)
        int nrDrillinge = 0;
        for (CardNumber n : CardNumber.values()) {
            if (cards.stream().filter(card -> card.number().equals(n)).count() >= 3) {
                nrDrillinge++;
            }
        }

        // Es müssen 2 Drillinge sein
        return nrDrillinge == 2;
    }

    private boolean checkPhaseTwo(List<Card> cards) {
        // Mindestens 7 Karten benötigt
        if (cards.size() < 7) {
            return false;
        }

        // Drilling suchen
        List<Card> foundDrilling = null;

        for (CardNumber n : CardNumber.values()) {
            List<Card> drilling = cards.stream().filter(card -> card.number().equals(n)).toList();
            if (drilling.size() >= 3) {
                foundDrilling = drilling.subList(0, 3);
                break;
            }
        }

        // Kein Drilling gefunden
        if (foundDrilling == null) {
            return false;
        }

        // Alle Karten außer dem Drilling betrachten
        for (Card card : foundDrilling) {
            cards.remove(card);
        }

        // Karte mit dem kleinsten Wert betrachten
        Card smallest = new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWELVE);

        for (Card card : cards) {
            if (card.number().isLess(smallest.number())) {
                smallest = card;
            }
        }

        // Folge ermitteln
        List<Card> folge = new ArrayList<>();
        folge.add(smallest);

        for (int i = 0; i < cards.size(); i++) {
            for (Card card : cards) {
                if (smallest.number().isPrevTo(card.number())) {
                    smallest = card;
                    folge.add(card);
                    break;
                }
            }
        }

        // Folge zu kurz
        if (folge.size() < 4) {
            return false;
        }

        // Restliche Karten müssen Wert des Drillings haben
        for (Card card : folge) {
            cards.remove(card);
        }

        for (Card card : cards) {
            if (!card.number().equals(foundDrilling.get(0).number())) {
                return false;
            }
        }

        return true;
    }
}
