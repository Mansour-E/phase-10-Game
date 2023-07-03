package de.sep.gruppe04.phase10shared.objects.queue;

import java.io.Serializable;

public record GameRoomMessage(String host, String username) implements Serializable {
}
