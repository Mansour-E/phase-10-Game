package de.sep.gruppe04.phase10shared.objects.queue;

import java.io.Serializable;

public enum LobbyListenerType implements Serializable {
    PLAYER_JOINED, PLAYER_LEFT, HOST_LEFT, MESSAGE_SENT, GAME_STARTED
}
