package de.sep.gruppe04.implementations;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.database.JDBCPlayerDAO;
import de.sep.gruppe04.phase10shared.interfaces.IAccount;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;
import de.sep.gruppe04.utils.Logger;

import java.util.logging.Level;

public class Account implements IAccount {
    DBPlayerManager manager = new DBPlayerManager(new JDBCPlayerDAO());

    /**
     * Konstruktor zum Testen
     * @param manager Gemockter Manager
     */
    public Account(DBPlayerManager manager) {
        this.manager = manager;
    }

    /**
     * Normaler Konstruktor
     */
    public Account() {

    }

    /**
     * Löscht den Account des Nutzers
     * @param username Der Nutzername des Nutzers, dessen Account gelöscht werden soll
     * @return Ein Result, welches angibt, ob das Löschen geklappt hat
     */
    @Override
    public boolean delete(String username) {
        String methodSource = "Account - delete";

        Logger.log(Level.INFO, methodSource, "Nutzer \"" + username + "\" wird gelöscht");
        return manager.deleteUser(username);
    }

    /**
     * Liest die Stats eines Nutzers aus der Datenbank
     * @param username Der Nutzername des Nutzers, dessen Stats gelesen werden sollen
     * @return Ein Result mit den Stats
     */
    @Override
    public Result<Stat> stats(String username) {
        String methodSource = "Account - stats";

        Logger.log(Level.INFO, methodSource, "Stats für den Nutzer \"" + username + "\" werden abgerufen");
        return manager.getStats(username);
    }
}
