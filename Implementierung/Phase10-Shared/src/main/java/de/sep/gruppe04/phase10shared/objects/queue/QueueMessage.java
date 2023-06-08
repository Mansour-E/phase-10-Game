package de.sep.gruppe04.phase10shared.objects.queue;

import java.io.Serializable;

public class QueueMessage<T extends Serializable> implements Serializable {
    public QueueMessageType queueMessageType;
    public Enum<?> subType;
    public T data;

    public QueueMessage(QueueMessageType queueMessageType, Enum<?> subType, T data) {
        this.queueMessageType = queueMessageType;
        this.subType = subType;
        this.data = data;
    }
}
