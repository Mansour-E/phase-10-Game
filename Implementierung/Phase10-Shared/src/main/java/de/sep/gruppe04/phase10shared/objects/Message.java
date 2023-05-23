package de.sep.gruppe04.phase10shared.objects;

import java.time.LocalTime;

public record Message(String messageText, LocalTime timestamp, String sender) {
}
