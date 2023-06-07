package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.implementations.OpenLobbiesListener;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.client.IOpenLobbiesListener;
import de.sep.gruppe04.phase10shared.interfaces.server.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SearchLobbiesController {
    private static final Logger logger = Logger.getLogger("SearchLobbiesController");

    @FXML
    public ListView<Button> lobbiesListView;
    private final ObservableList<Button> listViewData = FXCollections.observableArrayList();

    ILobbies lobbiesStub = null;
    IOpenLobbiesListener listener = null;

    @FXML
    public void initialize() {
        lobbiesStub = RMIConnection.connectToLobbies();

        if (lobbiesStub != null) {
            logger.log(Level.INFO, "Client(Lobbies): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Lobbies): Stub konnte nicht geladen werden");
        }

        IOpenLobbiesListener listener = new OpenLobbiesListener(this);

        try {
            lobbiesStub.register(listener);
        } catch (RemoteException exception) {
            logger.log(Level.INFO, "Fehler bei Kommunikation mit Server");

            // TODO: errorLabel einfügen?
            //errorLabel.setText("Fehler bei der Kommunikation mit dem Server. Bitte starte das Spiel neu.");
        }


    }

    @FXML
    protected void onSearchPressed() {

    }

    @FXML
    protected void onBackPressed() throws IOException {
        lobbiesStub.delist(listener);

        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/main_menu.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) lobbiesListView.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    public void lobbyOpened(Lobby lobby) {
        Button button = new Button("Spielraum von " + lobby.gameRoomName + " - " + lobby.nrPlayer() + " / 6");
        button.setPrefWidth(Double.MAX_VALUE);
        listViewData.add(button);

        lobbiesListView.setItems(listViewData);
    }

    public void nrUserInLobbyChanged(Lobby lobby) {

    }
}
