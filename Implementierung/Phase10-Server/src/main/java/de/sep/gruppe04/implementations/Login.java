package de.sep.gruppe04.implementations;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.phase10shared.interfaces.server.ILogin;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Hashing;
import de.sep.gruppe04.utils.Logger;

import java.util.logging.Level;

public class Login implements ILogin {
    /**
     * Führt eine Anmeldung für einen Nutzer durch
     * @param username Nutzername, der angemeldet werden soll
     * @param password Passwort für die Anmeldung
     * @return Ein Result, welches angibt, ob die Anmeldung erfolgreich war
     */
    @Override
    public Result login(String username, String password) {
        String methodSource = "Login - login";

        if (DBPlayerManager.verifyPassword(username, password)) {
            Logger.log(Level.INFO, methodSource, "Login erfolgreich");
            return new Result().success("Login erfolgreich");
        } else {
            Logger.log(Level.INFO, methodSource, "Falsche Anmeldedaten");
            return new Result().failure("Der Nutzername oder das Passwort sind falsch");
        }
    }

    /**
     * Registriert einen neuen Nutzer
     * @param username Nutzername, der registriert werden soll
     * @param password Passwort für die Registrierung
     * @return Ein Result, welches angibt, ob die Registrierung erfolgreich war
     */
    @Override
    public Result registerUser(String username, String password) {
        String methodSource = "Login - registerUser";

        Logger.log(Level.INFO, methodSource, "Nutzer wird registriert");

        return DBPlayerManager.registerNewUser(username, Hashing.hashPassword(password));
    }
}
