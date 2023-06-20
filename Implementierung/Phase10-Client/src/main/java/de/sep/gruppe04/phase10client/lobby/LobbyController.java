package de.sep.gruppe04.phase10client.lobby;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.LobbyListener;
import de.sep.gruppe04.phase10client.objects.PlayerButtonListCell;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.ILobbyActions;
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

    private final ObservableList<PlayerButtonListCell> listViewData = FXCollections.observableArrayList();

    private boolean isHost = false;

    static ILobbyActions lobbyStub = null;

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
            logger.log(Level.INFO, "Client(Lobbies): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Lobbies): Stub konnte nicht geladen werden");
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

    @FXML
    protected void startPressed() {
        // TODO
    }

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

    @ExcludeFromCoverage
    public void playerAdded(LobbyMessage message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host)) {
                logger.log(Level.INFO, "Spieler \"{0}\" wird hinzugefügt", message.username());

                App.getCurrentLobby().addPlayer(message.username(), message.isBot(), message.isHard());

                PlayerButtonListCell cell = new PlayerButtonListCell(new LobbyPlayer(message.username(), message.isBot(), message.isHard()), isHost, lobbyStub);
                cell.updateItem(message.username(), false);
                listViewData.add(cell);

                playerListView.setItems(listViewData);

                if (App.getCurrentLobby().getPlayer().size() >= 6) {
                    addBotButton.setDisable(true);
                }
            }
        });
    }

    @ExcludeFromCoverage
    public void playerRemoved(LobbyMessage message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host)) {
                if (message.username().equals(App.getCurrentUser())) {
                    App.setCurrentLobby(null);

                    QueueController.updateQueueType(null);
                    LobbyListener.setController(null);

                    App.switchScene("main_menu/main_menu.fxml");
                } else {
                    removePlayerFromList(message);
                }
            }
        });
    }

    @ExcludeFromCoverage
    public void hostLeft() {
        Platform.runLater(() -> {
            logger.log(Level.INFO, "Der Host hat die Lobby verlassen");

            App.setCurrentLobby(null);

            QueueController.updateQueueType(null);
            LobbyListener.setController(null);

            App.switchScene("main_menu/main_menu.fxml");
        });
    }

    @ExcludeFromCoverage
    public void messageReceived(Message message) {
        Platform.runLater(() -> {
            if (message.host().equals(App.getCurrentLobby().host)) {
                logger.log(Level.INFO, "Nachricht von \"{0}\" wurde erhalten", message.sender());

                chatArea.setText(chatArea.getText() + "\n" + message.timestamp() + " - " + message.sender() + "\n" + message.messageText() + "\n");
            }
        });
    }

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

        if (App.getCurrentLobby().getPlayer().size() >= 6) {
            addBotButton.setDisable(true);
        }
    }
}
