package de.sep.gruppe04.implementations;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.phase10shared.interfaces.server.IAccount;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;

public class Account implements IAccount {
    /**
     * Löscht den Account des Nutzers
     * @param username Der Nutzername des Nutzers, dessen Account gelöscht werden soll
     * @return Ein Result, welches angibt, ob das Löschen geklappt hat
     */
    @Override
    public boolean delete(String username) {
        return DBPlayerManager.deleteUser(username);
    }

    /**
     * Liest die Stats eines Nutzers aus der Datenbank
     * @param username Der Nutzername des Nutzers, dessen Stats gelesen werden sollen
     * @return Ein Result mit den Stats
     */
    @Override
    public Result<Stat> stats(String username) {
        return DBPlayerManager.getStats(username);
    }
}
