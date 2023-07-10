package de.sep.gruppe04.phase10shared.objects.queue;

import java.io.Serializable;

public record QueueMessage<T extends Serializable>(QueueMessageType queueMessageType, Enum<?> subType,
                                                   T data) implements Serializable {
}
