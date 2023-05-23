package de.sep.gruppe04.phase10shared.interfaces.client;

import de.sep.gruppe04.phase10shared.objects.Message;

import java.rmi.Remote;

public interface ILobbyListener extends IListener, Remote {
    void playerJoined(String username);

    void playerLeft(String username);

    void botAdded(String username);

    void botRemoved(String username);

    void hostLeft();

    void messageSent(Message message);
}
