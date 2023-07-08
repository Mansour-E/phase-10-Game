package de.sep.gruppe04.database;

import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;
import de.sep.gruppe04.utils.Hashing;
import de.sep.gruppe04.utils.Logger;

import java.util.logging.Level;

public class DBPlayerManager {
    private JDBCPlayerDAO jdbcPlayerDAO = null;

    public DBPlayerManager(JDBCPlayerDAO jdbcPlayerDAO) {
        this.jdbcPlayerDAO = jdbcPlayerDAO;
    }

    public DBPlayerManager() {
    }

    /**
     * Vergleicht ein eingegebenes Passwort mit dem Passwort in der Datenbank, für den eingegebenen Nutzernamen
     *
     * @param username Nutzername, des Nutzers, der sich anmelden möchte
     * @param password Das eingegebene Passwort
     * @return True, falls Daten korrekt waren
     */
    public boolean verifyPassword(String username, String password) {
        String methodSource = "DBPlayerManager - verifyPassword";
        Logger.log(Level.INFO, methodSource, "Überprüfe Passwort für Nutzername \"" + username + "\"");

        if (jdbcPlayerDAO == null) jdbcPlayerDAO = new JDBCPlayerDAO();

        jdbcPlayerDAO.startConnection();

        DBPlayer player = jdbcPlayerDAO.select(username);

        jdbcPlayerDAO.closeConnection();

        jdbcPlayerDAO = null;

        return player != null && Hashing.verifyPassword(password, player.getPassword());
    }

    /**
     * Legt einen neuen Nutzer in der Datenbank an, falls Nutzername nicht vergeben ist
     *
     * @param username Nutzername, des Nutzers, der sich registrieren möchte
     * @param password Das eingegebene Passwort
     * @return Result, welches angibt, ob der Nutzer angelegt wurde
     */
    public Result<Integer> registerNewUser(String username, String password) {
        String methodSource = "DBPlayerManager - registerNewUser";
        Logger.log(Level.INFO, methodSource, "Neuer Nutzer wird angelegt");

        if (jdbcPlayerDAO == null) jdbcPlayerDAO = new JDBCPlayerDAO();

        jdbcPlayerDAO.startConnection();

        DBPlayer player = jdbcPlayerDAO.select(username);

        if (player != null) {
            Logger.log(Level.INFO, methodSource, "Der Nutzername \"" + username + "\" war bereits vergeben");
            return new Result<>("Dieser Nutzername ist bereits vergeben");
        }

        jdbcPlayerDAO.insert(new DBPlayer(username, password));

        player = jdbcPlayerDAO.select(username);

        if (player == null) {
            Logger.log(Level.INFO, methodSource, "Der Nutzer \"" + username + "\" konnte nicht angelegt werden");
            return new Result<>("Es ist ein Fehler beim Erstellen aufgetreten. Bitte versuchen Sie es später noch einmal");
        }

        jdbcPlayerDAO.closeConnection();

        jdbcPlayerDAO = null;

        Logger.log(Level.INFO, methodSource, "Der Nutzer \"" + username + "\" wurde angelegt");
        return new Result<>(0);
    }

    /**
     * Löscht einen Nutzer aus der Datenbank
     *
     * @param username name des Nutzers, der gelöscht werden soll
     * @return True, falls Nutzer gelöscht wurde
     */
    public boolean deleteUser(String username) {
        String methodSource = "DBPlayerManager - deleteUser";
        Logger.log(Level.INFO, methodSource, "Nutzer wird gelöscht");

        if (jdbcPlayerDAO == null) jdbcPlayerDAO = new JDBCPlayerDAO();

        jdbcPlayerDAO.startConnection();

        jdbcPlayerDAO.delete(username);

        DBPlayer player = jdbcPlayerDAO.select(username);

        jdbcPlayerDAO = null;

        return player == null;
    }

    /**
     * Liest die Stats eines Nutzers aus der Datenbank aus
     *
     * @param username Name des Nutzers, dessen Stats geladen werden sollen
     * @return Result, welches angibt, ob die Stats geladen werden konnten (Beinhaltet die Stats bei Erfolg)
     */
    public Result<Stat> getStats(String username) {
        String methodSource = "DBPlayerManager - getStats";
        Logger.log(Level.INFO, methodSource, "Stats werden abgerufen");

        if (jdbcPlayerDAO == null) jdbcPlayerDAO = new JDBCPlayerDAO();

        jdbcPlayerDAO.startConnection();

        DBPlayer player = jdbcPlayerDAO.select(username);

        jdbcPlayerDAO.closeConnection();

        jdbcPlayerDAO = null;

        if (player == null) {
            return new Result<>("Nutzer \"" + username + "\" ist nicht in der Datenbank vorhanden");
        } else {
            int hours = player.getTimePlayed() / 3600;
            int minutes = (player.getTimePlayed() % 3600) / 60;
            int seconds = player.getTimePlayed() % 60;

            return new Result<>(new Stat(
                    player.getGamesPlayed(),
                    player.getGamesWon(),
                    player.getGamesPlayed() - player.getGamesWon(),
                    player.getGamesPlayed() > 0 ? (double) player.getGamesWon() / player.getGamesPlayed() : 0,
                    String.format("%02d:%02d:%02d", hours, minutes, seconds)
            ));
        }
    }

    /**
     * Aktualisiert die Stats eines users
     *
     * @param username   Name des Nutzers, dessen Stats aktualisiert werden sollen
     * @param won        Der Status, ob der Spieler gewonnen hat
     * @param timePlayed Die Zeit, die addiert werden muss (in Sekunden)
     */
    @ExcludeFromCoverage
    public void updateStats(String username, boolean won, int timePlayed) {
        String methodSource = "DBPlayerManager - updateStats";
        Logger.log(Level.INFO, methodSource, "Stats für Nutzer \"" + username + "\" werden aktualisiert");

        if (jdbcPlayerDAO == null) jdbcPlayerDAO = new JDBCPlayerDAO();

        jdbcPlayerDAO.startConnection();

        DBPlayer player = jdbcPlayerDAO.select(username);

        if (player != null) {
            player.addGame();
            if (won) player.addWin();
            player.addTimePlayed(timePlayed);

            jdbcPlayerDAO.update(player);
        }

        jdbcPlayerDAO.closeConnection();

        jdbcPlayerDAO = null;
    }
}
