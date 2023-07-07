package de.sep.gruppe04.phase10client.game_room;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.GameRoomListener;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Turn;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.util.logging.Level;
import java.util.logging.Logger;

public class GameRoomController {
    private static final Logger logger = Logger.getLogger("GameRoomController");
    static IGameRoom gameRoomStub = null;
    @FXML
    public Label lobbyLabel;
    @FXML
    public TextArea chatArea;
    @FXML
    public Label ownNameLabel;
    Turn ownTurn = Turn.WAIT_FOR_TURN;

    @FXML
    protected void initialize() {
        // Titel-Text setzten
        lobbyLabel.setText("Spielraum von " + App.getCurrentLobby().host);

        // Name setzten
        ownNameLabel.setText(App.getCurrentUser());

        QueueController.updateQueueType(QueueMessageType.GAME_ROOM);
        GameRoomListener.setController(this);

        gameRoomStub = RMIConnection.connectToGameRoom();

        if (gameRoomStub != null) {
            logger.log(Level.INFO, "Client(GameRoom): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(GameRoom): Stub konnte nicht geladen werden");
        }
    }

    /**
     * Der Zustand des Spiels hat sich verändert und muss im Client aktualisiert werden
     *
     * @param newGameState Der neue Zustand des Spiels
     */
    @ExcludeFromCoverage
    public void stateChanged(GameState newGameState) {
        Platform.runLater(() -> {
            if (newGameState.host().equals(App.getCurrentLobby().host) && newGameState.user().equals(App.getCurrentUser())) {
                ownTurn = newGameState.ownTurn();

                updateOwnTurn();
                // TODO: Alles updaten
            }
        });
    }

    /**
     * Ein Spieler aht das Spiel verlassen und muss lokal entfernt werden
     *
     * @param message Nachricht, welche Host und den Spieler, der die Lobby verlassen hat, enthält
     */
    @ExcludeFromCoverage
    public void playerLeft(GameRoomMessage message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host)) {
                // TODO: User aus lokaler Lobby entfernen
            }
        });
    }

    /**
     * Das Spiel hat sich verändert, es muss zu den Spiel-Statistiken gewechselt werden
     *
     * @param message Nachricht, welche Host und Gewinner enthält
     */
    @ExcludeFromCoverage
    public void gameOver(GameRoomMessage message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host)) {
                // TODO: Zu Spiel-Statistiken wechseln
            }
        });
    }

    /**
     * Client hat Nachricht vom Server erhalten, dass jemand eine Nachricht in den Chat gesendet hat.
     *
     * @param message Nachricht mit Absender, Timestamp und eigentlicher Nachricht
     */
    @ExcludeFromCoverage
    public void messageReceived(Message message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host)) {
                logger.log(Level.INFO, "Nachricht von \"{0}\" wurde erhalten", message.sender());

                chatArea.setText(chatArea.getText() + "\n" + message.timestamp() + " - " + message.sender() + "\n" + message.messageText() + "\n");
            }
        });
    }

    private void updateOwnTurn() {
        // TODO: eigene Karten oder Zieh-Stapel aktivieren
    }
}
