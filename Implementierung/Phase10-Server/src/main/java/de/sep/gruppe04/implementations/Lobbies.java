package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.interfaces.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Constants;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.*;
import de.sep.gruppe04.utils.Logger;

import java.util.logging.Level;

public class Lobbies implements ILobbies {
    /**
     * Lässt einen Nutzer einer Lobby beitreten
     *
     * @param host     Der Host der Lobby, der beigetreten werden soll
     * @param username Der Name, des Nutzers, der beitreten will
     * @return Ein Result, welches angibt, ob das Beitreten erfolgreich war
     */
    @Override
    public Result<Lobby> join(String host, String username) {
        String methodSource = "Lobbies - join";

        Lobby lobby = Server.getLobby(host);

        if (lobby != null) {
            if (lobby.getPlayer().size() >= Constants.MAX_PLAYER) {
                Logger.log(Level.INFO, methodSource, "\"" + username + "\" wollte der Lobby von \"" + host + "\" beitreten, aber diese war voll");
                return new Result<>("Lobby ist bereits voll");
            } else {
                Server.addPlayer(host, new LobbyPlayer(username, false, false));
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.NR_PLAYER_CHANGED, Server.getLobby(host)));
                Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.PLAYER_JOINED, new LobbyMessage(host, username, false, false)));
                Logger.log(Level.INFO, methodSource, "\"" + username + "\" ist der Lobby von \"" + host + "\" beigetreten");
                return new Result<>(Server.getLobby(host));
            }
        }

        Logger.log(Level.INFO, methodSource, "\"" + username + "\" wollte der Lobby von \"" + host + "\" beitreten, aber diese existiert nicht");
        return new Result<>("Lobby konnte nicht gefunden werden");
    }

    /**
     * Erstellt eine neue Lobby
     *
     * @param username Nutzer, der die Lobby erstellt
     * @return Ein Result, welches angibt, ob die Lobby erstellt wurde
     */
    @Override
    public Result<Lobby> createLobby(String username) {
        String methodSource = "Lobbies - createLobby";

        if (Server.getLobby(username) != null) {
            return new Result<>("Es existiert bereits eine Lobby mit diesem Host");
        }

        Lobby createdLobby = new Lobby(username);

        Server.addLobby(createdLobby);
        Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBIES, LobbiesListenerType.LOBBY_OPENED, createdLobby));

        Logger.log(Level.INFO, methodSource, "Eine Lobby wurde von \"" + username + "\" erstellt");

        return new Result<>(createdLobby);
    }

    /**
     * Ruft alle offenen Lobbies ab
     *
     * @return Ein Result mit den Lobbies
     */
    @Override
    public Result<Lobby[]> getLobbies() {
        String methodSource = "Lobbies - getLobbies";

        Logger.log(Level.INFO, methodSource, "Es werden alle Lobbies abgerufen");
        return new Result<>(Server.getLobbies().toArray(new Lobby[0]));
    }
}
