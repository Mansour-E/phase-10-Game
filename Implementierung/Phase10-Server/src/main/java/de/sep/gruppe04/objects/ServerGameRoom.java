package de.sep.gruppe04.objects;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.implementations.Queue;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.StatePlayer;
import de.sep.gruppe04.phase10shared.objects.Turn;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class ServerGameRoom {
    public final String host;
    private final List<Card> cards = new ArrayList<>();
    private final LocalDateTime startTime;
    private int currentPlayer;
    private final Stack<Card> drawPile = new Stack<>();
    private final Stack<Card> discardPile = new Stack<>();
    private final List<Player> players;

    DBPlayerManager manager = new DBPlayerManager();

    /**
     * Erstellt einen neuen Spielraum mit Spielern
     * @param players Eine Liste der Spieler, die sich im Raum befinden
     */
    public ServerGameRoom(String host, List<Player> players) {
        this.host = host;
        this.startTime = LocalDateTime.now();
        this.players = players;
        this.currentPlayer = 0;

        initializeCards(); // Initialisiert cards

        drawAll(); // lädt alle Karten in den Nachziehstapel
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

            player.updateHand(hand);
            player.updateOwnTurn(Turn.AFTER_DRAW);

            sendNewGameState();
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
            List<Card> hand = player.getHand();
            hand.remove(card);
            player.updateHand(hand);
            player.updateOwnTurn(Turn.WAIT_FOR_TURN);

            if (player.getHand().size() == 0) {
                updateStats(player.username);
                Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.GAME_OVER, this.host));
            } else {
                players.get(currentPlayer).updateOwnTurn(Turn.WAIT_FOR_TURN);
                currentPlayer = (currentPlayer + 1) % players.size();
                players.get(currentPlayer).updateOwnTurn(Turn.DRAW);

                sendNewGameState();

                if (players.get(currentPlayer).isBot) {
                    Bot bot = (Bot) players.get(currentPlayer);

                    bot.doTurn();
                }
            }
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
            List<Card> hand = player.getHand();
            hand.remove(card);
            player.updateHand(hand);

            List<Card> phase = otherPlayer.getPhase();
            phase.add(card);
            otherPlayer.updatePhase(phase);

            if (player.getHand().size() == 0) {
                updateStats(player.username);
                Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.GAME_OVER, this.host));
            } else {
                sendNewGameState();
            }
        }
    }

    /**
     * Lässt einen Nutzer eine Phase ausspielen
     * @param username Nutzer, der eine Phase ausspielt
     * @param phaseToPlay Gibt an welche Karten als Phase ausgespielt werden sollen
     */
    public void playPhase(String username, List<Card> phaseToPlay) {
        Player player = null;

        for (Player p : players) {
            if (p.username.equals(username)) {
                player = p;
            }
        }

        if (player != null && player.getOwnTurn() == Turn.AFTER_DRAW && validatePhase(cards, player.getCurrentPhase())) {
            List<Card> hand = player.getHand();
            List<Card> phase = new ArrayList<>();

            for (Card card : phaseToPlay) {
                hand.remove(card);
                phase.add(card);
            }

            player.updateHand(hand);
            player.updatePhase(phase);

            if (player.getHand().size() == 0) {
                updateStats(player.username);
                Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.GAME_OVER, this.host));
            } else {
                sendNewGameState();
            }
        }
    }

    /**
     * Lässt einen Nutzer den Raum verlassen
     * @param username Nutzer, der den Raum verlässt
     */
    public void playerLeft(String username) {
        Player player = null;

        for (Player p : players) {
            if (p.username.equals(username)) {
                player = p;
            }
        }

        if (player != null) {
            if (players.indexOf(player) == currentPlayer) {
                currentPlayer++;
                players.get(currentPlayer).updateOwnTurn(Turn.DRAW);
            } else if (players.indexOf(player) < currentPlayer) {
                currentPlayer--;
            }

            players.remove(player);

            updateStats(null);

            Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.PLAYER_LEFT, new GameRoomMessage(this.host, username)));
        }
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
        List<Card> list = new ArrayList<>(stack);  // Stack zu Liste transformieren
        Collections.shuffle(list);  // Liste mischen
        stack.clear();  // Stack löschen

        for (Card card : list) {
            stack.push(card);  // Stack mit gemischten Karten befüllen
        }
    }

    private boolean validatePhase(List<Card> cards, Phase phase) {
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

    private boolean checkPhaseOne(List<Card> cards) {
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
                if (!Arrays.asList(numbersOfTriplets).contains(card.number())) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    private boolean checkPhaseTwo(List<Card> cards) {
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
                if (!card.number().equals(tripletNumber)) {
                    return false;
                }
            }

            return true;
        }

        return true;
    }

    private boolean checkPhaseThree(List<Card> cards) {
        int quadrupleSize = 4;
        int sequenceSize = 4;

        // Mindestens 8 Karten benötigt
        if (cards.size() < quadrupleSize + sequenceSize) {
            return false;
        }

        // Vierling suchen
        List<Card> quadruple = extractMultiple(cards, quadrupleSize);

        // Alle Karten außer dem Drilling betrachten
        for (Card card : quadruple) {
            cards.remove(card);
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        // Restliche Karten müssen Wert des Drillings haben
        for (Card card : sequence) {
            cards.remove(card);
        }

        CardNumber quadrupleNumber = quadruple.get(0).number();

        if (quadruple.size() == quadrupleSize && sequence.size() == sequenceSize) {
            for (Card card : cards) {
                if (!card.number().equals(quadrupleNumber)) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    private boolean checkPhaseFour(List<Card> cards) {
        int sequenceSize = 7;

        // Mindestens 7 Karten benötigt
        if (cards.size() < sequenceSize) {
            return false;
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        return sequence.size() >= sequenceSize;
    }

    private boolean checkPhaseFive(List<Card> cards) {
        int sequenceSize = 8;

        // Mindestens 8 Karten benötigt
        if (cards.size() < sequenceSize) {
            return false;
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        return sequence.size() >= sequenceSize;
    }

    private boolean checkPhaseSix(List<Card> cards) {
        int sequenceSize = 9;

        // Mindestens 9 Karten benötigt
        if (cards.size() < sequenceSize) {
            return false;
        }

        List<Card> sequence = extractSequence(cards, sequenceSize);

        return sequence.size() >= sequenceSize;
    }

    private boolean checkPhaseSeven(List<Card> cards) {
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
                if (!Arrays.asList(numbersOfQuadruples).contains(card.number())) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    private boolean checkPhaseEight(List<Card> cards) {
        int colorsSize = 7;

        // Mindestens 7 Karten werden benötigt
        if (cards.size() < colorsSize) {
            return false;
        }

        return checkSameColor(cards);
    }

    private boolean checkPhaseNine(List<Card> cards) {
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
            CardNumber[] numbersOfTriplets = new CardNumber[] {tuple.get(0).number(), quintuple.get(0).number()};
            for (Card card : cards) {
                if (!Arrays.asList(numbersOfTriplets).contains(card.number())) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    private boolean checkPhaseTen(List<Card> cards) {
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
            CardNumber[] numbersOfTriplets = new CardNumber[] {triplet.get(0).number(), quintuple.get(0).number()};
            for (Card card : cards) {
                if (!Arrays.asList(numbersOfTriplets).contains(card.number())) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }

    private List<Card> extractMultiple(List<Card> cards, int multiple) {
        for (CardNumber n : CardNumber.values()) {
            List<Card> cardsWithSameNumber = cards.stream().filter(card -> card.number().equals(n)).toList();

            if (cardsWithSameNumber.size() >= multiple) {
                return cardsWithSameNumber.subList(0, multiple);
            }
        }
        return new ArrayList<>();
    }

    private List<Card> extractSequence(List<Card> cards, int lengthOfSequence) {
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

    private boolean checkSameColor(List<Card> cards) {
        CardColor color = cards.get(0).color();

        for (Card card : cards) {
            if (card.color().equals(color)) {
                return false;
            }
        }

        return true;
    }

    private String convertCardToPath(Card card) {
        return card.type().getPath() + (card.color() != null ? card.color().getPath() : "") + (card.number() != null ? card.number().getPath() : "");
    }

    private List<String> convertListToPaths(List<Card> cards) {
        List<String> paths = new ArrayList<>();

        for (Card card : cards) {
            paths.add(convertCardToPath(card));
        }

        return paths;
    }

    private List<StatePlayer> getOpponents(Player player) {
        List<StatePlayer> opponents = new ArrayList<>();

        for (Player gameRoomPlayer : players) {
            if (!gameRoomPlayer.username.equals(player.username)) {
                opponents.add(new StatePlayer(
                        gameRoomPlayer.getHand().size(),
                        convertListToPaths(gameRoomPlayer.getPhase()),
                        gameRoomPlayer.getCurrentPhase(),
                        gameRoomPlayer.getPoints()
                ));
            }
        }

        return opponents;
    }

    private void sendNewGameState() {
        for (Player gameRoomPlayer : players) {
            if (!gameRoomPlayer.isBot) {
                Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.GAME_STATE_CHANGED, new GameState(
                        this.host,
                        gameRoomPlayer.username,
                        convertCardToPath(this.discardPile.peek()),
                        getOpponents(gameRoomPlayer),
                        gameRoomPlayer.getOwnTurn(),
                        convertListToPaths(gameRoomPlayer.getHand()),
                        convertListToPaths(gameRoomPlayer.getPhase()),
                        gameRoomPlayer.getCurrentPhase(),
                        gameRoomPlayer.getPoints()
                )));
            }
        }
    }

    private void updateStats(String winner) {
        for (Player gameRoomPlayer : players) {
            if (!gameRoomPlayer.isBot) {
                manager.updateStats(gameRoomPlayer.username, gameRoomPlayer.username.equals(winner), (int) ChronoUnit.SECONDS.between(startTime, LocalDateTime.now()));
            }
        }
    }
}
