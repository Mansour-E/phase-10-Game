package de.sep.gruppe04.phase10shared.interfaces.client;

import de.sep.gruppe04.phase10shared.objects.Lobby;

import java.rmi.Remote;

public interface IOpenLobbiesListener extends IListener, Remote {
    void lobbyOpened(Lobby lobby);
}
