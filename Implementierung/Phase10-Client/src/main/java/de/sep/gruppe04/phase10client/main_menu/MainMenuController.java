package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.server.ILobbies;
import de.sep.gruppe04.phase10shared.interfaces.server.IQueue;
import de.sep.gruppe04.phase10shared.objects.Result;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainMenuController {
    private static final Logger logger = Logger.getLogger("MainMenuController");

    @FXML
    public Label errorLabel;

    ILobbies lobbiesStub = null;

    @FXML
    public void initialize() {
        lobbiesStub = RMIConnection.connectToLobbies();

        if (lobbiesStub != null) {
            logger.log(Level.INFO, "Client(Lobbies): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Lobbies): Stub konnte nicht geladen werden");
        }
    }

    @FXML
    protected void onSearchLobbiesPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/search_lobbies.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) errorLabel.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    @FXML
    protected void onCreateLobbyPressed() {
        try {
            Result<Integer> createResult = lobbiesStub.createLobby(App.getCurrentUser());

            if (createResult.isSuccess()) {
                errorLabel.setText("Erstellt"); // TODO: entfernen (Nur zum Testen)
            } else {
                logger.log(Level.INFO, "Fehler beim Erstellen der Lobby: {0}", createResult.getError());
                errorLabel.setText(createResult.getError());
            }
            // TODO: Zu dem Lobby Fenster wechseln
        } catch (RemoteException exception) {
            logger.log(Level.INFO, "Fehler bei Kommunikation mit Server");
            errorLabel.setText("Fehler bei der Kommunikation mit dem Server. Bitte starte das Spiel neu.");
        }

    }

    @FXML
    protected void onSettingsPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/settings.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) errorLabel.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    @FXML
    protected void onLogoutPressed() throws IOException {
        try {
            IQueue queueStub = RMIConnection.connectToQueue();

            if (queueStub != null) {
                logger.log(Level.INFO, "Client(Queue): Stub geladen");
                queueStub.destroy(App.getCurrentUser());
            } else {
                logger.log(Level.WARNING, "Client(Queue): Stub konnte nicht geladen werden");
            }
        } catch (RemoteException exception) {
            logger.log(Level.INFO, "Fehler bei Kommunikation mit Server");
            errorLabel.setText("Fehler bei der Kommunikation mit dem Server.");
        }

        App.setCurrentUser("");

        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("login/login.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) errorLabel.getScene().getWindow();

        stage.getScene().setRoot(page);
    }
}
