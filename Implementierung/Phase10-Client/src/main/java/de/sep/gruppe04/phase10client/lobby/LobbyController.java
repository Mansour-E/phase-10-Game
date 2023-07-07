package de.sep.gruppe04.phase10client.lobby;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.LobbyListener;
import de.sep.gruppe04.phase10client.objects.PlayerButtonListCell;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.ILobbyActions;
import de.sep.gruppe04.phase10shared.objects.Constants;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;

import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LobbyController {
    private static final Logger logger = Logger.getLogger("LobbyController");
    static ILobbyActions lobbyStub = null;
    private final ObservableList<PlayerButtonListCell> listViewData = FXCollections.observableArrayList();
    @FXML
    public Label lobbyLabel;
    @FXML
    public TextArea chatArea;
    @FXML
    public Button addBotButton;
    @FXML
    public Button startButton;
    @FXML
    public TextField messageField;
    @FXML
    public CheckBox hardCheckBox;
    @FXML
    public ListView<PlayerButtonListCell> playerListView;
    @FXML
    public Label errorLabel;
    private boolean isHost = false;

    @FXML
    protected void initialize() {
        // Titel-Text setzten
        lobbyLabel.setText("Spielraum von " + App.getCurrentLobby().host);

        // Festlegen ob aktueller Nutzer, der Host ist
        isHost = App.getCurrentLobby().host.equals(App.getCurrentUser());

        // Host-Buttons (nicht) anzeigen
        addBotButton.setVisible(isHost);
        startButton.setVisible(isHost);
        hardCheckBox.setVisible(isHost);

        // Queue anpassen
        QueueController.updateQueueType(QueueMessageType.LOBBY);
        LobbyListener.setController(this);

        // Stub laden
        lobbyStub = RMIConnection.connectToLobby();

        if (lobbyStub != null) {
            logger.log(Level.INFO, "Client(Lobby): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Lobby): Stub konnte nicht geladen werden");
        }

        // Spieler füllen
        for (LobbyPlayer player : App.getCurrentLobby().getPlayer()) {
            PlayerButtonListCell cell = new PlayerButtonListCell(player, isHost, lobbyStub);
            cell.updateItem(player.username(), false);
            listViewData.add(cell);
        }

        playerListView.setItems(listViewData);

        playerListView.getParent().getStylesheets().add(Objects.requireNonNull(App.class.getResource("lobby/list-cell.css")).toString());

        // Listener für Enter-Taste im Text-Eingabe-Feld
        messageField.setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode().equals(KeyCode.ENTER)) {
                String timestamp = new SimpleDateFormat("HH:mm:ss").format(Calendar.getInstance().getTime());

                try {
                    lobbyStub.sendMessage(new Message(App.getCurrentLobby().host, messageField.getText(), timestamp, App.getCurrentUser()));

                    messageField.setText("");
                } catch (RemoteException exception) {
                    logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                    exception.printStackTrace();
                }
            }
        });
    }

    /**
     * Der "Bot hinzufügen" Knopf wurde gedrückt.
     * Nachricht, dass ein Bot hinzugefügt werden soll wird an den Server gesendet
     */
    @FXML
    protected void addBotPressed() {
        try {
            Result<Integer> addBotResult = lobbyStub.addBot(hardCheckBox.isSelected(), App.getCurrentLobby().host);

            if (!addBotResult.isSuccess()) {
                logger.log(Level.WARNING, addBotResult.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    /**
     * Der "Start" Knopf wurde gedrückt.
     * Dem Server wird der Start des Spiels mitgeteilt.
     */
    @FXML
    protected void startPressed() {
        try {
            Result<Integer> startGameResult = lobbyStub.startGame(App.getCurrentUser());

            if (!startGameResult.isSuccess()) {
                errorLabel.setText(startGameResult.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    /**
     * Der "Trennen" Knopf wurde gedrückt.
     * Spieler muss entfernt werden, oder falls dieser der Host war, muss die Lobby geschlossen werden.
     * Spieler wird ins Hauptmenü geworfen
     */
    @FXML
    protected void disconnectPressed() {
        try {
            Result<Integer> leaveResult = lobbyStub.leave(App.getCurrentUser(), App.getCurrentLobby().host, isHost);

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

    /**
     * Der "Beenden" Knopf wurde gedrückt.
     * Spieler muss entfernt werden, oder falls dieser der Host war, muss die Lobby geschlossen werden.
     * Spiel wird beendet.
     */
    @FXML
    protected void exitPressed() {
        try {
            lobbyStub.leave(App.getCurrentUser(), App.getCurrentLobby().host, isHost);

            QueueController.destroy();
            LobbyListener.setController(null);

            logger.log(Level.WARNING, "Spiel wird beendet");
            Platform.exit();
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    /**
     * Client hat Nachricht vom Server erhalten, dass ein Spieler die Lobby betreten hat.
     *
     * @param message Nachricht, welche alle Daten über den neuen Spieler beinhaltet
     */
    @ExcludeFromCoverage
    public void playerAdded(LobbyMessage message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host) && !message.username().equals(App.getCurrentUser())) {
                logger.log(Level.INFO, "Spieler \"{0}\" wird hinzugefügt", message.username());

                // Lokale Lobby updaten
                App.getCurrentLobby().addPlayer(message.username(), message.isBot(), message.isHard());

                // Neuen Spieler in der Liste anzeigen
                PlayerButtonListCell cell = new PlayerButtonListCell(new LobbyPlayer(message.username(), message.isBot(), message.isHard()), isHost, lobbyStub);
                cell.updateItem(message.username(), false);
                listViewData.add(cell);

                playerListView.setItems(listViewData);

                // Bots dürfen nur bei max. 5 Spielern noch hinzugefügt werden
                addBotButton.setDisable(App.getCurrentLobby().getPlayer().size() >= Constants.MAX_PLAYER);
            }
        });
    }

    /**
     * Client hat Nachricht vom Server erhalten, dass ein Spieler die Lobby verlassen hat.
     *
     * @param message Nachricht, welche alle Daten über den Spieler beinhaltet
     */
    @ExcludeFromCoverage
    public void playerRemoved(LobbyMessage message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host)) {
                if (message.username().equals(App.getCurrentUser())) {
                    // Man wurde gekicked

                    App.setCurrentLobby(null);

                    QueueController.updateQueueType(null);
                    LobbyListener.setController(null);

                    App.switchScene("main_menu/main_menu.fxml");
                } else {
                    // Anderer Spieler hat die Lobby verlassen / wurde gekicked

                    removePlayerFromList(message);
                }
            }
        });
    }

    /**
     * Client hat Nachricht vom Server erhalten, dass der Host die Lobby verlassen hat.
     * Spieler landet im Hauptmenü.
     */
    @ExcludeFromCoverage
    public void hostLeft(String host) {
        Platform.runLater(() -> {
            if (host.equals(App.getCurrentLobby().host)) {
                logger.log(Level.INFO, "Der Host hat die Lobby verlassen");

                App.setCurrentLobby(null);

                QueueController.updateQueueType(null);
                LobbyListener.setController(null);

                App.switchScene("main_menu/main_menu.fxml");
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

    /**
     * Wechselt zum GameRoom Fenster
     *
     * @param host host, dessen Spiel gestartet wurde
     */
    @ExcludeFromCoverage
    public void gameStarted(String host) {
        Platform.runLater(() -> {
            if (host.equals(App.getCurrentLobby().host)) {
                logger.log(Level.INFO, "Spiel wird gestartet");

                QueueController.updateQueueType(null);
                LobbyListener.setController(null);

                App.switchScene("game_room/game_room.fxml");
            }
        });
    }

    /**
     * Entfernt einen Nutzer aus dem ListView
     *
     * @param message Nachricht, welche alle Daten über den Spieler beinhaltet
     */
    @ExcludeFromCoverage
    private void removePlayerFromList(LobbyMessage message) {
        logger.log(Level.INFO, "Spieler \"{0}\" wird entfernt", message.username());

        App.getCurrentLobby().removePlayer(message.username());

        PlayerButtonListCell cellToRemove = null;

        for (PlayerButtonListCell playerCell : listViewData) {
            if (playerCell.player.username().equals(message.username())) {
                cellToRemove = playerCell;
                break;
            }
        }

        if (cellToRemove != null) {
            listViewData.remove(cellToRemove);
        }

        playerListView.setItems(listViewData);

        addBotButton.setDisable(App.getCurrentLobby().getPlayer().size() >= Constants.MAX_PLAYER);
    }
}
