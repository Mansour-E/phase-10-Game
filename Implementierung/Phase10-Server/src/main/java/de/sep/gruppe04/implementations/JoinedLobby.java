package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.client.ILobbyListener;
import de.sep.gruppe04.phase10shared.interfaces.server.IJoinedLobby;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

public class JoinedLobby implements IJoinedLobby {
    @Override
    public void register(ILobbyListener listener) {

    }

    @Override
    public Result leave(String username) {
        return null;
    }

    @Override
    public Result sendMessage(Message message) {
        return null;
    }
}
