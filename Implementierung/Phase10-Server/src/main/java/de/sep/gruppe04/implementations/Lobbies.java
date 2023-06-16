package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.interfaces.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.*;
import de.sep.gruppe04.utils.Logger;

import java.rmi.RemoteException;
import java.util.logging.Level;

public class Lobbies implements ILobbies {
    /**
     * Lässt einen Nutzer einer Lobby beitreten
     * @param host Der Host der Lobby, der beigetreten werden soll
     * @param username Der Name, des Nutzers, der beitreten will
     * @return Ein Result, welches angibt, ob das Beitreten erfolgreich war
     */
    @Override
    public Result<Integer> join(String host, String username) {
        Lobby lobby = Server.getLobby(host);

        if (lobby != null) {
            if (lobby.getPlayer().size() >= 6) {
                return new Result<>("Lobby ist bereits voll");
            } else {
                Server.addPlayer(host, new LobbyPlayer(username, false, false));
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.NR_PLAYER_CHANGED, Server.getLobby(host)));
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.PLAYER_JOINED, new LobbyMessage(host, username, false, false)));
                return new Result<>(0);
            }
        }

        return new Result<>("Lobby konnte nicht gefunden werden");
    }

    /**
     * Erstellt eine neue Lobby
     * @param username Nutzer, der die Lobby erstellt
     * @return Ein Result, welches angibt, ob die Lobby erstellt wurde
     */
    @Override
    public Result<Lobby> createLobby(String username) {
        String methodSource = "Lobbies - createLobby";

        Lobby createdLobby = new Lobby(username);

        Server.addLobby(createdLobby);
        Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.LOBBY_OPENED, createdLobby));

        Logger.log(Level.INFO, methodSource, "Lobby created by \"" + username + "\"");

        return new Result<>(createdLobby);
    }

    @Override
    public Lobby[] getLobbies() throws RemoteException {
        return Server.getLobbies().toArray(new Lobby[0]);
    }
}
