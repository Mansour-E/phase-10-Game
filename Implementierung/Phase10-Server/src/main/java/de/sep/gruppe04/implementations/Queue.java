package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.interfaces.IQueue;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import de.sep.gruppe04.utils.Logger;

import java.util.HashMap;
import java.util.logging.Level;

public class Queue implements IQueue {
    private static final HashMap<String, QueueMessage<?>[]> queueData = new HashMap<>();

    public static HashMap<String, QueueMessage<?>[]> getQueueData() {
        return queueData;
    }

    /**
     * Erstellt eine neue Nachricht für die Queues
     *
     * @param message Die Nachricht, welche versendet werden soll
     */
    public static void addMessage(QueueMessage<?> message) {
        String methodSource = "Queue - addMessage";

        Logger.log(Level.INFO, methodSource, "Neue Nachricht vom Typ " + message.queueMessageType() + " mit Sub-Typ " + message.subType() + " wird in die Queue geladen");

        if (message.queueMessageType() == QueueMessageType.GAME_ROOM && message.subType() == GameRoomListenerType.GAME_STATE_CHANGED) {
            // Hier erhält jeder Spieler eine persönliche Nachricht, sodass jeder Spieler nur seine eigenen Handkarten erhält

            System.out.println(message.data());

            for (String user : queueData.keySet()) {
                GameState state = (GameState) message.data();

                if (user.equals(state.user())) {
                    addMessageToUserQueue(user, message);
                }
            }
        } else {
            for (String user : queueData.keySet()) {
                addMessageToUserQueue(user, message);
            }
        }
    }

    private static void addMessageToUserQueue(String user, QueueMessage<?> message) {
        QueueMessage<?>[] messages = queueData.get(user);

        QueueMessage<?>[] messagesExpanded = new QueueMessage[messages.length + 1];

        System.arraycopy(messages, 0, messagesExpanded, 0, messages.length);

        messagesExpanded[messages.length] = message;

        queueData.put(user, messagesExpanded);
    }

    /**
     * Erzeugt eine neue Queue
     *
     * @param username Der Nutzername für den die Queue erstellt wird
     */
    @Override
    public void create(String username) {
        String methodSource = "Queue - create";

        queueData.put(username, new QueueMessage[0]);
        Logger.log(Level.INFO, methodSource, "Neue Queue für Nutzer \"" + username + "\" kreiert");
    }

    /**
     * Lässt einen Client die Queue auf neue Nachrichten abfragen
     *
     * @param username Der Nutzername für den die Queue abgefragt werden soll
     * @return Das Array an neuen Nachrichten
     */
    @Override
    public QueueMessage<?>[] listen(String username) {
        String methodSource = "Queue - listen";

        for (String user : queueData.keySet()) {
            QueueMessage<?>[] messages = queueData.get(user);

            if (user.equals(username)) {
                queueData.put(user, new QueueMessage[0]);

                if (messages.length > 0) {
                    Logger.log(Level.INFO, methodSource, "Der Nutzer \"" + username + "\" hat neue Nachrichten abgerufen");
                }

                return messages;
            }
        }
        return new QueueMessage[0];
    }

    /**
     * Entfernt eine Queue
     *
     * @param username der Nutzername der Queue der entfernt wird
     */
    @Override
    public void destroy(String username) {
        String methodSource = "Queue - destroy";

        String userToRemove = null;

        for (String user : queueData.keySet()) {
            if (user.equals(username)) {
                userToRemove = user;
            }
        }

        Logger.log(Level.INFO, methodSource, "Die Queue für den Nutzer \"" + username + "\" wurde zerstört");
        queueData.remove(userToRemove);
    }
}
