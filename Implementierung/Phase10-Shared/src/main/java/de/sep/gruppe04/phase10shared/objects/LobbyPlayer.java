package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;

public record LobbyPlayer(String username, boolean isBot, boolean isHard) implements Serializable {
}
