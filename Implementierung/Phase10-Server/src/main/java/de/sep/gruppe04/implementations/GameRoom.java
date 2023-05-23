package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.client.IGameRoomListener;
import de.sep.gruppe04.phase10shared.interfaces.server.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

public class GameRoom implements IGameRoom {
    @Override
    public void register(IGameRoomListener listener) {

    }

    @Override
    public Result drawCard(String username, boolean fromDiscardPile) {
        return null;
    }

    @Override
    public Result playPhase(String username) {
        return null;
    }

    @Override
    public Result dockCard(String username, String usernameToDock) {
        return null;
    }

    @Override
    public Result discardCard(String username) {
        return null;
    }

    @Override
    public Result sendMessage(Message message) {
        return null;
    }
}
