package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.Result;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

@ExcludeFromCoverage
public class MainMenuController {
    private static final Logger logger = Logger.getLogger("MainMenuController");
    static ILobbies lobbiesStub = null;
    @FXML
    public Label errorLabel;

    @FXML
    public void initialize() {
        lobbiesStub = RMIConnection.connectToLobbies();

        if (lobbiesStub != null) {
            logger.log(Level.INFO, "Client(Lobbies): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Lobbies): Stub konnte nicht geladen werden");
        }
    }

    /**
     * Der "Spielräume durchsuchen" Knopf wurde gedrückt.
     * Der Nutzer landet im Spielräume-Fenster
     */
    @FXML
    protected void onSearchLobbiesPressed() {
        App.switchScene("main_menu/search_lobbies.fxml");
    }

    /**
     * Der "Spiel erstellen" Knopf wurde gedrückt.
     * Dem Server wird mitgeteilt, dass eine neue Lobby erstellt wurde.
     * Der Nutzer landet im Lobby-Fenster (als Host)
     */
    @FXML
    protected void onCreateLobbyPressed() {
        try {
            Result<Lobby> createResult = lobbiesStub.createLobby(App.getCurrentUser());

            if (createResult.isSuccess()) {
                App.setCurrentLobby(createResult.getValue());

                App.switchScene("lobby/lobby.fxml");
            } else {
                logger.log(Level.INFO, "Fehler beim Erstellen der Lobby: {0}", createResult.getError());
                errorLabel.setText(createResult.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server");
            errorLabel.setText("Fehler bei der Kommunikation mit dem Server. Bitte starte das Spiel neu.");
        }
    }

    /**
     * Der "Einstellungen" Knopf wurde gedrückt.
     * Der Nutzer landet in den Einstellungen
     */
    @FXML
    protected void onSettingsPressed() {
        App.switchScene("main_menu/settings.fxml");
    }

    /**
     * Der "Abmelden" Knopf wurde gedrückt.
     * Der Nutzer wird abgemeldet und landet im Login-Fenster
     */
    @FXML
    protected void onLogoutPressed() {
        QueueController.destroy();

        App.setCurrentUser("");

        App.switchScene("login/login.fxml");
    }
}
