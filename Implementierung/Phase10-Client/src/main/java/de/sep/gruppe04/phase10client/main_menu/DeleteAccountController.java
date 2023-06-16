package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.IAccount;
import javafx.fxml.FXML;

import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DeleteAccountController {
    private static final Logger logger = Logger.getLogger("DeleteAccountController");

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
    protected void onDeletePressed() {
        try {
            boolean deleteResult = accountStub.delete(App.getCurrentUser());

            if (deleteResult) {
                logger.log(Level.INFO, "Account deleted");

                QueueController.destroy();
                logger.log(Level.INFO, "Queue destroyed");

                App.setCurrentUser("");

                App.switchScene("login/login.fxml");
            } else {
                logger.log(Level.WARNING, "Nutzer konnte nicht gelöscht werden");
            }
        } catch (RemoteException e) {
            logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server");
        }
    }

    @FXML
    protected void onBackPressed() {
        App.switchScene("main_menu/main_menu.fxml");
    }
}
