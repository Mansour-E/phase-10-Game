package de.sep.gruppe04.database;

import de.sep.gruppe04.phase10shared.exeptions.LoginException;
import de.sep.gruppe04.phase10shared.objects.Error;
import de.sep.gruppe04.phase10shared.objects.Result;

public class DBPlayerManager {
    public static boolean verifyPassword(String username, String password) {
        JDBCPlayerDAO jdbcPlayerDAO = new JDBCPlayerDAO();
        jdbcPlayerDAO.startConnection();

        DBPlayer player = jdbcPlayerDAO.select(username);

        jdbcPlayerDAO.closeConnection();

        return player != null && player.getPassword().equals(password);
    }

    public static Result registerNewUser(String username, String password) {
        JDBCPlayerDAO jdbcPlayerDAO = new JDBCPlayerDAO();
        jdbcPlayerDAO.startConnection();

        DBPlayer player = jdbcPlayerDAO.select(username);

        if (player != null) {
            return new Result(new Error(new LoginException(), "Dieser Nutzername ist bereits vergeben"));
        }

        jdbcPlayerDAO.insert(new DBPlayer(username, password));

        player = jdbcPlayerDAO.select(username);

        if (player == null) {
            return new Result(new Error(new LoginException(), "Es ist ein Fehler beim Erstellen aufgetreten. Bitte versuchen Sie es später noch einmal"));
        }

        jdbcPlayerDAO.closeConnection();

        return new Result("Registrieren erfolgreich");
    }
}
