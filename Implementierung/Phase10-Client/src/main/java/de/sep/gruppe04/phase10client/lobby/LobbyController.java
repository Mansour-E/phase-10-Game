package de.sep.gruppe04.phase10client.lobby;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.objects.PlayerButtonListCell;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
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

import java.rmi.RemoteException;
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
    public ListView<PlayerButtonListCell> playerListView;

    private final ObservableList<PlayerButtonListCell> listViewData = FXCollections.observableArrayList();

    private boolean isHost = false;

    ILobbyActions lobbyStub = null;

    @FXML
    protected void initialize() {
        lobbyLabel.setText("Spielraum von " + App.getCurrentLobby().host);

        isHost = App.getCurrentLobby().host.equals(App.getCurrentUser());

        addBotButton.setVisible(isHost);
        startButton.setVisible(isHost);

        QueueController.updateQueueType(QueueMessageType.LOBBY);

        lobbyStub = RMIConnection.connectToLobby();

        if (lobbyStub != null) {
            logger.log(Level.INFO, "Client(Lobbies): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Lobbies): Stub konnte nicht geladen werden");
        }

        for (LobbyPlayer player : App.getCurrentLobby().getPlayer()) {
            PlayerButtonListCell cell = new PlayerButtonListCell(player, isHost, lobbyStub);
            cell.updateItem(player.username(), false);
            listViewData.add(cell);
        }

        playerListView.setItems(listViewData);

        playerListView.getParent().getStylesheets().add(Objects.requireNonNull(App.class.getResource("lobby/list-cell.css")).toString());
    }

    @FXML
    protected void addBotPressed() {
        try {
            Result<Integer> addBotResult = lobbyStub.addBot(false, App.getCurrentLobby().host); // TODO: Schwierigkeit einstellbar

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
        // TODO: Switch to in game screen
    }

    @FXML
    protected void disconnectPressed() {
        try {
            Result<Integer> leaveResult = lobbyStub.leave(App.getCurrentUser(), App.getCurrentLobby().host, isHost);

            if (leaveResult.isSuccess()) {
                App.setCurrentLobby(null);
                QueueController.updateQueueType(null);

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

            logger.log(Level.WARNING, "Spiel wird beendet");
            Platform.exit();
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }

    public void playerAdded(LobbyMessage message) {
        if (message.host().equals(App.getCurrentLobby().host)) {
            listViewData.add(new PlayerButtonListCell(new LobbyPlayer(message.username(), message.isBot(), message.isHard()), false, lobbyStub));

            playerListView.setItems(listViewData);
        }
    }

    public void playerRemoved(LobbyMessage message) {
        if (message.host().equals(App.getCurrentLobby().host)) {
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
        }
    }

    public void hostLeft() {
        App.setCurrentLobby(null);

        QueueController.updateQueueType(null);

        App.switchScene("main_menu/main_menu.fxml");
    }

    public void messageReceived(Message message) {
        // TODO: Nachricht anzeigen
    }

    // TODO: Listener für "Enter"-Taste um Nachricht abzuschicken
}
