package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;

public interface IHostedLobby extends IJoinedLobby, Remote {
    Result addBot(boolean hard);

    Result kick(String username);

    void startGame();
}
