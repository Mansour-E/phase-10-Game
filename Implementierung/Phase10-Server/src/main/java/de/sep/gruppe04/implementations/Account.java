package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.server.IAccount;
import de.sep.gruppe04.phase10shared.objects.Result;

public class Account implements IAccount {
    /**
     * Löscht den Account des Nutzers
     * @param username Der Nutzername des Nutzers, dessen Account gelöscht werden soll
     * @return Ein Result, welches angibt, ob das Löschen geklappt hat
     */
    @Override
    public Result<Integer> delete(String username) {
        // TODO
        return null;
    }

    /**
     * Liest die Stats eines Nutzers aus der Datenbank
     * @param username Der Nutzername des Nutzers, dessen Stats gelesen wered sollen
     * @return Ein Result mit den Stats
     */
    @Override
    public Result<Integer> stats(String username) {
        // TODO
        return null;
    }
}
