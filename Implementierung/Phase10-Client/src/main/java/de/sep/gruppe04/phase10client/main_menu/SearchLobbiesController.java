package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.LobbiesListener;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.server.ILobbies;
import de.sep.gruppe04.phase10shared.interfaces.server.IQueue;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SearchLobbiesController implements Serializable {
    private static final Logger logger = Logger.getLogger("SearchLobbiesController");

    @FXML
    public Label errorLabel;
    @FXML
    public ListView<ButtonListCell> lobbiesListView;
    private final ObservableList<ButtonListCell> listViewData = FXCollections.observableArrayList();

    ILobbies lobbiesStub = null;

    @FXML
    public void initialize() {
        // Lobbies Stub laden
        lobbiesStub = RMIConnection.connectToLobbies();

        if (lobbiesStub != null) {
            logger.log(Level.INFO, "Client(Lobbies): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Lobbies): Stub konnte nicht geladen werden");
        }

        try {
            // Queue erstellen
            IQueue queueStub = RMIConnection.connectToQueue();

            if (queueStub != null) {
                logger.log(Level.INFO, "Client(Queue): Stub geladen");
                queueStub.updateType(App.getCurrentUser(), QueueMessageType.LOBBIES);
            } else {
                logger.log(Level.WARNING, "Client(Queue): Stub konnte nicht geladen werden");
            }

            // Aktuell offene Lobbys erhalten und anzeigen
            Lobby[] lobbies = lobbiesStub.getLobbies();

            for (Lobby lobby : lobbies) {
                ButtonListCell cell = new ButtonListCell(lobby.host);
                cell.updateItem(lobby.gameRoomName + " - " + lobby.nrPlayer() + " / 6", false);
                listViewData.add(cell);
            }

            lobbiesListView.setItems(listViewData);

            // TODO: Herausfinden, warum das Klicken auf eine Zelle einen Error wirft und wie man dies vermeiden kann

        } catch (RemoteException exception) {
            logger.log(Level.INFO, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }

        LobbiesListener.setController(this);

        lobbiesListView.getParent().getStylesheets().add(Objects.requireNonNull(App.class.getResource("main_menu/list-cell.css")).toString());
    }

    @FXML
    protected void onSearchPressed() {
        // TODO
    }

    @FXML
    protected void onBackPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/main_menu.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) errorLabel.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    /**
     * Eine neue Lobby wurde geöffnet und muss angezeigt werden
     * @param lobby Die Lobby, die geöffnet wurde
     */
    public void lobbyOpened(Lobby lobby) {
        Platform.runLater(() -> {
            ButtonListCell cell = new ButtonListCell(lobby.host);
            cell.updateItem(lobby.gameRoomName + " - " + lobby.nrPlayer() + " / 6", false);
            listViewData.add(cell);

            lobbiesListView.setItems(listViewData);
        });
    }

    /**
     * Einer Lobby ist ein Nutzer beigetreten oder ein Nutzer hat eine Lobby verlassen.
     * Es hat sich also die Anzahl der Nutzer in der Lobby verändert
     * @param lobby Die Lobby, bei der sich die Nutzeranzahl geändert hat
     */
    public void nrUserInLobbyChanged(Lobby lobby) {
        Platform.runLater(() -> {
            for (ButtonListCell cell : listViewData) {
                if (cell.host.equals(lobby.host)) {
                    cell.updateItem("Spielraum von " + lobby.gameRoomName + " - " + lobby.nrPlayer() + " / 6", false);
                    break;
                }
            }

            lobbiesListView.setItems(listViewData);
        });
    }

    /**
     * In einer Lobby wurde das Spiel gestartet, oder der Host hat die Lobby verlassen
     * @param lobby Die Lobby, die geschlossen wurde
     */
    public void lobbyClosed(Lobby lobby) {
        Platform.runLater(() -> {
            for (ButtonListCell cell : listViewData) {
                if (cell.host.equals(lobby.host)) {
                    listViewData.remove(cell);
                    break;
                }
            }

            lobbiesListView.setItems(listViewData);
        });
    }
}
