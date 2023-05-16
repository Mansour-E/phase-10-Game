package de.sep.gruppe04.phase10client.login;

import de.sep.gruppe04.phase10shared.interfaces.ILogin;
import de.sep.gruppe04.phase10shared.utils.Hashing;
import de.sep.gruppe04.phase10shared.utils.Result;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoginController {
    private static final Logger logger = Logger.getLogger("LoginController");

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField pwField;

    ILogin loginStub = null;

    @FXML
    public void initialize() throws RemoteException, NotBoundException {
        Registry registry = LocateRegistry.getRegistry();
        logger.log(Level.INFO, "Client(Login): Registry lokalisiert");

        loginStub = (ILogin) registry.lookup("Login");
    }

    @FXML
    protected void onLogInPressed() {
        Result result = Hashing.hashPassword(pwField.getText());

        if (result.success && result.value instanceof String) {
            try {
                if(loginStub.login(usernameField.getText(), result.value.toString())) {
                    // TODO: Login
                } else {
                    // TODO: Show Error PopUp
                }
            } catch (RemoteException exception) {
                // TODO: Show Error PopUp
            }
        } else {
            // TODO: Show Error PopUp
        }
    }
}
