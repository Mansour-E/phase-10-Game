package de.sep.gruppe04.database;

import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Hashing;
import de.sep.gruppe04.utils.Logger;

import java.util.logging.Level;

public class DBPlayerManager {
    /**
     * Vergleicht ein eingegebenes Passwort mit dem Passwort in der Datenbank, für den eingegebenen Nutzernamen
     * @param username Nutzername, des Nutzers, der sich anmelden möchte
     * @param password Das eingegebene Passwort
     * @return True, falls Daten korrekt waren
     */
    public static boolean verifyPassword(String username, String password) {
        String methodSource = "DBPlayerManager - verifyPassword";
        Logger.log(Level.INFO, methodSource, "Überprüfe Passwort für Nutzername \"" + username + "\"");

        JDBCPlayerDAO jdbcPlayerDAO = new JDBCPlayerDAO();
        jdbcPlayerDAO.startConnection();

        DBPlayer player = jdbcPlayerDAO.select(username);

        jdbcPlayerDAO.closeConnection();

        return player != null && Hashing.verifyPassword(password, player.getPassword());
    }

    /**
     * Legt einen neuen Nutzer in der Datenbank an, falls Nutzername nicht vergeben ist
     * @param username Nutzername, des Nutzers, der sich registrieren möchte
     * @param password Das eingegebene Passwort
     * @return Result, welches angibt, ob der Nutzer angelegt wurde
     */
    public static Result registerNewUser(String username, String password) {
        String methodSource = "DBPlayerManager - registerNewUser";
        Logger.log(Level.INFO, methodSource, "Neuer Nutzer wird angelegt");

        JDBCPlayerDAO jdbcPlayerDAO = new JDBCPlayerDAO();
        jdbcPlayerDAO.startConnection();

        DBPlayer player = jdbcPlayerDAO.select(username);

        if (player != null) {
            Logger.log(Level.INFO, methodSource, "Der Nutzername \"" + username + "\" war bereits vergeben");
            return new Result().failure("Dieser Nutzername ist bereits vergeben");
        }

        jdbcPlayerDAO.insert(new DBPlayer(username, password));

        player = jdbcPlayerDAO.select(username);

        if (player == null) {
            Logger.log(Level.INFO, methodSource, "Der Nutzer \"" + username + "\" konnte nicht angelegt werden");
            return new Result().failure("Es ist ein Fehler beim Erstellen aufgetreten. Bitte versuchen Sie es später noch einmal");
        }

        jdbcPlayerDAO.closeConnection();

        Logger.log(Level.INFO, methodSource, "Der Nutzer \"" + username + "\" wurde angelegt");
        return new Result().success("Registrieren erfolgreich");
    }
}
