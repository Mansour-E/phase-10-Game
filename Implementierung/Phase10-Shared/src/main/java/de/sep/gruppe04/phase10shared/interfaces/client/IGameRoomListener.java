package de.sep.gruppe04.phase10shared.interfaces.client;

import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Message;

import java.rmi.Remote;

public interface IGameRoomListener extends IListener, Remote {
    void gameStateChange(GameState newGameState);

    void messageSent(Message message);
}
