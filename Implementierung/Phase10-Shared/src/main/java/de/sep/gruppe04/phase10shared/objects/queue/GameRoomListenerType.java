package de.sep.gruppe04.phase10shared.objects.queue;

import java.io.Serializable;

public enum GameRoomListenerType implements Serializable {
    GAME_STATE_CHANGED, PLAYER_LEFT, GAME_OVER, MESSAGE_SENT
}
