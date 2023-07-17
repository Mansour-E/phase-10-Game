package de.sep.gruppe04.phase10client.game_room;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.GameRoomListener;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Turn;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.effect.Effect;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;

import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GameRoomController {
    private static final Logger logger = Logger.getLogger("GameRoomController");

    @FXML
    public Label lobbyLabel;
    @FXML
    public TextArea chatArea;
    @FXML
    public TextField messageField;
    @FXML
    public Label ownNameLabel;

    //Spieler1
    public Button player1Phase1DockUp;
    public Button player1Phase1DockDown;
    public Button player1Phase2DockUp;
    public Button player1Phase2DockDown;
    public HBox player1Phase1;
    public HBox player1Phase2;
    public Label player1HandCards;

    //Spieler2

    public Button player2Phase1DockUp;
    public Button player2Phase1DockDown;
    public Button player2Phase2DockUp;
    public Button player2Phase2DockDown;
    public HBox player2Phase1;
    public HBox player2Phase2;
    public Label player2HandCards;


    //Spieler3

    public Button player3Phase1DockUp;
    public Button player3Phase1DockDown;
    public Button player3Phase2DockUp;
    public Button player3Phase2DockDown;
    public HBox player3Phase1;
    public HBox player3Phase2;
    public Label player3HandCards;


    //Spieler4

    public Button player4Phase1DockUp;
    public Button player4Phase1DockDown;
    public Button player4Phase2DockUp;
    public Button player4Phase2DockDown;
    public HBox player4Phase1;
    public HBox player4Phase2;
    public Label player4HandCards;


    //Spieler5

    public Button player5Phase1DockUp;
    public Button player5Phase1DockDown;
    public Button player5Phase2DockUp;
    public Button player5Phase2DockDown;

    public HBox player5Phase1;
    public HBox player5Phase2;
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

    public ImageView discardPileToImage;

    public Button discardPileDraw;


    Turn ownTurn = Turn.WAIT_FOR_TURN;

    static IGameRoom gameRoomStub = null;


    public void initImageViewCardLists() {
        List<ImageView> imageViewCardList = new ArrayList<>();

        imageViewCardList.add(card0);
        imageViewCardList.add(card1);
        imageViewCardList.add(card2);
        imageViewCardList.add(card3);
        imageViewCardList.add(card4);
        imageViewCardList.add(card5);
        imageViewCardList.add(card6);
        imageViewCardList.add(card7);
        imageViewCardList.add(card8);
        imageViewCardList.add(card9);
        imageViewCardList.add(card10);
    }



    @FXML
    protected void initialize() {
        //Erstelle Liste mit allen Handkarten
        initImageViewCardLists();
        //setze UserData fuer Buttons
        drawPileDraw.setUserData(true);
        discardPileDraw.setUserData(false);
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

        // Listener für Enter-Taste im Text-Eingabe-Feld
        messageField.setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode().equals(KeyCode.ENTER)) {
                String timestamp = new SimpleDateFormat("HH:mm:ss").format(Calendar.getInstance().getTime());

                try {
                    gameRoomStub.sendMessage(new Message(App.getCurrentLobby().host, messageField.getText(), timestamp, App.getCurrentUser()));

                    messageField.setText("");
                } catch (RemoteException exception) {
                    logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                    exception.printStackTrace();
                }
            }
        });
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

    //alle Buttons

    /**
     * Button zum Ziehen vom DrawPile
     */
    @FXML
    protected void drawCardPressed(){

        try {
            Result<Integer> drawCardPressedResult = gameRoomStub.drawCard(App.getCurrentLobby().host, App.getCurrentUser(), true);

            if (!drawCardPressedResult.isSuccess()) {
                logger.log(Level.WARNING, drawCardPressedResult.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    /**
     * Button zum Ziehen vom DiscardPile
     */
    @FXML
    protected void drawCardPressedDiscard(){


        try {
            Result<Integer> drawCardPressedDiscard = gameRoomStub.drawCard(App.getCurrentLobby().host, App.getCurrentUser(), false);

            if (!drawCardPressedDiscard.isSuccess()) {
                logger.log(Level.WARNING, drawCardPressedDiscard.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    /**
     * Button zum Anlegen an Phase
     */




}
