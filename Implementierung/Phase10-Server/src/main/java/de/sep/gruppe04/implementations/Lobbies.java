package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.client.IOpenLobbiesListener;
import de.sep.gruppe04.phase10shared.interfaces.server.ILobbies;
import de.sep.gruppe04.phase10shared.objects.Result;

public class Lobbies implements ILobbies {
    @Override
    public void register(IOpenLobbiesListener listener) {

    }

    @Override
    public Result join(int lobbyId, String username) {
        return null;
    }
}
