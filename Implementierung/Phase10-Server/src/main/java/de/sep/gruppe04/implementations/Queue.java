package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.IQueue;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueUser;

import java.rmi.RemoteException;
import java.util.HashMap;

public class Queue implements IQueue {
    private static final HashMap<QueueUser, QueueMessage<?>[]> queueData = new HashMap<>();

    /**
     * Erzeugt eine neue Queue
     * @param username Der Nutzername für den die Queue
     */
    @Override
    public void create(String username) {
        queueData.put(new QueueUser(username, null), new QueueMessage[0]);
    }

    /**
     * Ändert den Typ, der Queue für den Nutzer
     * @param username Nutzer, dessen Queue-Type geändert werden soll
     * @param type Neuer Typ der Queue
     */
    @Override
    public void updateType(String username, QueueMessageType type) {
        QueueUser userToRemove = null;
        QueueMessage<?>[] messages = null;

        for (QueueUser user : queueData.keySet()) {
            if (user.username.equals(username)) {
                messages = queueData.get(user);
                userToRemove = user;
            }
        }

        queueData.remove(userToRemove);
        queueData.put(new QueueUser(username, type), messages);
    }

    /**
     * Lässt einen Client die Queue auf neue Nachrichten abfragen
     * @param username Der Nutzername für den die Queue abgefragt werden soll
     * @return Das Array an neuen Nachrichten
     */
    @Override
    public QueueMessage<?>[] listen(String username) {
        for (QueueUser user : queueData.keySet()) {
            QueueMessage<?>[] messages = queueData.get(user);
            queueData.put(user, new QueueMessage[0]);

            if (user.username.equals(username)) {
                return messages != null ? messages : new QueueMessage[0];
            }
        }
        return new QueueMessage[0];
    }

    @Override
    public void destroy(String username) throws RemoteException {
        QueueUser userToRemove = null;

        for (QueueUser user : queueData.keySet()) {
            if (user.username.equals(username)) {
                userToRemove = user;
            }
        }

        queueData.remove(userToRemove);
    }

    /**
     * Erstellt eine neue Nachricht für die Queues
     * @param message Die Nachricht, welche versendet werden soll
     */
    public static void addMessage(QueueMessage<?> message) {
        for (QueueUser user : queueData.keySet()) {
            if (user.getType() == message.queueMessageType()) {
                QueueMessage<?>[] messages = queueData.get(user);

                if (messages != null) {
                    QueueMessage<?>[] messagesExpanded = new QueueMessage[messages.length + 1];

                    System.arraycopy(messages, 0, messagesExpanded, 0, messages.length);

                    messagesExpanded[messages.length] = message;

                    queueData.put(user, messagesExpanded);
                }
            }
        }
    }
}
