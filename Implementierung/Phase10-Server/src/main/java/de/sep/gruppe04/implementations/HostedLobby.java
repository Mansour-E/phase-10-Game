package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.client.ILobbyListener;
import de.sep.gruppe04.phase10shared.interfaces.server.IHostedLobby;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

public class HostedLobby implements IHostedLobby {
    @Override
    public Result addBot(boolean hard) {
        return null;
    }

    @Override
    public Result kick(String username) {
        return null;
    }

    @Override
    public void startGame() {

    }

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
