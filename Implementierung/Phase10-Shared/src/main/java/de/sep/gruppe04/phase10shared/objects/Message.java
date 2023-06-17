package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;
import java.time.LocalTime;

public record Message(String host, String messageText, String timestamp, String sender) implements Serializable {
}
