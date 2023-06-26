package de.sep.gruppe04.phase10client.rmi;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.LobbiesListener;
import de.sep.gruppe04.phase10client.listeners.LobbyListener;
import de.sep.gruppe04.phase10shared.interfaces.IQueue;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;

import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class QueueController implements Runnable {
    private static final Logger logger = Logger.getLogger("QueueController");

    private static IQueue queueStub = null;
    private static volatile boolean running = true;
    private static volatile QueueMessageType currentType = null;

    /**
     * Erstellt eine neue Queue, um Nachrichten vom Server zu empfangen
     */
    public static void create() {
        queueStub = RMIConnection.connectToQueue();

        if (queueStub != null) {
            try {
                logger.log(Level.INFO, "Client(Queue): Stub geladen");

                queueStub.create(App.getCurrentUser());

                logger.log(Level.INFO, "Queue-Thread wird gestartet");
                QueueController queueController = new QueueController();
                Thread queueThread = new Thread(queueController);
                queueThread.start();
            } catch (RemoteException exception) {
                logger.log(Level.INFO, "Fehler bei Kommunikation mit Server:");
                exception.printStackTrace();
            }
        } else {
            logger.log(Level.WARNING, "Client(Queue): Stub konnte nicht geladen werden");
        }
    }

    /**
     * Updated welche Art von Nachrichten gerade vom Client verarbeitet werden
     * @param type Der neue Typ, der angibt, welche Art von Nachrichten bearbeitet werden
     */
    public static void updateQueueType(QueueMessageType type) {
        currentType = type;
    }

    /**
     * Entfernt die Queue wieder vom Server
     */
    public static void destroy() {
        running = false;
        try {
            queueStub.destroy(App.getCurrentUser());
            logger.log(Level.INFO, "Queue wird beendet");
        } catch (RemoteException e) {
            logger.log(Level.WARNING, "Client(Queue): Stub ist nicht geladen");
        }
    }

    /**
     * Startet das Abfragen nach neuen Nachrichten
     */
    @Override
    public void run() {
        while (running) {
            try {
                QueueMessage<?>[] messages = queueStub.listen(App.getCurrentUser());

                for (QueueMessage<?> message : messages) {
                    if (currentType != null && currentType.equals(message.queueMessageType())) {
                        logger.log(Level.INFO, "Neue Nachricht vom Typ \"{0}\" erhalten", message.queueMessageType());
                        switch (message.queueMessageType()) {
                            case LOBBIES:
                                LobbiesListener.processMessage(message);
                                break;
                            case LOBBY:
                                LobbyListener.processMessage(message);
                                break;
                            case GAME_ROOM:
                                //GameRoomListener.processMessage((QueueMessage<>) message));
                                break;
                        }
                    }
                }

                // IntelliJ schmeißt hier eine Warnung, welche aber nicht richtig ist.
                // Hier soll alle 0,5 Sekunden überprüft werden, ob eine neue Nachricht vorliegt
                // noinspection BusyWait
                Thread.sleep(500);
            } catch (RemoteException exception) {
                logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server");
                exception.printStackTrace();
            } catch (InterruptedException exception) {
                logger.log(Level.WARNING, "Fehler während des Sleepens des Threads");
                exception.printStackTrace();
            }
        }
    }

    public static QueueMessageType getCurrentType() {
        return currentType;
    }
}
