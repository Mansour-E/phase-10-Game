package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.interfaces.server.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.LobbiesListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import de.sep.gruppe04.utils.Logger;

import java.rmi.RemoteException;
import java.util.logging.Level;

public class Lobbies implements ILobbies {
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
        Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.LOBBY_OPENED, createdLobby));

        Logger.log(Level.INFO, methodSource, "Lobby created by \"" + username + "\"");

        return new Result<>(0);
    }

    @Override
    public Lobby[] getLobbies() throws RemoteException {
        return Server.getLobbies().toArray(new Lobby[0]);
    }
}
