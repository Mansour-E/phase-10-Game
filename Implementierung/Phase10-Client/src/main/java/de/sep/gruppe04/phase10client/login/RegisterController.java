package de.sep.gruppe04.phase10client.login;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.server.ILogin;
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

public class RegisterController {
    private static final Logger logger = Logger.getLogger("LoginController");

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField pwField;
    @FXML
    private PasswordField pwRepeatField;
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
    protected void onRegisterPressed() throws IOException {
        if (!pwField.getText().equals(pwRepeatField.getText())) {
            errorLabel.setText("Deine eingegeben Passwörter stimmen nicht überein");
            return;
        }

        try {
            Result<Integer> registerResult = loginStub.registerUser(usernameField.getText(), pwField.getText());

            if(registerResult.isSuccess()) {
                logger.log(Level.INFO, "Registrierung erfolgreich");
                App.setCurrentUser(usernameField.getText()); // Setzt den Nutzer
                QueueController.create(); // Startet die Queue für diesen Nutzer

                Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/main_menu.fxml")), null, new JavaFXBuilderFactory());

                Stage stage = (Stage) usernameField.getScene().getWindow();

                stage.getScene().setRoot(page);

            } else {
                logger.log(Level.INFO, "Fehler beim Registrieren: {0}", registerResult.getError());
                errorLabel.setText(registerResult.getError());
            }
        } catch (RemoteException exception) {
            logger.log(Level.INFO, "Fehler bei Kommunikation mit Server");
            errorLabel.setText("Fehler bei der Kommunikation mit dem Server. Bitte starte das Spiel neu.");
        }
    }

    @FXML
    protected void onLoginPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("login/login.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) usernameField.getScene().getWindow();

        stage.getScene().setRoot(page);
    }

    @FXML
    protected void onExitPressed() {
        logger.log(Level.INFO, "Spiel wird beendet");
        Platform.exit();
    }
}
