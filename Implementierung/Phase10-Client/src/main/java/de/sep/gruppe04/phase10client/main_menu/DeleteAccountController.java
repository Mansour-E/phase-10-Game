package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.server.IAccount;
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

public class DeleteAccountController {
    private static final Logger logger = Logger.getLogger("DeleteAccountController");

    @FXML
    public Label textlabel;

    private IAccount accountStub = null;

    @FXML
    public void initialize() {
        accountStub = RMIConnection.connectToAccount();

        if (accountStub != null) {
            logger.log(Level.INFO, "Client(Account): Stub geladen");
        } else {
            logger.log(Level.WARNING, "Client(Account): Stub konnte nicht geladen werden");
        }
    }

    @FXML
    protected void onDeletePressed() throws IOException {
        try {
            Result<Integer> deleteResult = accountStub.delete(App.getCurrentUser());

            if (deleteResult.isSuccess()) {
                logger.log(Level.INFO, "Account deleted");

                QueueController.destroy();
                logger.log(Level.INFO, "Queue destroyed");

                App.setCurrentUser("");

                Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("login/login.fxml")), null, new JavaFXBuilderFactory());

                Stage stage = (Stage) textlabel.getScene().getWindow();

                stage.getScene().setRoot(page);
            }
        } catch (RemoteException e) {
            logger.log(Level.INFO, "Fehler bei Kommunikation mit Server");
        }
    }

    @FXML
    protected void onBackPressed() throws IOException {
        Parent page = FXMLLoader.load(Objects.requireNonNull(App.class.getResource("main_menu/main_menu.fxml")), null, new JavaFXBuilderFactory());

        Stage stage = (Stage) textlabel.getScene().getWindow();

        stage.getScene().setRoot(page);
    }
}
