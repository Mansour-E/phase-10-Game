package de.sep.gruppe04.phase10client.game_room;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.GameRoomListener;
import de.sep.gruppe04.phase10client.objects.PlayerButtonListCell;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.*;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
    public Label namePlayer1;
    public Label namePlayer2;
    public Label namePlayer3;
    public Label namePlayer4;
    public Label namePlayer5;


    Turn ownTurn = Turn.WAIT_FOR_TURN;

    static IGameRoom gameRoomStub = null;

    Integer cardClicked = 0;

    GameState currentState = null;


    @FXML
    protected void initialize() {
        //Erstelle Liste mit allen Handkarten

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


        //Erstelle Liste mit Spielern
        List<Label> namePlayerList = new ArrayList<>();

        namePlayerList.add(namePlayer1);
        namePlayerList.add(namePlayer2);
        namePlayerList.add(namePlayer3);
        namePlayerList.add(namePlayer4);
        namePlayerList.add(namePlayer5);

        //ActionHandler Karten

        card0.setOnMousePressed(e -> highlight(card0));
        card1.setOnMousePressed(e -> highlight(card1));
        card2.setOnMousePressed(e -> highlight(card2));
        card3.setOnMousePressed(e -> highlight(card3));
        card4.setOnMousePressed(e -> highlight(card4));
        card5.setOnMousePressed(e -> highlight(card5));
        card6.setOnMousePressed(e -> highlight(card6));
        card7.setOnMousePressed(e -> highlight(card7));
        card8.setOnMousePressed(e -> highlight(card8));
        card9.setOnMousePressed(e -> highlight(card9));
        card10.setOnMousePressed(e -> highlight(card10));

        //ActionHandler Buttons
        drawPileDraw.setOnAction(e -> drawCardPressed(true));
        discardPileDraw.setOnAction(e -> drawCardPressed(false));

        player1Phase1DockUp.setOnAction(e -> dockCard(1, true, true));
        player1Phase1DockDown.setOnAction(e -> dockCard(1, false, true));
        player1Phase2DockUp.setOnAction(e -> dockCard(1, true, false));
        player1Phase2DockDown.setOnAction(e -> dockCard(1, false, false));

        player2Phase1DockUp.setOnAction(e -> dockCard(2, true, true));
        player2Phase1DockDown.setOnAction(e -> dockCard(2, false, true));
        player2Phase2DockUp.setOnAction(e -> dockCard(2, true, false));
        player2Phase2DockDown.setOnAction(e -> dockCard(2, false, false));

        player3Phase1DockUp.setOnAction(e -> dockCard(3, true, true));
        player3Phase1DockDown.setOnAction(e -> dockCard(3, false, true));
        player3Phase2DockUp.setOnAction(e -> dockCard(3, true, false));
        player3Phase2DockDown.setOnAction(e -> dockCard(3, false, false));

        player4Phase1DockUp.setOnAction(e -> dockCard(4, true, true));
        player4Phase1DockDown.setOnAction(e -> dockCard(4, false, true));
        player4Phase2DockUp.setOnAction(e -> dockCard(4, true, false));
        player4Phase2DockDown.setOnAction(e -> dockCard(4, false, false));

        player5Phase1DockUp.setOnAction(e -> dockCard(5, true, true));
        player5Phase1DockDown.setOnAction(e -> dockCard(5, false, true));
        player5Phase2DockUp.setOnAction(e -> dockCard(5, true, false));
        player5Phase2DockDown.setOnAction(e -> dockCard(5, false, false));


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

        List<LobbyPlayer> nameListPlayer = App.getCurrentLobby().getPlayer();

        for (int i = 0; i < nameListPlayer.size(); i++) {
            namePlayerList.get(i).setText((nameListPlayer.get(i).username()));
            System.out.println(nameListPlayer.get(i));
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
              currentState = newGameState;


                // TODO: Methode um alles zu updaten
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
     * Methode zum Ziehen einer Karte
     *
     * @param bool gibt an ob vom Zieh oder Ablagestapel
     */
    @FXML
    protected void drawCardPressed(boolean bool) {
        try {
            Result<Integer> drawCardPressedResult = gameRoomStub.drawCard(App.getCurrentLobby().host, App.getCurrentUser(), bool);

            if (!drawCardPressedResult.isSuccess()) {
                logger.log(Level.WARNING, drawCardPressedResult.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    /**
     * methode zum Andocken einer Karte an eine Phase
     *
     * @param player Playernummer als int
     * @param height oben oder unten anlegen
     * @param phase  phase 0 oder 1
     */
    @FXML
    protected void dockCard(int player, boolean height, boolean phase) {



        if(currentState != null) {

            List<LobbyPlayer> nameListPlayer = App.getCurrentLobby().getPlayer();

            String name = nameListPlayer.get(player).username();

            String card = currentState.ownHand().get(cardClicked);

            try {
                Result<Integer> dockCardResult = gameRoomStub.dockCard(App.getCurrentLobby().host, App.getCurrentUser(), card, name, phase, height);

                if (!dockCardResult.isSuccess()) {
                    logger.log(Level.WARNING, dockCardResult.getError());
                }
            } catch (RemoteException exception) {
                logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                exception.printStackTrace();
            }
        }

    }

    @FXML
    protected void highlight(ImageView imageView) {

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

        cardClicked = imageViewCardList.indexOf(imageView);



        for (ImageView i : imageViewCardList) {
            if(imageView == i){
                i.setOpacity(1.0);
            }
            else{
                i.setStyle(String.valueOf(0.1));
            }
        }
        logger.log(Level.INFO, "KartenNr." + cardClicked);

    }

    @FXML
    protected void onLeavePressed() {
        try {
            Result<Integer> leaveResult = gameRoomStub.leave(App.getCurrentLobby().host, App.getCurrentUser());

            if (leaveResult.isSuccess()) {
                App.setCurrentLobby(null);

                QueueController.updateQueueType(null);
                LobbyListener.setController(null);

                App.switchScene("main_menu/main_menu.fxml");
            } else {
                logger.log(Level.WARNING, leaveResult.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }
}
