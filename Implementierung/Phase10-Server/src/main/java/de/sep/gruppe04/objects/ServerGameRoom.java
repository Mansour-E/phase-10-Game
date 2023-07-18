package de.sep.gruppe04.objects;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.implementations.Queue;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.objects.*;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

import static de.sep.gruppe04.utils.PhaseValidator.appendToPhase;
import static de.sep.gruppe04.utils.PhaseValidator.validatePhase;

/**
 * Die Klasse ServerGameRoom repräsentiert einen Spielraum auf dem Server, in dem ein Spiel gespielt wird.
 * Sie enthält die folgenden Eigenschaften: Room Host(username), Karten auf dem Tisch, Startzeit, aktuelle Anzahl der Spieler,
 * Stapel der zu ziehenden Karten, Stapel der abgelegten Karten und Liste der Spieler
 */
public class ServerGameRoom {
    public final String host;
    private final List<Card> cards = new ArrayList<>();
    private final LocalDateTime startTime;
    private final List<Player> players;
    DBPlayerManager manager = new DBPlayerManager();
    private int currentPlayer;
    private Deque<Card> drawPile = new LinkedList<>();
    private Deque<Card> discardPile = new LinkedList<>();

    private int ready;

    /**
     * Konstruktor zum Testen.
     * Erstellt einen neuen Spielraum mit Spielern
     *
     * @param host    Der Ersteller des Spielraums
     * @param players Eine Liste der Spieler, die sich im Raum befinden
     * @param manager Gemockter Manager
     */
    public ServerGameRoom(String host, List<Player> players, DBPlayerManager manager) {
        this(host, players);

        this.manager = manager;
    }

    /**
     * Erstellt einen neuen Spielraum mit Spielern
     *
     * @param host    Der Ersteller des Spielraums
     * @param players Eine Liste der Spieler, die sich im Raum befinden
     */
    public ServerGameRoom(String host, List<Player> players) {
        this.host = host;
        this.startTime = LocalDateTime.now();
        this.players = players;
        this.currentPlayer = 0;
        this.ready = 0;

        setGameRoomForBots();
    }

