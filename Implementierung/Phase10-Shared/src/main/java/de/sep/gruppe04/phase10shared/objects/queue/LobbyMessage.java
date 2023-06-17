package de.sep.gruppe04.phase10shared.objects.queue;

import java.io.Serializable;

public record LobbyMessage(String host, String username, boolean isBot, boolean isHard) implements Serializable {
}
