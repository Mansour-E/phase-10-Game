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
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

import java.util.logging.Level;
import java.util.logging.Logger;

public class GameRoomController {
    private static final Logger logger = Logger.getLogger("GameRoomController");

    @FXML
    public Label lobbyLabel;
    @FXML
    public TextArea chatArea;
    @FXML
    public Label ownNameLabel;

    //Spieler1
    public Button player1Phase1DockUp;
    public Button player1Phase1DockDown;
    public Button player1Phase2DockUp;
    public Button player1Phase2DockDown;
    public Button player1Phase1;
    public Button player1Phase2;
    public Label player1HandCards;

    //Spieler2

    public Button player2Phase1DockUp;
    public Button player2Phase1DockDown;
    public Button player2Phase2DockUp;
    public Button player2Phase2DockDown;
    public Button player2Phase1;
    public Button player2Phase2;
    public Label player2HandCards;


    //Spieler3

    public Button player3Phase1DockUp;
    public Button player3Phase1DockDown;
    public Button player3Phase2DockUp;
    public Button player3Phase2DockDown;
    public Button player3Phase1;
    public Button player3Phase2;
    public Label player3HandCards;


    //Spieler4

    public Button player4Phase1DockUp;
    public Button player4Phase1DockDown;
    public Button player4Phase2DockUp;
    public Button player4Phase2DockDown;
    public Button player4Phase1;
    public Button player4Phase2;
    public Label player4HandCards;


    //Spieler5

    public Button player5Phase1DockUp;
    public Button player5Phase1DockDown;
    public Button player5Phase2DockUp;
    public Button player5Phase2DockDown;

    public Button player5Phase1;
    public Button player5Phase2;
    public Label player5HandCards;

    //Handkarten und Host

    public HBox hostPhase1;
    public HBox hostPhase2;

    public ImageView card0;
    public ImageView card1;
    public ImageView card2;
    public ImageView card3;
    public ImageView card4;
    public ImageView card5;
    public ImageView card6;
    public ImageView card7;
    public ImageView card8;
    public ImageView card9;
    public ImageView card10;


    //drawPile

    public Button drawPileDraw;

    //discardPile

    public Button discardPileToImage;

    public Button discardPileDraw;


    Turn ownTurn = Turn.WAIT_FOR_TURN;

    static IGameRoom gameRoomStub = null;

    @FXML
    protected void initialize() {
        // Titel-Text setzen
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
     * Ein Spieler hat das Spiel verlassen und muss lokal entfernt werden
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
