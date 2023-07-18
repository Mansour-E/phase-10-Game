package de.sep.gruppe04.phase10client.game_room;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.GameRoomListener;
import de.sep.gruppe04.phase10client.objects.PlayerGameStats;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.*;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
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
    //Buttons zum Steuern der Phase
    @FXML
    public Button playPhase;
    @FXML
    public Button reset;
    @FXML
    public Button activatePhase1;
    @FXML
    public Button activatePhase2;

    //Spieler1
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

    //Spieler2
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


    //Spieler3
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


    //Spieler4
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


    //Spieler5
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

    //Handkarten und Host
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


    //drawPile
    @FXML
    public Button drawPileDraw;

    //discardPile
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

    //gridPane Player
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

    //Player Phases

    @FXML
    public Label labelplayer1Phase1;

    @FXML
    public Label labelplayer1Phase2;

    @FXML
    public Label labelplayer2Phase1;

    @FXML
    public Label labelplayer2Phase2;

    @FXML
    public Label labelplayer3Phase1;

    @FXML
    public Label labelplayer3Phase2;

    @FXML
    public Label labelplayer4Phase1;

    @FXML
    public Label labelplayer4Phase2;

    @FXML
    public Label labelplayer5Phase1;

    @FXML
    public Label labelplayer5Phase2;

    //user objects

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

    //Liste aller Punkte labels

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

    private List<GridPane> playerGrids = null;

    private List<Label> handLabel = null;

    private List<ImageView> phaseCards = null;

    private List<Label> pointLabels = null;

    private static IGameRoom gameRoomStub = null;

    private GameState currentState = null;

    private Integer cardClicked = 0;

    private Boolean phase1Activated = false;
    private Boolean phase2Activated = true;


    @FXML
    protected void initialize() {
        imageViewCardList = Arrays.asList(card0, card1, card2, card3, card4, card5, card6, card7, card8, card9, card10);
        namePlayerList = Arrays.asList(namePlayer1, namePlayer2, namePlayer3, namePlayer4, namePlayer5);
        playerGrids = Arrays.asList(gridPanePlayer1, gridPanePlayer2, gridPanePlayer3, gridPanePlayer4, gridPanePlayer5);
        handLabel = Arrays.asList(player1HandCards, player2HandCards, player3HandCards, player4HandCards, player5HandCards);
        phaseCards = Arrays.asList(player1Phase1LeftImageView, player1Phase1RightImageView, player1Phase2LeftImageView, player1Phase2RightImageView);
        pointLabels = Arrays.asList(player1Points, player2Points, player3Points, player4Points, player5Points);
        //ActionHandler Karten
        for (ImageView card : imageViewCardList) {
            card.setOnMousePressed(e -> highlight(card));
        }

        //ActionHandler Buttons
        drawPileDraw.setOnAction(e -> drawCardPressed(true));
        discardPileDraw.setOnAction(e -> drawCardPressed(false));
        discardCard.setOnAction(e -> discardcurrentCard());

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

        //Buttons nur fuer Phasen

        activatePhase1.setOnAction((e -> phase1Activated = Boolean.TRUE));
        activatePhase2.setOnAction((e -> phase2Activated = Boolean.TRUE));
        reset.setOnAction((e -> phase2Activated = Boolean.FALSE));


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

        try {
            Result<Integer> readyResult = gameRoomStub.readyUp(App.getCurrentLobby().host);

            if (!readyResult.isSuccess()) {
                logger.log(Level.WARNING, "Fehler beim ReadyUp");
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    private void discardcurrentCard() {

        String currentUser = App.getCurrentUser();
        String card = currentState.ownHand().get(cardClicked);
        if(currentState.user().equals(currentUser)){
            try {
                Result<Integer> dockCardResult = gameRoomStub.discardCard(App.getCurrentLobby().host, currentUser, card, "");

                if (!dockCardResult.isSuccess()) {
                    logger.log(Level.WARNING, dockCardResult.getError());
                }
            } catch (RemoteException exception) {
                logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                exception.printStackTrace();

                }
            }
        }

        /**
         * Der Zustand des Spiels hat sich verändert und muss im Client aktualisiert werden
         *
         * @param newGameState Der neue Zustand des Spiels
         */
        @ExcludeFromCoverage
        public void stateChanged (GameState newGameState){
            Platform.runLater(() -> {
                if (newGameState.host().equals(App.getCurrentLobby().host) && newGameState.user().equals(App.getCurrentUser())) {
                    currentState = newGameState;

                    sitDownPlayer();
                    updateHandCards();
                    updateDiscardPile();
                    updateHands();
                    updatePhases();
                    updatePoints();


                    // TODO: Methode um alles zu updaten
                }
            });
        }

        /**
         * Hilffsunktion: setzt alle Spieler an Tisch und passt Groesse der Lobby an
         */
        public void sitDownPlayer () {

            if (currentState != null) {

                String ownName = App.getCurrentUser();

                List<LobbyPlayer> playerList = App.getCurrentLobby().getPlayer();

                for (int i = 0; i < playerList.size(); i++) {

                    if (Objects.equals(playerList.get(i).username(), ownName)) {
                        playerList.remove(i);

                    }
                }


                Integer player = playerList.size();

                for (int i = 0; i < player; i++) {
                    for (Node node : playerGrids.get(i).getChildren()) {
                        node.setVisible(true);
                    }
                }
                for (int i = player; i < 5; i++) {
                    for (Node node : playerGrids.get(i).getChildren()) {
                        node.setVisible(false);
                    }
                }
                for (int i = 0; i < player; i++) {
                    namePlayerList.get(i).setText(playerList.get(i).username());
                }
            }
        }

        /**
         * Hilfsfunktion updatet Handkarten
         */
        public void updateHandCards () {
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
         * Hilfsfunktion updatet den Discardpile
         */
        public void updateDiscardPile () {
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
         * Hilfsfunktion : updatet Handkarten Mitspieler
         */
        public void updateHands () {
            if (currentState != null) {
                List<StatePlayer> opponents = currentState.opponents();
                //System.out.print(App.getCurrentLobby().getPlayer());
                for (StatePlayer oppositePlayer : opponents //fuer alle oppositePlayer
                ) {
                    String oppositeUser = oppositePlayer.username();
                    for (int i = 0; i < namePlayerList.size(); i++) { // gibt ein oppositePlayer == einem Bot am Tisch?
                        if (namePlayerList.get(i).getText().equals(oppositeUser)) {
                            handLabel.get(i).setText(String.valueOf(oppositePlayer.hand()) + "Handkarten"); // gib im gleichen Grid die Handkarten aus
                            //updatePhase();
                        }
                    }

                }
            }

        }

        public void updatePoints () {
            if (currentState != null) {
                List<StatePlayer> opponents = currentState.opponents();

                for (StatePlayer oppositePlayer : opponents //fuer alle oppositePlayer
                ) {
                    String oppositeUser = oppositePlayer.username();
                    for (int i = 0; i < namePlayerList.size(); i++) { // gibt ein oppositePlayer == einem Bot am Tisch?
                        if (namePlayerList.get(i).getText().equals(oppositeUser)) {
                            pointLabels.get(i).setText(String.valueOf(oppositePlayer.hand()) + "Handkarten"); // gib im gleichen Grid die Handkarten aus
                            //updatePhase();
                        }
                    }

                }
            }
        }

        public void updatePhases () {

            String ownName = App.getCurrentUser(); //der Spieler am PC

            List<LobbyPlayer> playerList = App.getCurrentLobby().getPlayer(); //Liste Spieler Lobby ohne ownName

            for (int i = 0; i < playerList.size(); i++) {

                if (Objects.equals(playerList.get(i).username(), ownName)) {
                    playerList.remove(i);

                }
            }

            File imageFolder = new File(Objects.requireNonNull(Thread.currentThread().getContextClassLoader().getResource("images")).getFile()); //ImageFolder

            if (currentState != null) { //Fall ownName ist dran
                Phase currentPhase = currentState.ownCurrentPhase();
                String phase1 = translateCurrentPhase(currentPhase).get(0);// String phase1
                String phase2 = translateCurrentPhase(currentPhase).get(1);// string phase2

                //update eigene Phase
                ownPhase1.setText(phase1);
                ownPhase2.setText(phase2);

                if (!currentState.ownPhase().get(0).isEmpty()) { //Fall Karten in Phase1 nicht Empty ist z.B. Phase7 oder anfang
                    File phase1First = new File(imageFolder, currentState.ownPhase().get(0).get(0));
                    File phase1Second = new File(imageFolder, currentState.ownPhase().get(0).get(currentState.ownPhase().get(0).size()-1));

                    ownPhase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                    ownPhase1RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));

                }
                if (!currentState.ownPhase().get(0).isEmpty()) {
                    File phase2first = new File(imageFolder, currentState.ownPhase().get(1).get(0));
                    File phase2Second = new File(imageFolder, currentState.ownPhase().get(1).get(currentState.ownPhase().get(0).size()-1));

                    ownPhase2LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                    ownPhase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
                }
            }

            for (StatePlayer opponent : currentState.opponents() //gehe durch opponents und finde den der an der Reihe ist
            ) {
                    System.out.println(currentState.opponents());
                    Phase currentPhase = opponent.currentPhase(); // opponents phase
                    String phase1 = translateCurrentPhase(currentPhase).get(0);// String phase1
                    String phase2 = translateCurrentPhase(currentPhase).get(1);// string phase2

                    File phase1First = new File(imageFolder, "back.png");
                    File phase1Second = new File(imageFolder, "back.png");

                    File phase2first = new File(imageFolder, "back.png");
                    File phase2Second = new File(imageFolder, "back.png");

                if (!opponent.phase().get(0).isEmpty()) {
                     phase1First = new File(imageFolder, opponent.phase().get(0).get(0));
                     phase1Second = new File(imageFolder, opponent.phase().get(0).get(opponent.phase().get(0).size() - 1));
                }
                if ((!opponent.phase().get(0).isEmpty())) {
                     phase2first = new File(imageFolder, opponent.phase().get(1).get(0));
                     phase2Second = new File(imageFolder, opponent.phase().get(1).get(opponent.phase().get(0).size() - 1));
                }
                    Integer numberPlayer = null;

                    for (int i = 0; i < playerList.size(); i++) {
                        if(playerList.get(i).username().equals(opponent.username())){
                            numberPlayer = i;
                            changePhaseCards(numberPlayer, phase1First, phase1Second, phase2first, phase2Second, phase1, phase2);
                    }
                }

            }

        }

        public void changePhaseCards(Integer numberPlayer, File phase1First, File phase1Second, File phase2first, File phase2Second, String phase1, String phase2){
            switch (numberPlayer) { // fuege Karten an geeigneter Stelle ein
                case 0 -> {
                    labelplayer1Phase1.setText(phase1);
                    labelplayer1Phase2.setText(phase2);
                    player1Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                    player1Phase1RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                    player1Phase2LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                    player1Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
                }
                case 1 -> {
                    labelplayer2Phase1.setText(phase1);
                    labelplayer2Phase2.setText(phase2);
                    player2Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                    player2Phase1RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                    player2Phase2LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                    player2Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
                }
                case 2 -> {
                    labelplayer3Phase1.setText(phase1);
                    labelplayer3Phase2.setText(phase2);
                    player3Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                    player3Phase2LeftImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                    player3Phase1LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                    player3Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
                }
                case 3 -> {
                    labelplayer4Phase1.setText(phase1);
                    labelplayer4Phase2.setText(phase2);
                    player4Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                    player4Phase2RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                    player4Phase1LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                    player4Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
                }
                case 4 -> {
                    labelplayer5Phase1.setText(phase1);
                    labelplayer5Phase2.setText(phase2);
                    player5Phase1LeftImageView.setImage(new Image(String.valueOf(phase1First.toURI())));
                    player5Phase2RightImageView.setImage(new Image(String.valueOf(phase1Second.toURI())));
                    player5Phase1LeftImageView.setImage(new Image(String.valueOf(phase2first.toURI())));
                    player5Phase2RightImageView.setImage(new Image(String.valueOf(phase2Second.toURI())));
                }
            }
        }

        public List<String> translateCurrentPhase (Phase currentPhase){


            List<String> phasen = new ArrayList<>();
            if (currentPhase.equals(null)) {
                phasen.add("");
                phasen.add("");
            } else if (currentPhase == Phase.ONE) {

                phasen.add("3ling");
                phasen.add("3ling");

            } else if (currentPhase == Phase.TWO) {
                phasen.add("3ling");
                phasen.add("4Folge");

            } else if (currentPhase == Phase.THREE) {
                phasen.add("4ling");
                phasen.add("4Folge");

            } else if (currentPhase == Phase.FOUR) {
                phasen.add("7Folge");
                phasen.add("");

            } else if (currentPhase == Phase.FIVE) {
                phasen.add("8Folge");
                phasen.add("");

            } else if (currentPhase == Phase.SIX) {
                phasen.add("9Folge");
                phasen.add("");

            } else if (currentPhase == Phase.SEVEN) {
                phasen.add("4ling");
                phasen.add("4ling");

            } else if (currentPhase == Phase.EIGHT) {
                phasen.add("7Farbe");
                phasen.add("");

            } else if (currentPhase == Phase.NINE) {
                phasen.add("5Ling");
                phasen.add("2Ling");

            } else if (currentPhase == Phase.TEN) {
                phasen.add("5ling");
                phasen.add("3ling");
            }

            return phasen;
        }

        /**
         * Das Spiel hat sich verändert, es muss zu den Spiel-Statistiken gewechselt werden
         *
         * @param host Der Host des GameRooms
         */
        @ExcludeFromCoverage
        public void gameOver (String host){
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
        @ExcludeFromCoverage
        public void messageReceived (Message message){
            Platform.runLater(() -> {
                if (message.host().equals(App.getCurrentLobby().host)) {
                    logger.log(Level.INFO, "Nachricht von \"{0}\" wurde erhalten", message.sender());

                    chatArea.setText(chatArea.getText() + "\n" + message.timestamp() + " - " + message.sender() + "\n" + message.messageText() + "\n");
                }
            });
        }

        /**
         * Methode zum Ziehen einer Karte
         *
         * @param bool gibt an, ob vom Zieh oder Ablagestapel
         */
        @FXML
        protected void drawCardPressed ( boolean bool){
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
         * @param player Player-Nummer als int
         * @param height oben oder unten anlegen
         * @param phase  phase 0 oder 1
         */
        @FXML
        protected void dockCard ( int player, boolean height, boolean phase){
            if (currentState != null) {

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

        /**
         * Hilfsfunktion highlightet die gerade augew/"ahlte Karte
         * @param imageView Karte die angeklickt wurde
         */
        @FXML
        protected void highlight (ImageView imageView){
            cardClicked = imageViewCardList.indexOf(imageView);

            for (ImageView i : imageViewCardList) {
                if (imageView == i) {
                    i.setOpacity(1.0);
                } else {
                    i.setOpacity(0.5);
                }
            }
        }

        @FXML
        protected void onLeavePressed () {
            try {
                Result<Integer> leaveResult = gameRoomStub.leave(App.getCurrentLobby().host, App.getCurrentUser());

                if (leaveResult.isSuccess()) {
                    App.setCurrentLobby(null);

                    QueueController.updateQueueType(null);
                    GameRoomListener.setController(null);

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
