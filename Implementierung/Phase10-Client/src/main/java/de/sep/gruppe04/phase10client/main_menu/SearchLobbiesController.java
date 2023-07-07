package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.LobbiesListener;
import de.sep.gruppe04.phase10client.objects.LobbyButtonListCell;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.rmi.RemoteException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SearchLobbiesController {
    private static final Logger logger = Logger.getLogger("SearchLobbiesController");
    static ILobbies lobbiesStub = null;
    private final ObservableList<LobbyButtonListCell> listViewData = FXCollections.observableArrayList();
    @FXML
    public Label errorLabel;
    @FXML
    public TextField searchField;
    @FXML
    public ListView<LobbyButtonListCell> lobbiesListView;
    boolean searching = false;

    @FXML
    public void initialize() {
        // Lobbies Stub laden
        lobbiesStub = RMIConnection.connectToLobbies();

        if (lobbiesStub != null) {
            logger.log(Level.INFO, "Client(Lobbies): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Lobbies): Stub konnte nicht geladen werden");
        }

        QueueController.updateQueueType(QueueMessageType.LOBBIES);
        LobbiesListener.setController(this);

        fillLobbies("");

        lobbiesListView.getParent().getStylesheets().add(Objects.requireNonNull(App.class.getResource("main_menu/list-cell.css")).toString());
    }

    /**
     * Der "Suchen" Knopf wurde gedrückt.
     * Es werden nur noch Lobbies angezeigt, welche das Gesuchte enthalten.
     * Es werden keine neuen Lobbies mehr automatisch angezeigt, außer das Gesuchte ist leer
     */
    @FXML
    protected void onSearchPressed() {
        String searchPhrase = searchField.getText();

        searching = !searchPhrase.isEmpty();

        fillLobbies(searchPhrase);
    }

    /**
     * Der "Zurück" Knopf wurde gedrückt.
     * Der Nutzer landet im Hauptmenü.
     */
    @FXML
    protected void onBackPressed() {
        QueueController.updateQueueType(null);
        LobbiesListener.setController(null);

        App.switchScene("main_menu/main_menu.fxml");
    }

    /**
     * Eine neue Lobby wurde geöffnet und muss angezeigt werden
     *
     * @param lobby Die Lobby, die geöffnet wurde
     */
    @ExcludeFromCoverage
    public void lobbyOpened(Lobby lobby) {
        Platform.runLater(() -> {
            if (!searching) {
                logger.log(Level.INFO, "Neue Lobby von \"{0}\" wurde geöffnet und wird angezeigt", lobby.host);

                LobbyButtonListCell cell = new LobbyButtonListCell(lobby, lobbiesStub);
                cell.updateItem(lobby.gameRoomName + " - " + lobby.getPlayer().size() + " / 6", false);
                listViewData.add(cell);

                lobbiesListView.setItems(listViewData);
            }
        });
    }

    /**
     * Einer Lobby ist ein Nutzer beigetreten oder ein Nutzer hat eine Lobby verlassen.
     * Es hat sich also die Anzahl der Nutzer in der Lobby verändert
     *
     * @param lobby Die Lobby, bei der sich die Nutzeranzahl geändert hat
     */
    @ExcludeFromCoverage
    public void nrUserInLobbyChanged(Lobby lobby) {
        Platform.runLater(() -> {
            logger.log(Level.INFO, "In der Lobby von \"{0}\" hat sich die Anzahl der Spieler verändert", lobby.host);

            for (LobbyButtonListCell cell : listViewData) {
                if (cell.lobby.host.equals(lobby.host)) {
                    cell.updateItem("Spielraum von " + lobby.gameRoomName + " - " + lobby.getPlayer().size() + " / 6", false);
                    break;
                }
            }

            lobbiesListView.setItems(listViewData);
        });
    }

    /**
     * In einer Lobby wurde das Spiel gestartet, oder der Host hat die Lobby verlassen
     *
     * @param host Die Lobby, die geschlossen wurde
     */
    @ExcludeFromCoverage
    public void lobbyClosed(String host) {
        logger.log(Level.INFO, "Lobby von \"{0}\" wurde geschlossen", host);

        Platform.runLater(() -> {
            for (LobbyButtonListCell cell : listViewData) {
                if (cell.lobby.host.equals(host)) {
                    listViewData.remove(cell);
                    break;
                }
            }

            lobbiesListView.setItems(listViewData);
        });
    }

    /**
     * Filtert die offenen Lobbies nach einem eingegebenen Suchbegriff.
     * Falls der Suchbegriff leer ist, werden die Lobbies nicht gefiltert
     *
     * @param filter Der Suchbegriff
     */
    @ExcludeFromCoverage
    private void fillLobbies(String filter) {
        try {
            Result<Lobby[]> lobbiesResult = lobbiesStub.getLobbies();

            if (lobbiesResult.isSuccess()) {
                Lobby[] lobbies = lobbiesResult.getValue();

                for (Lobby lobby : lobbies) {
                    if (filter.equals("") || lobby.host.toLowerCase().contains(filter.toLowerCase())) {
                        LobbyButtonListCell cell = new LobbyButtonListCell(lobby, lobbiesStub);
                        cell.updateItem(lobby.gameRoomName + " - " + lobby.getPlayer().size() + " / 6", false);
                        listViewData.add(cell);
                    }
                }

                lobbiesListView.setItems(listViewData);
            }
        } catch (RemoteException exception) {
            logger.log(Level.INFO, "Fehler bei Kommunikation mit Server:");
            exception.printStackTrace();
        }
    }
}
