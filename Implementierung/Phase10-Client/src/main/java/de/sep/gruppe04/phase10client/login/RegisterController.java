package de.sep.gruppe04.phase10client.login;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.ILogin;
import de.sep.gruppe04.phase10shared.objects.Result;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

@ExcludeFromCoverage
public class RegisterController {
    private static final Logger logger = Logger.getLogger("LoginController");
    static ILogin loginStub = null;
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField pwField;
    @FXML
    private PasswordField pwRepeatField;
    @FXML
    private Label errorLabel;

    @FXML
    public void initialize() {
        loginStub = RMIConnection.connectToLogin();

        if (loginStub != null) {
            logger.log(Level.INFO, "Client(Login): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Login): Stub konnte nicht geladen werden");
        }
    }

    /**
     * Der "Registrieren" Knopf wurde gedrückt.
     * Eingegebene Daten des Nutzers werden an den Server gesendet.
     * Der Nutzer wird ggf. registriert und eingeloggt.
     */
    @FXML
    protected void onRegisterPressed() {
        if (!pwField.getText().equals(pwRepeatField.getText())) {
            errorLabel.setText("Deine eingegeben Passwörter stimmen nicht überein");
            return;
        }

        try {
            Result<Integer> registerResult = loginStub.registerUser(usernameField.getText(), pwField.getText());

            if (registerResult.isSuccess()) {
                logger.log(Level.INFO, "Registrierung erfolgreich");
                App.setCurrentUser(usernameField.getText()); // Setzt den Nutzer
                QueueController.create(); // Startet die Queue für diesen Nutzer

                App.switchScene("main_menu/main_menu.fxml");
            } else {
                logger.log(Level.INFO, "Fehler beim Registrieren: {0}", registerResult.getError());
                errorLabel.setText(registerResult.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server");
            errorLabel.setText("Fehler bei der Kommunikation mit dem Server. Bitte starte das Spiel neu.");
        }
    }

    /**
     * Der "Login" Knopf wurde gedrückt.
     * Es wird zum Login-Fenster gewechselt.
     */
    @FXML
    protected void onLoginPressed() {
        App.switchScene("login/login.fxml");
    }

    /**
     * Der "Beenden" Knopf wurde gedrückt.
     * Das Spiel wird beendet.
     */
    @FXML
    protected void onExitPressed() {
        logger.log(Level.INFO, "Spiel wird beendet");
        Platform.exit();
    }
}
