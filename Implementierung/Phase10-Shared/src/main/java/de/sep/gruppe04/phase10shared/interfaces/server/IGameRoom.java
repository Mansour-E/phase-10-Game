package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.interfaces.client.IGameRoomListener;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;

public interface IGameRoom extends Remote {
    void register(IGameRoomListener listener);

    Result drawCard(String username, boolean fromDiscardPile);

    Result playPhase(String username);

    Result dockCard(String username, String usernameToDock);

    Result discardCard(String username);

    Result sendMessage(Message message);
}
