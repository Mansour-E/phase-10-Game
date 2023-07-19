package de.sep.gruppe04.phase10client.game_room;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.GameRoomListener;
import de.sep.gruppe04.phase10client.objects.PlayerGameStats;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10client.util.ReadyUpThread;
import de.sep.gruppe04.phase10client.util.StatePlayerStatsComparator;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.*;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.io.File;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

@ExcludeFromCoverage
public class GameRoomController {
    private static final Logger logger = Logger.getLogger("GameRoomController");
    private static IGameRoom gameRoomStub = null;
    private final ColorAdjust blackout = new ColorAdjust();
    private final ColorAdjust monochrome = new ColorAdjust();
    private final ColorAdjust normal = new ColorAdjust();
    @FXML
    public Label lobbyLabel;

    @FXML
    public Button leaderBoardButton;
    @FXML
    public Label errorLabel;
    @FXML
    public TextArea chatArea;
    @FXML
    public TextField messageField;
    @FXML
    public Label ownNameLabel;
    @FXML
    public Label ownPhaseLabel;
    // Buttons für Phasenspiel
    @FXML
    public Button playPhase;
    @FXML
    public Button reset;
    @FXML
    public Button activatePhase1;
    @FXML
    public Button activatePhase2;
    // Spieler1
    @FXML
    public Button player1Phase1DockUp;
    @FXML
    public Button player1Phase1DockDown;
    @FXML
    public Button player1Phase2DockUp;
    @FXML
    public Button player1Phase2DockDown;
    @FXML
    public Label player1HandCards;
    // Spieler2
    @FXML
    public Button player2Phase1DockUp;
    @FXML
    public Button player2Phase1DockDown;
    @FXML
    public Button player2Phase2DockUp;
    @FXML
    public Button player2Phase2DockDown;
    @FXML
    public HBox player2Phase1;
    @FXML
    public HBox player2Phase2;
    @FXML
    public Label player2HandCards;
    // Spieler3
    @FXML
    public Button player3Phase1DockUp;
    @FXML
    public Button player3Phase1DockDown;
    @FXML
    public Button player3Phase2DockUp;
    @FXML
    public Button player3Phase2DockDown;
    @FXML
    public HBox player3Phase1;
    @FXML
    public HBox player3Phase2;
    @FXML
    public Label player3HandCards;
    // Spieler4
    @FXML
    public Button player4Phase1DockUp;
    @FXML
    public Button player4Phase1DockDown;
    @FXML
    public Button player4Phase2DockUp;
    @FXML
    public Button player4Phase2DockDown;
    @FXML
    public HBox player4Phase1;
    @FXML
    public HBox player4Phase2;
    @FXML
    public Label player4HandCards;
    // Spieler5
    @FXML
    public Button player5Phase1DockUp;
    @FXML
    public Button player5Phase1DockDown;
    @FXML
    public Button player5Phase2DockUp;
    @FXML
    public Button player5Phase2DockDown;
    @FXML
    public HBox player5Phase1;
    @FXML
    public HBox player5Phase2;
    @FXML
    public Label player5HandCards;
    // Handkarten und Host
    @FXML
    public HBox hostPhase1;
    @FXML
    public HBox hostPhase2;
    @FXML
    public ImageView card0;
    @FXML
    public ImageView card1;
    @FXML
    public ImageView card2;
    @FXML
    public ImageView card3;
    @FXML
    public ImageView card4;
    @FXML
    public ImageView card5;
    @FXML
    public ImageView card6;
    @FXML
    public ImageView card7;
    @FXML
    public ImageView card8;
    @FXML
    public ImageView card9;
    @FXML
    public ImageView card10;
    // DrawPile
    @FXML
    public Button drawPileDraw;
    // DiscardPile
    @FXML
    public ImageView discardPileToImage;
    @FXML
    public Button discardPileDraw;
    @FXML
    public Button discardCard;
    // Label der Namen
    @FXML
    public Label namePlayer1;
    @FXML
    public Label namePlayer2;
    @FXML
    public Label namePlayer3;
    @FXML
    public Label namePlayer4;
    @FXML
    public Label namePlayer5;
    // Checkboxen für Skip
    @FXML
    public CheckBox checkSkipPlayer1;
    @FXML
    public CheckBox checkSkipPlayer2;
    @FXML
    public CheckBox checkSkipPlayer3;
    @FXML
    public CheckBox checkSkipPlayer4;
    @FXML
    public CheckBox checkSkipPlayer5;
    // GridPane Player
    @FXML
    public GridPane gridPanePlayer1;
    @FXML
    public GridPane gridPanePlayer2;
    @FXML
    public GridPane gridPanePlayer3;
    @FXML
    public GridPane gridPanePlayer4;
    @FXML
    public GridPane gridPanePlayer5;
    // Player Phases
    @FXML
    public Label labelPlayer1Phase1;
    @FXML
    public Label labelPlayer1Phase2;
    @FXML
    public Label labelPlayer2Phase1;
    @FXML
    public Label labelPlayer2Phase2;
    @FXML
    public Label labelPlayer3Phase1;
    @FXML
    public Label labelPlayer3Phase2;
    @FXML
    public Label labelPlayer4Phase1;
    @FXML
    public Label labelPlayer4Phase2;
    @FXML
    public Label labelPlayer5Phase1;
    @FXML
    public Label labelPlayer5Phase2;
    // User Objects
    @FXML
    public Label ownPhase1;
    @FXML
    public Label ownPhase2;
    @FXML
    public ImageView ownPhase1LeftImageView;
    @FXML
    public ImageView ownPhase1RightImageView;
    @FXML
    public ImageView ownPhase2LeftImageView;
    @FXML
    public ImageView ownPhase2RightImageView;
    @FXML
    public ImageView player1Phase1LeftImageView;
    @FXML
    public ImageView player1Phase1RightImageView;
    @FXML
    public ImageView player1Phase2LeftImageView;
    @FXML
    public ImageView player1Phase2RightImageView;
    @FXML
    public ImageView player2Phase1LeftImageView;
    @FXML
    public ImageView player2Phase1RightImageView;
    @FXML
    public ImageView player2Phase2LeftImageView;
    @FXML
    public ImageView player2Phase2RightImageView;
    @FXML
    public ImageView player3Phase1LeftImageView;
    @FXML
    public ImageView player3Phase1RightImageView;
    @FXML
    public ImageView player3Phase2LeftImageView;
    @FXML
    public ImageView player3Phase2RightImageView;
    @FXML
    public ImageView player4Phase1LeftImageView;
    @FXML
    public ImageView player4Phase1RightImageView;
    @FXML
    public ImageView player4Phase2LeftImageView;
    @FXML
    public ImageView player4Phase2RightImageView;
    @FXML
    public ImageView player5Phase1LeftImageView;
    @FXML
    public ImageView player5Phase1RightImageView;
    @FXML
    public ImageView player5Phase2LeftImageView;
    @FXML
    public ImageView player5Phase2RightImageView;
    // Liste aller Punkte labels
    @FXML
    public Label player1Points;
    @FXML
    public Label player2Points;
    @FXML
    public Label player3Points;
    @FXML
    public Label player4Points;
    @FXML
    public Label player5Points;
    private List<ImageView> imageViewCardList = null;
    private List<Label> namePlayerList = null;
    private List<CheckBox> skipCheckBoxList = null;
    private List<GridPane> playerGrids = null;
    private List<Label> handLabel = null;
    private List<Label> pointLabels = null;
    private GameState currentState = null;
    private int cardClicked = -1;
    // Objekte für Phasen
    private List<String> phase1List = new ArrayList<>();
    private List<String> phase2List = new ArrayList<>();
    private Integer highlightType = 0;