    public void readyUp() {
        ready++;

        int nrHumans = 0;

        for (Player player : players) {
            if (player instanceof HumanPlayer) nrHumans++;
        }

        if (ready >= nrHumans) {
            Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, "Alle Spieler sind beigetreten. Das Spiel wird nun gestartet", getTimestamp(), "Server")));

            initializeCards(); // Initialisiert die Karten
            resetGame(); // Mischt den Nachziehstapel und lässt alle 10 Karten ziehen
        }
    }

    /**
     * Lässt einen Nutzer eine Karte ziehen
     *
     * @param username        Nutzer, der eine Karte zieht
     * @param fromDiscardPile Gibt an, ob vom Ablagestapel gezogen wurde
     * @return Ein Result, welches angibt, ob das Ziehen erfolgreich war
     */
    public Result<Integer> drawCard(String username, boolean fromDiscardPile) {
        Player player = null;

        for (Player p : players) {
            if (p.username.equals(username)) {
                player = p;
            }
        }

        if (player != null) {
            if (player.getOwnTurn() == Turn.DRAW) {
                return handleDraw(fromDiscardPile, player);
            } else {
                return new Result<>("Ziehen ist nur am Anfang des eigenen Zugs möglich");
            }
        } else {
            return new Result<>("Nutzer \"" + username + "\" nicht in GameRoom von \"" + this.host + "\" gefunden");
        }
    }

    /**
     * Lässt einen Nutzer eine Karte ablegen
     *
     * @param username Nutzer, der eine Karte ablegt
     * @param card     Gibt an, welche Karte abgelegt wird
     * @return Ein Result, welches angibt, ob das Ablegen erfolgreich war
     */
    public Result<Integer> discardCard(String username, Card card, String userToSkip) {
        Player player = null;

        for (Player p : players) {
            if (p.username.equals(username)) {
                player = p;
            }
        }

        if (player != null) {
            if (player.getOwnTurn() == Turn.AFTER_DRAW) {
                List<Card> hand = player.getHand();
                hand.remove(card);
                player.updateHand(hand);

                Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, player.username + " hat eine Karte abgelegt", getTimestamp(), "Server")));

                checkForSkip(card, userToSkip);

                checkForRoundOver(player);

                return new Result<>(0);
            } else {
                return new Result<>("Karte ablegen ist nur im eigenen Zug nach dem Ziehen möglich");
            }
        } else {
            return new Result<>("Nutzer \"" + username + "\" nicht in GameRoom von \"" + this.host + "\" gefunden");
        }
    }

    /**
     * Lässt einen Nutzer eine Karte an eine Phase anlegen
     *
     * @param username       Nutzer, der eine Karte ablegt
     * @param card           Gibt an, welche Karte angelegt wird
     * @param usernameToDock Nutzer, an dessen Phase eine Karte angelegt wird
     * @param appendToPart1  Gibt an, ob die Karte an den ersten Teil der Phase angelegt werden soll
     * @param appendToFront  Gibt an, ob die Karte vorne an die Phase angedockt werden soll
     * @return Ein Result, welches angibt, ob das Andocken erfolgreich war
     */
    public Result<Integer> dockCard(String username, Card card, String usernameToDock, boolean appendToPart1, boolean appendToFront) {
        Player[] player = extractDockPlayers(username, usernameToDock);

        if (player[0] != null) {
            if (player[0].getOwnTurn() == Turn.AFTER_DRAW && !player[0].getPhase().get(0).isEmpty()) {
                if (player[1] != null) {
                    if (!player[1].getPhase().get(0).isEmpty()) {
                        Result<AppendType> result = appendToPhase(player[1].getPhase().get(0), player[1].getPhase().get(1), player[1].getCurrentPhase(), card, appendToPart1, appendToFront);

                        return handleDock(result, player[0], player[1], card, appendToPart1, appendToFront);
                    } else {
                        return new Result<>("Das Andocken ist nur möglich, wenn der Spieler, an den angedockt werden soll, auch eine Phase ausgespielt hat");
                    }
                } else {
                    return new Result<>("Nutzer \"" + usernameToDock + "\" nicht in GameRoom von \"" + this.host + "\" gefunden");
                }
            } else {
                return new Result<>("Andocken ist nur im eigenen Zug nach dem Ziehen möglich, während man selbst eine Phase ausgespielt hat");
            }
        } else {
            return new Result<>("Nutzer \"" + username + "\" nicht in GameRoom von \"" + this.host + "\" gefunden");
        }
    }

    /**
     * Lässt einen Nutzer eine Phase ausspielen
     *
     * @param username    Nutzer, der eine Phase ausspielt
     * @param phaseToPlay Gibt an welche Karten als Phase ausgespielt werden sollen
     * @return Ein Result, welches angibt, ob das Ausspielen der Phase erfolgreich war
     */
    public Result<Integer> playPhase(String username, List<List<Card>> phaseToPlay) {
        Player player = null;

        for (Player p : players) {
            if (p.username.equals(username)) {
                player = p;
            }
        }

        if (player != null) {
            if (player.getOwnTurn() == Turn.AFTER_DRAW && player.getPhase().get(0).isEmpty()) {
                if (validatePhase(phaseToPlay.get(0), phaseToPlay.get(1), player.getCurrentPhase())) {
                    return handePlayPhase(player, phaseToPlay);
                } else {
                    return new Result<>("Die Phase war nicht valide");
                }
            } else {
                return new Result<>("Phase ausspielen nur im eigenen Zug möglich, wenn man noch keine Phase ausgespielt hat");
            }
        } else {
            return new Result<>("Nutzer \"" + username + "\" nicht in GameRoom von \"" + this.host + "\" gefunden");
        }
    }

    /**
     * Lässt einen Nutzer den Raum verlassen
     *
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
                nextPlayer();
            } else if (players.indexOf(player) < currentPlayer) {
                currentPlayer--;
            }

            players.remove(player);

            manager.updateStats(player.username, false, (int) ChronoUnit.SECONDS.between(startTime, LocalDateTime.now()));

            Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, username + " hat den Spielraum verlassen", getTimestamp(), "Server")));

            sendNewGameState();

            checkEmptyGameRoom();
        }
    }

    /**
     * Hilfsfunktion initialisiert alle Karten und füllt damit den Nachziehstapel
     */
    @ExcludeFromCoverage
    private void initializeCards() {
        Card jokerCard = new Card(CardType.JOKER, null, null);
        for (int i = 0; i < 8; i++) {
            cards.add(jokerCard);
        }

        Card skipCard = new Card(CardType.SKIP, null, null);
        for (int i = 0; i < 4; i++) {
            cards.add(skipCard);
        }

        // Iteriere über alle CardNumbers
        for (CardNumber number : CardNumber.values()) {
            // Iteriere über alle CardColors
            for (CardColor color : CardColor.values()) {
                Card card = new Card(CardType.NUMBER_CARD, color, number);
                cards.add(card);
                cards.add(card);
            }
        }
    }

    /**
     * Mischt eine Deque von Karten
     *
     * @param queue die Queue, welche gemischt werden soll
     */
    @ExcludeFromCoverage
    private void shuffle(Deque<Card> queue) {
        List<Card> list = new ArrayList<>(queue);  // Queue zu Liste transformieren
        Collections.shuffle(list);  // Liste mischen
        queue.clear();  // Queue löschen

        for (Card card : list) {
            queue.push(card);  // Queue mit gemischten Karten befüllen
        }
    }

    /**
     * Legt diesen Spielraum als Spielraum für alle Bots in diesem Raum fest
     */
    @ExcludeFromCoverage
    private void setGameRoomForBots() {
        for (Player gameRoomPlayer : players) {
            if (gameRoomPlayer instanceof Bot bot) {
                bot.setGameRoom(this);
            }
        }
    }

    /**
     * Mischt den Nachziehstapel.
     * Teilt die Handkarten aus.
     * Legt die oberste Karte auf den Ablagestapel
     */
    @ExcludeFromCoverage
    private void resetGame() {
        // Nachziehstapel zurücksetzten
        drawPile = new LinkedList<>(cards);
        shuffle(drawPile);

        // Karten austeilen
        for (Player gameRoomPlayer : players) {
            if (!gameRoomPlayer.getPhase().get(0).isEmpty()) {
                gameRoomPlayer.advancePhase();
            }

            gameRoomPlayer.updatePhase(List.of(new ArrayList<>(), new ArrayList<>()));

            List<Card> hand = new ArrayList<>();

            for (int i = 0; i < 10; i++) {
                hand.add(drawPile.pop());
            }

            gameRoomPlayer.updateHand(hand);
        }

        // Oberste Karte auf den Nachziehstapel legen
        discardPile = new LinkedList<>(Collections.singletonList(drawPile.pop()));

        nextPlayer();

        sendNewGameState();
    }

    /**
     * Führt das Zeihen einer Karte durch
     *
     * @param fromDiscardPile Gibt an, ob vom Ablagestapel gezogen wurde
     * @param player          Nutzer, der eine Karte zieht
     * @return Ein Result, welches angibt, ob das Ziehen erfolgreich war
     */
    @ExcludeFromCoverage
    private Result<Integer> handleDraw(boolean fromDiscardPile, Player player) {
        List<Card> hand = player.getHand();

        if (fromDiscardPile) {
            if (discardPile.isEmpty()) {
                return new Result<>("Der Ablagestapel ist leer");
            }

            hand.add(discardPile.pop());
        } else {
            System.out.println(drawPile);
            System.out.println(drawPile.pop());

            hand.add(drawPile.pop());
        }

        player.updateHand(hand);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, player.username + " hat eine Karte vom " + (fromDiscardPile ? "Ablagestapel" : "Nachziehstapel") + " gezogen", getTimestamp(), "Server")));
        sendNewGameState();

        return new Result<>(0);
    }

    /**
     * Lässt einen Nutzer eine Karte an eine Phase anlegen
     *
     * @param result        Das Ergebnis des Anlegens an die Phase
     * @param player        Der Spieler, der eine Karte anlegt
     * @param otherPlayer   Der Spieler, an dessen Phase die Karte angelegt wird
     * @param card          Gibt an, welche Karte angelegt wird
     * @param appendToPart1 Gibt an, ob die Karte an den ersten Teil der Phase angelegt werden soll
     * @param appendToFront Gibt an, ob die Karte vorne an die Phase angedockt werden soll
     * @return Ein Result, welches angibt, ob das Andocken erfolgreich war
     */
    @ExcludeFromCoverage
    private Result<Integer> handleDock(Result<AppendType> result, Player player, Player otherPlayer, Card card, boolean appendToPart1, boolean appendToFront) {
        if (result.isSuccess()) {
            List<Card> hand = player.getHand();
            hand.remove(card);
            player.updateHand(hand);

            List<List<Card>> phase = otherPlayer.getPhase();

            if (appendToFront) {
                phase.get(appendToPart1 ? 0 : 1).add(0, card);
            } else {
                phase.get(appendToPart1 ? 0 : 1).add(card);
            }

            otherPlayer.updatePhase(List.of(new ArrayList<>(phase.get(0)), new ArrayList<>(phase.get(1))));
        } else {
            return new Result<>(result.getError());
        }

        Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, player.username + " hat eine Karte an die Phase von " + otherPlayer.username + " angelegt", getTimestamp(), "Server")));

        if (player.getHand().isEmpty()) {
            roundOver();
        } else {
            sendNewGameState();
        }
        return new Result<>(0);
    }

    /**
     * Bestimmt anhand von Benutzernamen die Spieler, beim Andocken einer Karte
     *
     * @param username       Nutzer, der eine Karte ablegt
     * @param usernameToDock Nutzer, an dessen Phase eine Karte angelegt wird
     * @return Ein Array der beiden Spieler
     */
    @ExcludeFromCoverage
    private Player[] extractDockPlayers(String username, String usernameToDock) {
        Player[] player = new Player[2];

        for (Player p : players) {
            if (p.username.equals(username)) {
                player[0] = p;
            }

            if (p.username.equals(usernameToDock)) {
                player[1] = p;
            }
        }

        return player;
    }

    /**
     * Lässt einen Spieler eine Phase ausspielen
     *
     * @param player      Nutzer, der eine Phase ausspielt
     * @param phaseToPlay Gibt an welche Karten als Phase ausgespielt werden sollen
     * @return Ein Result, welches angibt, ob das Ausspielen der Phase erfolgreich war
     */
    @ExcludeFromCoverage
    private Result<Integer> handePlayPhase(Player player, List<List<Card>> phaseToPlay) {
        List<Card> hand = player.getHand();
        List<List<Card>> phase = List.of(new ArrayList<>(), new ArrayList<>());

        for (Card card : phaseToPlay.get(0)) {
            hand.remove(card);
            phase.get(0).add(card);
        }

        for (Card card : phaseToPlay.get(1)) {
            hand.remove(card);
            phase.get(1).add(card);
        }

        player.updateHand(hand);
        player.updatePhase(phase);

        Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, player.username + " hat eine Phase ausgespielt", getTimestamp(), "Server")));

        if (player.getHand().isEmpty()) {
            roundOver();
        } else {
            sendNewGameState();
        }

        return new Result<>(0);
    }

    /**
     * Gibt alle Gegenspieler eines Spielers als StatePlayer aus
     *
     * @param player Der Spieler, für den die Gegenspieler zurückgegeben werden sollen
     * @return Eine Liste an Gegenspielern mit deren Daten
     */
    @ExcludeFromCoverage
    private List<StatePlayer> getOpponents(Player player) {
        List<StatePlayer> opponents = new ArrayList<>();

        for (Player gameRoomPlayer : players) {
            if (!gameRoomPlayer.username.equals(player.username)) {
                opponents.add(new StatePlayer(
                        gameRoomPlayer.username,
                        gameRoomPlayer.getHand().size(),
                        convertPhaseToPaths(gameRoomPlayer.getPhase()),
                        gameRoomPlayer.getCurrentPhase(),
                        gameRoomPlayer.getPoints()
                ));
            }
        }

        return opponents;
    }

    /**
     * Sendet eine Änderung des GameStates an alle menschlichen Spieler
     */
    @ExcludeFromCoverage
    private void sendNewGameState() {
        for (Player gameRoomPlayer : players) {
            if (gameRoomPlayer instanceof HumanPlayer) {
                Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.GAME_STATE_CHANGED, new GameState(
                        this.host,
                        gameRoomPlayer.username,
                        convertCardToPath(this.discardPile.peek()),
                        getOpponents(gameRoomPlayer),
                        gameRoomPlayer.getOwnTurn(),
                        convertHandToPaths(gameRoomPlayer.getHand()),
                        convertPhaseToPaths(gameRoomPlayer.getPhase()),
                        gameRoomPlayer.getCurrentPhase(),
                        gameRoomPlayer.getPoints()
                )));
            }
        }
    }

    /**
     * Setzt den nächsten Spieler
     */
    @ExcludeFromCoverage
    private void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % players.size();
        if (players.get(currentPlayer).getOwnTurn() == Turn.SKIPPED) {
            players.get(currentPlayer).updateOwnTurn(Turn.WAIT_FOR_TURN);
            nextPlayer();
        } else {
            players.get(currentPlayer).updateOwnTurn(Turn.DRAW);

            Player p = players.get(currentPlayer);

            Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, p.username + " ist nun an der Reihe", getTimestamp(), "Server")));

            if (p instanceof Bot bot) {
                bot.doTurn();
            }
        }
    }

    /**
     * Wird ausgeführt, wenn eine Runde zu Ende ist.
     * Überprüft, ob das Spiel zu Ende ist und fügt die Punkte hinzu falls nicht.
     * Außerdem werden die Karten neu ausgeteilt.
     */
    @ExcludeFromCoverage
    private void roundOver() {
        boolean gameOver = false;

        Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, "Die Runde ist nun beendet, die Punkte werden addiert", getTimestamp(), "Server")));

        for (Player gameRoomPlayer : players) {
            List<Card> hand = gameRoomPlayer.getHand();
            int points = 0;

            for (Card card : hand) {
                points += card.getValue();
            }

            gameRoomPlayer.addPoints(points);

            if (gameRoomPlayer.getCurrentPhase() == Phase.TEN && !gameRoomPlayer.getPhase().get(0).isEmpty()) {
                gameOver = true;
            }
        }

        if (gameOver) {
            for (Player gameRoomPlayer : players) {
                updateStats(gameRoomPlayer.username);
            }

            Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, "Das Spiel wurde beendet", getTimestamp(), "Server")));
            Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.GAME_OVER, this.host));
        } else {
            resetGame();
        }
    }

    /**
     * Aktualisiert die Stats für alle Spieler
     *
     * @param winner Gibt an, wer das Spiel gewonnen hat
     */
    @ExcludeFromCoverage
    private void updateStats(String winner) {
        for (Player gameRoomPlayer : players) {
            if (gameRoomPlayer instanceof HumanPlayer) {
                manager.updateStats(gameRoomPlayer.username, gameRoomPlayer.username.equals(winner), (int) ChronoUnit.SECONDS.between(startTime, LocalDateTime.now()));
            }
        }
    }

    /**
     * Überprüft, ob eine Aussetzen-Karte abgelegt wurde
     *
     * @param card       Die abgelegte Karte
     * @param userToSkip Der Nutzer, der aussetzen muss
     */
    @ExcludeFromCoverage
    private void checkForSkip(Card card, String userToSkip) {
        if (card.type() == CardType.SKIP) {
            Player playerToSkip = null;

            for (Player p : players) {
                if (p.username.equals(userToSkip)) {
                    playerToSkip = p;
                }

                if (playerToSkip != null) {
                    Queue.addMessage(new QueueMessage<>(QueueMessageType.GAME_ROOM, GameRoomListenerType.MESSAGE_SENT, new Message(this.host, userToSkip + " muss seinen nächsten Zug aussetzen", getTimestamp(), "Server")));
                    playerToSkip.updateOwnTurn(Turn.SKIPPED);
                }
            }
        } else {
            discardPile.push(card);
        }
    }

    /**
     * Überprüft, ob die Runde fertig ist
     *
     * @param player Der Spieler der zuletzt am Zug war
     */
    @ExcludeFromCoverage
    private void checkForRoundOver(Player player) {
        if (player.getHand().isEmpty()) {
            roundOver();
        } else {
            players.get(currentPlayer).updateOwnTurn(Turn.WAIT_FOR_TURN);

            nextPlayer();

            sendNewGameState();
        }
    }

    /**
     * Überprüft, ob der GameRoom nur noch aus Bots besteht oder leer ist
     */
    @ExcludeFromCoverage
    private void checkEmptyGameRoom() {
        if (players.isEmpty()) {
            Server.removeGameRoom(this.host);
        }

        boolean onlyBots = true;

        for (Player p : players) {
            if (p instanceof HumanPlayer) {
                onlyBots = false;
                break;
            }
        }

        if (onlyBots) {
            Server.removeGameRoom(this.host);
        }
    }

    /**
     * Konvertiert eine Karte in einen Pfad-String zum Versenden
     *
     * @param card Die Karte, die konvertiert werden soll
     * @return einen String, der den Pfad zur Karte repräsentiert
     */
    @ExcludeFromCoverage
    private String convertCardToPath(Card card) {
        if (card == null) {
            return null;
        }

        return card.type().getPath() + (card.color() != null ? card.color().getPath() : "") + (card.number() != null ? card.number().getPath() : "");
    }

    /**
     * Konvertiert eine Liste von Karte in Pfad-Strings zum Versenden
     *
     * @param cards Die Liste, welche konvertiert werden soll
     * @return eine Liste von Strings, welche die Pfade zu den Karten repräsentieren
     */
    @ExcludeFromCoverage
    private List<List<String>> convertPhaseToPaths(List<List<Card>> cards) {
        List<List<String>> paths = List.of(new ArrayList<>(), new ArrayList<>());

        for (Card card : cards.get(0)) {
            paths.get(0).add(convertCardToPath(card));
        }

        for (Card card : cards.get(1)) {
            paths.get(1).add(convertCardToPath(card));
        }

        return paths;
    }

    /**
     * Konvertiert eine Liste von Karte in Pfad-Strings zum Versenden
     *
     * @param cards Die Liste, welche konvertiert werden soll
     * @return eine Liste von Strings, welche die Pfade zu den Karten repräsentieren
     */
    @ExcludeFromCoverage
    private List<String> convertHandToPaths(List<Card> cards) {
        List<String> paths = new ArrayList<>();

        for (Card card : cards) {
            paths.add(convertCardToPath(card));
        }

        return paths;
    }

    @ExcludeFromCoverage
    private String getTimestamp() {
        return new SimpleDateFormat("HH:mm:ss").format(Calendar.getInstance().getTime());
    }

    // Getter
    public Card getTopCardFromDiscardPile() {
        return discardPile.peek();
    }

    public List<Player> getPlayers() {
        return players;
    }
}
