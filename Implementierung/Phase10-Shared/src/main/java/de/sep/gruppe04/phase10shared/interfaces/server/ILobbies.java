package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.interfaces.client.IOpenLobbiesListener;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;

public interface ILobbies extends Remote {
    void register(IOpenLobbiesListener listener);

    Result join(int lobbyId, String username);
}