    @FXML
    protected void initialize() {
        imageViewCardList = Arrays.asList(card0, card1, card2, card3, card4, card5, card6, card7, card8, card9, card10);
        namePlayerList = Arrays.asList(namePlayer1, namePlayer2, namePlayer3, namePlayer4, namePlayer5);
        skipCheckBoxList = Arrays.asList(checkSkipPlayer1, checkSkipPlayer2, checkSkipPlayer3, checkSkipPlayer4, checkSkipPlayer5);
        playerGrids = Arrays.asList(gridPanePlayer1, gridPanePlayer2, gridPanePlayer3, gridPanePlayer4, gridPanePlayer5);
        handLabel = Arrays.asList(player1HandCards, player2HandCards, player3HandCards, player4HandCards, player5HandCards);
        pointLabels = Arrays.asList(player1Points, player2Points, player3Points, player4Points, player5Points);
        //ActionHandler scoreBoard
        leaderBoardButton.setOnAction(e -> leaderBoard());

        //ActionHandler Karten
        for (ImageView card : imageViewCardList) {
            card.setOnMousePressed(e -> highlight(card));
        }

        for (CheckBox skipBox : skipCheckBoxList) {
            skipBox.setOnAction(e -> skipPlayerSelected(skipBox));
        }

        skipSelected(false);

        //ActionHandler Buttons und stuff
        drawPileDraw.setOnAction(e -> drawCardPressed(false));
        discardPileDraw.setOnAction(e -> drawCardPressed(true));
        discardCard.setOnAction(e -> discardCurrentCard());

        blackout.setBrightness(-0.5);
        monochrome.setSaturation(-1.0);
        normal.setBrightness(0);

        chatArea.textProperty().addListener((observable, oldValue, newValue) -> chatArea.setScrollTop(Double.MAX_VALUE));

        //PhaseButtons
        reset.setOnAction(e -> {
            highlightType = 0;
            resetPhase();
            phase1List = new ArrayList<>();
            phase2List = new ArrayList<>();
        });

        activatePhase1.setOnAction(e -> {
            highlightType = 1;
            cardClicked = -1;
            for (ImageView i : imageViewCardList) {
                i.setOpacity(1.0);
            }
            skipSelected(false);
        });

        activatePhase2.setOnAction(e -> {
            highlightType = 2;
            cardClicked = -1;
            for (ImageView i : imageViewCardList) {
                i.setOpacity(1.0);
            }
            skipSelected(false);
        });

        playPhase.setOnAction(e -> {
            try {
                Result<Integer> playPhaseResult = gameRoomStub.playPhase(App.getCurrentLobby().host, App.getCurrentUser(), buildPhaseList());

                if (playPhaseResult.isSuccess()) {
                    errorLabel.setText("");
                    for (ImageView i : imageViewCardList) {
                        i.setOpacity(1.0);
                        i.setEffect(normal);
                    }
                    skipSelected(false);
                } else {
                    errorLabel.setText(playPhaseResult.getError());
                    logger.log(Level.INFO, playPhaseResult.getError());
                }
            } catch (RemoteException exception) {
                errorLabel.setText("Fehler bei Kommunikation mit Server");
                logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                exception.printStackTrace();
            }
        });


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

        for (int i = 0; i < 5; i++) {
            for (Node node : playerGrids.get(i).getChildren()) {
                node.setVisible(false);
            }
        }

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
                    errorLabel.setText("Fehler bei Kommunikation mit Server");
                    logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                    exception.printStackTrace();
                }
            }
        });

        ReadyUpThread.readyUp(gameRoomStub);
    }

    /**
     * Wird ausgeführt, wenn der Spieler den "Verlassen"-Knopf drückt
     */
    @FXML
    protected void onLeavePressed() {
        try {
            Result<Integer> leaveResult = gameRoomStub.leave(App.getCurrentLobby().host, App.getCurrentUser());

            if (leaveResult.isSuccess()) {
                errorLabel.setText("");
                App.setCurrentLobby(null);

                QueueController.updateQueueType(null);
                GameRoomListener.setController(null);

                App.switchScene("main_menu/main_menu.fxml");
            } else {
                errorLabel.setText(leaveResult.getError());
                logger.log(Level.WARNING, leaveResult.getError());
            }
        } catch (RemoteException exception) {
            errorLabel.setText("Fehler bei Kommunikation mit Server");
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    /**
     * Methode zum Ziehen einer Karte
     *
     * @param bool gibt an, ob vom Zieh oder Ablagestapel
     */
    @FXML
    protected void drawCardPressed(boolean bool) {
        try {
            Result<Integer> drawCardPressedResult = gameRoomStub.drawCard(App.getCurrentLobby().host, App.getCurrentUser(), bool);

            if (!drawCardPressedResult.isSuccess()) {
                errorLabel.setText(drawCardPressedResult.getError());
                logger.log(Level.WARNING, drawCardPressedResult.getError());
            } else {
                errorLabel.setText("");
            }
        } catch (RemoteException exception) {
            errorLabel.setText("Fehler bei Kommunikation mit Server");
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    /**
     * Methode zum Andocken einer Karte an eine Phase
     *
     * @param player Player-Nummer als int
     * @param height oben oder unten anlegen
     * @param phase  phase 0 oder 1
     */
    @FXML
    protected void dockCard(int player, boolean height, boolean phase) {
        if (currentState != null) {

            List<LobbyPlayer> nameListPlayer = App.getCurrentLobby().getPlayer();

            String name = nameListPlayer.get(player).username();

            String card = currentState.ownHand().get(cardClicked);

            try {
                Result<Integer> dockCardResult = gameRoomStub.dockCard(App.getCurrentLobby().host, App.getCurrentUser(), card, name, phase, height);

                if (!dockCardResult.isSuccess()) {
                    errorLabel.setText(dockCardResult.getError());
                    logger.log(Level.WARNING, dockCardResult.getError());
                } else {
                    errorLabel.setText("");
                }
            } catch (RemoteException exception) {
                errorLabel.setText("Fehler bei Kommunikation mit Server");
                logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                exception.printStackTrace();
            }
        }

    }

    /**
     * Hilfsfunktion highlightet die gerade ausgewählte Karte
     *
     * @param imageView Karte die angeklickt wurde
     */
    @FXML
    protected void highlight(ImageView imageView) {
        int cardNumber = imageViewCardList.indexOf(imageView);

        switch (highlightType) {
            case 0 -> {
                resetPhase();
                for (ImageView i : imageViewCardList) {
                    if (imageView == i) {
                        i.setOpacity(1.0);
                    } else {
                        i.setOpacity(0.5);
                    }
                }

                cardClicked = cardNumber;

                skipSelected(currentState.ownHand().get(cardNumber).equals("skip.png"));
            }
            case 1 -> {
                if (imageView.getEffect() == null || !imageView.getEffect().equals(blackout)) {
                    if (imageView.getEffect() != null && imageView.getEffect().equals(monochrome)) {
                        phase2List.remove(currentState.ownHand().get(cardNumber));
                    }

                    imageView.setEffect(blackout);
                    phase1List.add(currentState.ownHand().get(cardNumber));
                } else {
                    imageView.setEffect(normal);
                    phase1List.remove(currentState.ownHand().get(cardNumber));
                }

            }
            case 2 -> {
                if (imageView.getEffect() == null || !imageView.getEffect().equals(monochrome)) {
                    if (imageView.getEffect() != null && imageView.getEffect().equals(blackout)) {
                        phase1List.remove(currentState.ownHand().get(cardNumber));
                    }

                    imageView.setEffect(monochrome);
                    phase2List.add(currentState.ownHand().get(cardNumber));
                } else {
                    imageView.setEffect(normal);
                    phase2List.remove(currentState.ownHand().get(cardNumber));
                }
            }
            default -> logger.log(Level.WARNING, "Invalider Highlight-Typ aufgerufen");
        }
    }

    /**
     * Der Zustand des Spiels hat sich verändert und muss im Client aktualisiert werden
     *
     * @param newGameState Der neue Zustand des Spiels
     */
    public void stateChanged(GameState newGameState) {
        Platform.runLater(() -> {
            if (newGameState.host().equals(App.getCurrentLobby().host) && newGameState.user().equals(App.getCurrentUser())) {
                currentState = newGameState;

                sitDownPlayer();
                updateHandCards();
                updateDiscardPile();
                updateHands();
                updatePhases();
                updatePoints();
                updateOwnPhase();
            }
        });
    }

    /**
     * Das Spiel hat sich verändert, es muss zu den Spiel-Statistiken gewechselt werden
     *
     * @param host Der Host des GameRooms
     */
    public void gameOver(String host) {
        Platform.runLater(() -> {
            if (host.equals(App.getCurrentLobby().host) && currentState != null) {
                List<PlayerGameStats> playerStats = new ArrayList<>();
                playerStats.add(new PlayerGameStats(App.getCurrentUser(), currentState.ownCurrentPhase().getValue(), currentState.ownPoints()));

                for (StatePlayer opponent : currentState.opponents()) {
                    playerStats.add(new PlayerGameStats(opponent.username(), opponent.currentPhase().getValue(), opponent.points()));
                }

                App.setPlayerGameStatsList(playerStats);
                App.setCurrentLobby(null);
                QueueController.updateQueueType(null);
                GameRoomListener.setController(null);

                App.switchScene("game_room/after_game.fxml");
            }
        });
    }

    /**
     * Client hat Nachricht vom Server erhalten, dass jemand eine Nachricht in den Chat gesendet hat.
     *
     * @param message Nachricht mit Absender, Timestamp und eigentlicher Nachricht
     */
    public void messageReceived(Message message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host)) {
                logger.log(Level.INFO, "Nachricht von \"{0}\" wurde erhalten", message.sender());

                chatArea.setText(chatArea.getText() + "\n" + message.timestamp() + " - " + message.sender() + "\n" + message.messageText() + "\n");
            }
        });
    }

    /**
     * Spieler wirft die aktuell ausgewählte Karte ab
     */
    private void discardCurrentCard() {
        if (cardClicked >= 0) {
            String currentUser = App.getCurrentUser();
            String card = currentState.ownHand().get(cardClicked);
            if (currentState.user().equals(currentUser)) {
                String userToSkip = "";

                // Spieler muss einen Spieler zum skippen ausgewählt haben
                if (card.equals("skip.png")) {
                    for (CheckBox skipBox : skipCheckBoxList) {
                        if (skipBox.isSelected()) {
                            userToSkip = namePlayerList.get(skipCheckBoxList.indexOf(skipBox)).getText();
                            break;
                        }
                    }

                    if (userToSkip.isEmpty()) {
                        errorLabel.setText("Du muss einen Spieler zum skippen auswählen");
                        return;
                    } else {
                        errorLabel.setText("");
                    }
                }

                try {
                    Result<Integer> discardResult = gameRoomStub.discardCard(App.getCurrentLobby().host, currentUser, card, userToSkip);

                    if (!discardResult.isSuccess()) {
                        errorLabel.setText(discardResult.getError());
                        logger.log(Level.WARNING, discardResult.getError());
                    } else {
                        errorLabel.setText("");
                    }
                } catch (RemoteException exception) {
                    errorLabel.setText("Fehler bei Kommunikation mit Server");
                    logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                    exception.printStackTrace();

                }
            }

            cardClicked = -1;
            for (ImageView i : imageViewCardList) {
                i.setOpacity(1.0);
            }
            skipSelected(false);
        }
    }

    /**
     * Hilfsfunktion: setzt alle Spieler an Tisch und passt Größe der Lobby an
     */
    private void sitDownPlayer() {
        if (currentState != null) {
            String ownName = App.getCurrentUser();
            List<LobbyPlayer> playerList = App.getCurrentLobby().getPlayer();

            for (int i = 0; i < playerList.size(); i++) {
                if (Objects.equals(playerList.get(i).username(), ownName)) {
                    playerList.remove(i);
                    break;
                }
            }

            int player = playerList.size();

            for (int i = 0; i < player; i++) {
                for (Node node : playerGrids.get(i).getChildren()) {
                    node.setVisible(true);
                }

                namePlayerList.get(i).setText(playerList.get(i).username());
            }
            for (int i = player; i < 5; i++) {
                for (Node node : playerGrids.get(i).getChildren()) {
                    node.setVisible(false);
                }
            }
        }
    }

    /**
     * Hilfsfunktion: updatet Handkarten
     */
    private void updateHandCards() {
        if (currentState != null && Objects.equals(currentState.user(), App.getCurrentUser())) {
            List<String> handCards = currentState.ownHand();
            File imageFolder = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource("images")).getFile());
            for (int i = 0; i < handCards.size(); i++) {
                File image = new File(imageFolder, handCards.get(i));
                imageViewCardList.get(i).setImage(new Image(String.valueOf(image.toURI())));
                imageViewCardList.get(i).setVisible(true);
            }
            for (int i = handCards.size(); i < 11; i++) {
                imageViewCardList.get(i).setVisible(false);
            }
        }
    }

    /**
     * Hilfsfunktion: updatet den Ablagestapel
     */
    private void updateDiscardPile() {
        if (currentState != null) {
            String discardPile = currentState.discardPile();

            File imageFolder = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource("images")).getFile());

            if (discardPile != null) {
                File image = new File(imageFolder, discardPile);
                discardPileToImage.setImage(new Image(String.valueOf(image.toURI())));
            }
        }
    }

    /**
     * Hilfsfunktion: updatet Handkarten Mitspieler
     */
    private void updateHands() {
        if (currentState != null) {
            List<StatePlayer> opponents = currentState.opponents();
            for (StatePlayer opponentPlayer : opponents) {
                String oppositeUser = opponentPlayer.username();
                for (int i = 0; i < namePlayerList.size(); i++) { // Gibt ein opponentPlayer == einem Bot am Tisch?
                    if (namePlayerList.get(i).getText().equals(oppositeUser)) {
                        handLabel.get(i).setText(opponentPlayer.hand() + " Handkarten"); // Gib im gleichen Grid die Handkarten aus
                    }
                }

            }
        }
    }

    /**
     * Hilfsfunktion: updatet Punkte der Gegner
     */
    private void updatePoints() {
        if (currentState != null) {
            List<StatePlayer> opponents = currentState.opponents();
            for (StatePlayer opponentPlayer : opponents) {
                String oppositeUser = opponentPlayer.username();
                for (int i = 0; i < namePlayerList.size(); i++) { // Gibt ein opponentPlayer == einem Bot am Tisch?
                    if (namePlayerList.get(i).getText().equals(oppositeUser)) {
                        String points = String.valueOf(opponentPlayer.points());

                        pointLabels.get(i).setText(points + " Punkte"); // Gib im gleichen Grid die Handkarten aus
                    }
                }

            }
        }
    }

    /**
     * Hilfsfunktion: updatet alle ausgespielte Phasen
     */
    private void updatePhases() {
        String ownName = App.getCurrentUser(); // Der Spieler am PC
        List<LobbyPlayer> playerList = App.getCurrentLobby().getPlayer(); //Liste Spieler Lobby ohne ownName
        List<StatePlayer> opponentList = currentState.opponents();

        for (int i = 0; i < playerList.size(); i++) {
            if (Objects.equals(playerList.get(i).username(), ownName)) {
                playerList.remove(i);
                break;
            }
        }

        File imageFolder = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource("images")).getFile()); //ImageFolder
        if (currentState != null) {
            if (currentState.user().equals(ownName)) { // Fall, dass ownName gerade dran ist
                Phase currentPhase = currentState.ownCurrentPhase();
                String phase1 = translateCurrentPhase(currentPhase).get(0);// String phase1
                String phase2 = translateCurrentPhase(currentPhase).get(1);// string phase2

                // Update eigene Phase
                ownPhase1.setText(phase1);
                ownPhase2.setText(phase2);
                if (!currentState.ownPhase().get(0).isEmpty()) { // Fall Karten in Phase1 nicht Empty ist
                    File phase1First = new File(imageFolder, currentState.ownPhase().get(0).get(0));
                    File phase1Second = new File(imageFolder, currentState.ownPhase().get(0).get(currentState.ownPhase().get(0).size() - 1));


                    ownPhase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                    ownPhase1RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));

                }
                if (!currentState.ownPhase().get(0).isEmpty()) {
                    File phase2first = new File(imageFolder, currentState.ownPhase().get(1).get(0));
                    File phase2Second = new File(imageFolder, currentState.ownPhase().get(1).get(currentState.ownPhase().get(0).size() - 1));

                    ownPhase2LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                    ownPhase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
                }
            } else {
                File phase1First = new File(imageFolder, "back.png");
                File phase1Second = new File(imageFolder, "back.png");

                ownPhase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                ownPhase1RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));

                ownPhase2LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                ownPhase2RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
            }
        }

        for (StatePlayer opponent : opponentList) {
            List<List<String>> currentPhase = opponent.phase();

            String phase1 = translateCurrentPhase(opponent.currentPhase()).get(0);
            String phase2 = translateCurrentPhase(opponent.currentPhase()).get(1);
            File phase1First = new File(imageFolder, "back.png");
            File phase1Second = new File(imageFolder, "back.png");
            File phase2first = new File(imageFolder, "back.png");
            File phase2Second = new File(imageFolder, "back.png");

            if (!currentPhase.get(0).isEmpty()) {
                phase1First = new File(imageFolder, currentPhase.get(0).get(0));
                phase1Second = new File(imageFolder, currentPhase.get(0).get(currentPhase.get(0).size() - 1));
            }
            if (!currentPhase.get(1).isEmpty()) {
                phase2first = new File(imageFolder, currentPhase.get(1).get(0));
                phase2Second = new File(imageFolder, currentPhase.get(1).get(currentPhase.get(1).size() - 1));
            }
            int playerNumber = -1;
            for (int i = 0; i < playerList.size(); i++) {
                if (opponent.username().equals(playerList.get(i).username())) {
                    playerNumber = i;
                    break;
                }
            }

            changePhaseCards(playerNumber, phase1First, phase1Second, phase2first, phase2Second, phase1, phase2);

        }
    }

    /**
     * Setzt den Hinweis, welche Karten man für die aktuelle Phase benötigt
     */
    private void updateOwnPhase() {
        if (currentState != null) {
            ownPhaseLabel.setText(switch (currentState.ownCurrentPhase()) {
                case ONE -> "2 Drillinge";
                case TWO -> "1 Drilling & 1 Vierer-Folge";
                case THREE -> "1 Vierling & 1 Vierer-Folge";
                case FOUR -> "Siebener-Folge";
                case FIVE -> "Achter-Folge";
                case SIX -> "Neuner-Folge";
                case SEVEN -> "2 Vierlinge";
                case EIGHT -> "7 Karten einer Farbe";
                case NINE -> "1 Fünfling & 1 Zwilling";
                case TEN -> "1 Fünfling & 1 Drilling";
            });
        }
    }

    /**
     * Aktualisiert die Randkarten der ausgespielten Phasen der Gegner
     * @param numberPlayer Der Spieler der aktualisiert werden soll
     * @param phase1First Die Karte die unten am ersten Teil der Phase liegt
     * @param phase1Second Die Karte die oben am ersten Teil der Phase liegt
     * @param phase2first Die Karte die unten am zweiten Teil der Phase liegt
     * @param phase2Second Die Karte die oben am zweiten Teil der Phase liegt
     * @param phase1 Kartenkombinationsbezeichnung des ersten Teils der Phase
     * @param phase2 Kartenkombinationsbezeichnung des zweiten Teils der Phase
     */
    private void changePhaseCards(int numberPlayer, File phase1First, File phase1Second, File phase2first, File phase2Second, String phase1, String phase2) {
        switch (numberPlayer) { // füge Karten an geeigneter Stelle ein
            case 0 -> {
                labelPlayer1Phase1.setText(phase1);
                labelPlayer1Phase2.setText(phase2);
                player1Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                player1Phase1RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                player1Phase2LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                player1Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
            }
            case 1 -> {
                labelPlayer2Phase1.setText(phase1);
                labelPlayer2Phase2.setText(phase2);
                player2Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                player2Phase1RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                player2Phase2LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                player2Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
            }
            case 2 -> {
                labelPlayer3Phase1.setText(phase1);
                labelPlayer3Phase2.setText(phase2);
                player3Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                player3Phase2LeftImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                player3Phase1LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                player3Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
            }
            case 3 -> {
                labelPlayer4Phase1.setText(phase1);
                labelPlayer4Phase2.setText(phase2);
                player4Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                player4Phase2RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                player4Phase1LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                player4Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
            }
            case 4 -> {
                labelPlayer5Phase1.setText(phase1);
                labelPlayer5Phase2.setText(phase2);
                player5Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                player5Phase2RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                player5Phase1LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                player5Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
            }
            default -> logger.log(Level.WARNING, "Invalide Spieler-Nummer");
        }
    }

    /**
     * Transformiert eine Phase in zwei Kartenkombinationsbezeichnungen
     * @param currentPhase Die zu transformierende Phase
     * @return Eine Liste mit den beiden Kartenkombinationsbezeichnungen
     */
    private List<String> translateCurrentPhase(Phase currentPhase) {
        List<String> phasen = new ArrayList<>();
        switch (currentPhase) {
            case ONE -> {
                phasen.add("Drilling");
                phasen.add("Drilling");
            }
            case TWO -> {
                phasen.add("Drilling");
                phasen.add("Vierer-Folge");
            }
            case THREE -> {
                phasen.add("Vierling");
                phasen.add("Vierer-Folge");
            }
            case FOUR -> {
                phasen.add("Siebener-Folge");
                phasen.add("");
            }
            case FIVE -> {
                phasen.add("Achter-Folge");
                phasen.add("");
            }
            case SIX -> {
                phasen.add("Neuner-Folge");
                phasen.add("");
            }
            case SEVEN -> {
                phasen.add("Vierling");
                phasen.add("Vierling");
            }
            case EIGHT -> {
                phasen.add("7 Karten einer Farbe");
                phasen.add("");
            }
            case NINE -> {
                phasen.add("Fünfling");
                phasen.add("Zwilling");
            }
            case TEN -> {
                phasen.add("Fünfling");
                phasen.add("Drilling");
            }
        }

        return phasen;
    }

    /**
     * Wird ausgeführt, wenn eine Aussetzen-karte ausgewählt oder abgewählt wurde
     * @param visible Gibt an ob ausgewählt oder abgewählt wurde
     */
    private void skipSelected(boolean visible) {
        if (currentState != null && visible) {
            for (int i = 0; i < currentState.opponents().size(); i++) {
                skipCheckBoxList.get(i).setVisible(true);
            }
        } else {
            for (CheckBox skipBox : skipCheckBoxList) {
                skipBox.setVisible(false);
            }
        }
    }

    /**
     * Setzt alle anderen Skip-Checkboxen auf nicht ausgewählt
     * @param skipBox Die neu ausgewählte Skip-Checkbox
     */
    private void skipPlayerSelected(CheckBox skipBox) {
        if (skipBox.isSelected()) {
            for (CheckBox otherSkipBox : skipCheckBoxList) {
                if (!otherSkipBox.equals(skipBox)) {
                    otherSkipBox.setSelected(false);
                }
            }
        }
    }

    private void resetPhase() {

        for (ImageView i : imageViewCardList
        ) {
            i.setEffect(normal);
            i.setOpacity(1.0);
        }
    }

    private List<List<String>> buildPhaseList() {
        List<List<String>> combinedPhase = new ArrayList<>();
        combinedPhase.add(phase1List);
        combinedPhase.add(phase2List);

        return combinedPhase;
    }

    /**
     * Sendet die Bestenliste in den Chat
     */
    private void leaderBoard(){
        StatePlayer userStatePlayer = new StatePlayer(App.getCurrentUser(), 10, currentState.ownPhase(), currentState.ownCurrentPhase(), currentState.ownPoints());
        List<StatePlayer> statePlayerList = currentState.opponents();
        statePlayerList.add(userStatePlayer);

        statePlayerList.sort(new StatePlayerStatsComparator());

        StringBuilder scores = new StringBuilder();

        for (int i = 0; i < statePlayerList.size(); i++) {
            scores.append("Platz ").append(i + 1).append(": ").append(statePlayerList.get(i).username()).append(" | Phase: ").append(statePlayerList.get(i).currentPhase().getValue()).append(" | Punkte: ").append(statePlayerList.get(i).points()).append("\n");
        }

        scores.deleteCharAt(scores.length() - 1);

        String timestamp = new SimpleDateFormat("HH:mm:ss").format(Calendar.getInstance().getTime());

        try {
            gameRoomStub.sendMessage(new Message(App.getCurrentLobby().host, scores.toString(), timestamp, App.getCurrentUser()));
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }
}
