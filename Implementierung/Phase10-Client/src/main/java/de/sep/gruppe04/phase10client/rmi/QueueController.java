package de.sep.gruppe04.phase10client.rmi;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.LobbiesListener;
import de.sep.gruppe04.phase10shared.interfaces.server.IQueue;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;

import java.rmi.RemoteException;

public class QueueController implements Runnable {
    private static IQueue queueStub = null;

    /**
     * Erstellt eine neue Queue, um Nachrichten vom Server zu empfangen
     */
    public static void create() {
        queueStub = RMIConnection.connectToQueue();

        if (queueStub != null) {
            try {
                queueStub.create(App.getCurrentUser());

                QueueController queueController = new QueueController();
                Thread queueThread = new Thread(queueController);
                queueThread.start();
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Startet das Abfragen nach neuen Nachrichten
     */
    @Override
    public void run() {
        // TODO: Schleife beenden? Muss eigentlich nur beendet werden, wenn das Spiel eh geschlossen wird
        while (true) {
            try {
                QueueMessage<?>[] messages = queueStub.listen(App.getCurrentUser());

                for (QueueMessage<?> message : messages) {
                    switch (message.queueMessageType) {
                        case LOBBIES:
                            LobbiesListener.processMessage((QueueMessage<Lobby>) message); // TODO: Herausfinden, wie man diesen Cast checken kann

                    }
                }

                //noinspection BusyWait
                Thread.sleep(500);
            } catch (RemoteException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
