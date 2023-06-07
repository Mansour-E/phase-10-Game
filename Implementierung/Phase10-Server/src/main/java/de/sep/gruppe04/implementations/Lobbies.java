package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.interfaces.client.IOpenLobbiesListener;
import de.sep.gruppe04.phase10shared.interfaces.server.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Logger;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

public class Lobbies implements ILobbies {
    List<IOpenLobbiesListener> openLobbiesListenerList = new ArrayList<>();

    /**
     * Registriert den Listener für die offenen Lobbies
     * @param listener Der Listener, der registriert werden soll
     */
    @Override
    public void register(IOpenLobbiesListener listener) {
        openLobbiesListenerList.add(listener);
    }

    /**
     * Entfernt einen Listener für die offenen Lobbies
     * @param listener Der Listener, der entfernt werden soll
     */
    @Override
    public void delist(IOpenLobbiesListener listener) throws RemoteException {
        openLobbiesListenerList.remove(listener);
    }

    /**
     * Lässt einen Nutzer einer Lobby beitreten
     * @param lobbyId Die ID der Lobby, der beigetreten werden soll
     * @param username Der Name, des Nutzers, der beitreten will
     * @return Ein Result, welches angibt, ob das Beitreten erfolgreich war
     */
    @Override
    public Result<Integer> join(int lobbyId, String username) {
        return null;
    }

    /**
     * Erstellt eine neue Lobby
     * @param username Nutzer, der die Lobby erstellt
     * @return Ein Result, welches angibt, ob die Lobby erstellt wurde
     */
    @Override
    public Result<Integer> createLobby(String username) {
        String methodSource = "Lobbies - createLobby";

        Lobby createdLobby = new Lobby(username);

        Server.addLobby(createdLobby);

        Logger.log(Level.INFO, methodSource, "Lobby created by \"" + username + "\"");

        for (IOpenLobbiesListener listener : openLobbiesListenerList) {
            Logger.log(Level.INFO, methodSource, "Telling listener that a lobby was created");
            listener.lobbyOpened(createdLobby);
        }

        return new Result<>(0);
    }
}
