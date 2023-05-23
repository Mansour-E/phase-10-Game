package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.interfaces.client.ILobbyListener;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;

public interface IJoinedLobby extends Remote {
    void register(ILobbyListener listener);

    Result leave(String username);

    Result sendMessage(Message message);
}
