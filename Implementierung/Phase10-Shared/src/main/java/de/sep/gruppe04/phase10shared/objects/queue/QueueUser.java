package de.sep.gruppe04.phase10shared.objects.queue;

import java.io.Serializable;

public class QueueUser implements Serializable {
    public final String username;

    private QueueMessageType type;


    public QueueUser(String username, QueueMessageType type) {
        this.username = username;
        this.type = type;
    }

    public QueueMessageType getType() {
        return type;
    }

    public void setType(QueueMessageType type) {
        this.type = type;
    }
}
