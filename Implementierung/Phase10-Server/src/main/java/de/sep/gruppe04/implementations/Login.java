package de.sep.gruppe04.implementations;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.database.JDBCPlayerDAO;
import de.sep.gruppe04.phase10shared.interfaces.ILogin;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Hashing;
import de.sep.gruppe04.utils.Logger;

import java.util.logging.Level;

public class Login implements ILogin {
    DBPlayerManager manager = new DBPlayerManager(new JDBCPlayerDAO());

    /**
     * Konstruktor zum Testen
     * @param manager Gemockter Manager
     */
    public Login(DBPlayerManager manager) {
        this.manager = manager;
    }

    /**
     * Normaler Konstruktor
     */
    public Login() {

    }

    /**
     * Führt eine Anmeldung für einen Nutzer durch
     * @param username Nutzername, der angemeldet werden soll
     * @param password Passwort für die Anmeldung
     * @return Ein Result, welches angibt, ob die Anmeldung erfolgreich war
     */
    @Override
    public Result<Integer> login(String username, String password) {
        String methodSource = "Login - login";

        if (manager.verifyPassword(username, password)) {
            Logger.log(Level.INFO, methodSource, "Login erfolgreich");
            return new Result<>(0);
        } else {
            Logger.log(Level.INFO, methodSource, "Falsche Anmeldedaten");
            return new Result<>("Der Nutzername oder das Passwort sind falsch");
        }
    }

    /**
     * Registriert einen neuen Nutzer
     * @param username Nutzername, der registriert werden soll
     * @param password Passwort für die Registrierung
     * @return Ein Result, welches angibt, ob die Registrierung erfolgreich war
     */
    @Override
    public Result<Integer> registerUser(String username, String password) {
        String methodSource = "Login - registerUser";

        Logger.log(Level.INFO, methodSource, "Nutzer wird registriert");

        return manager.registerNewUser(username, Hashing.hashPassword(password));
    }
}
