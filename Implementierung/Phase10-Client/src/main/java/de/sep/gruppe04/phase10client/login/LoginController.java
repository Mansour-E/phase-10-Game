package de.sep.gruppe04.phase10client.login;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.server.ILogin;
import de.sep.gruppe04.phase10shared.utils.Hashing;
import de.sep.gruppe04.phase10shared.objects.Result;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoginController {
    private static final Logger logger = Logger.getLogger("LoginController");

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField pwField;
    @FXML
    private Label errorLabel;

    ILogin loginStub = null;

    @FXML
    public void initialize() {
        loginStub = RMIConnection.connectToLogin();

        if (loginStub != null) {
            logger.log(Level.INFO, "Client(Login): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Login): Stub konnte nicht geladen werden");
        }
    }

    @FXML
    protected void onLoginPressed() {
        Result hashResult = Hashing.hashPassword(pwField.getText());

        if (hashResult.isSuccess() && hashResult.getValue() instanceof String) {
            try {
                Result loginResult = loginStub.login(usernameField.getText(), hashResult.getValue().toString());

                if(loginResult.isSuccess()) {
                    logger.log(Level.INFO, "Login erfolgreich");
                    errorLabel.setText("Eingeloggt");
                    // TODO: Login (Also in das game fenster wechseln)
                } else {
                    logger.log(Level.INFO, "Falscher Nutzername oder falsches Passwort eingegeben");
                    errorLabel.setText(loginResult.getError());
                }
            } catch (RemoteException exception) {
                logger.log(Level.INFO, "Fehler bei Kommunikation mit Server:");
                exception.printStackTrace();
                errorLabel.setText("Fehler bei der Kommunikation mit dem Server. Bitte starte das Spiel neu.");
            }
        } else {
            logger.log(Level.INFO, "Fehler bei Hashing aufgetreten");
            errorLabel.setText(hashResult.getError());
        }
    }

    @FXML
    protected void onRegisterPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("login/register.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) usernameField.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    @FXML
    protected void onExitPressed() {
        logger.log(Level.INFO, "Spiel wird beendet");
        Platform.exit();
    }
}
