package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.client.IOpenLobbiesListener;
import de.sep.gruppe04.phase10shared.interfaces.server.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Result;

public class Lobbies implements ILobbies {
    /**
     * Registriert den Listener für die offenen Lobbies
     * @param listener Der Listener, der registriert werden soll
     */
    @Override
    public void register(IOpenLobbiesListener listener) {

    }

    /**
     * Lässt einen Nutzer einer Lobby beitreten
     * @param lobbyId Die ID der Lobby, der beigetreten werden soll
     * @param username Der Name, des Nutzers, der beitreten will
     * @return Ein Result, welches angibt, ob das Beitreten erfolgreich war
     */
    @Override
    public Result join(int lobbyId, String username) {
        return null;
    }
}
