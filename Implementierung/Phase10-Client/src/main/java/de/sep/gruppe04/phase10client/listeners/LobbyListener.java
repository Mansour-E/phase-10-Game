package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.lobby.LobbyController;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LobbyListener {
    private static final Logger logger = Logger.getLogger("LobbyListener");

    private static LobbyController controller;

    /**
     * Bestimmt, welche Funktion anhand des Typs ausgeführt werden muss
     *
     * @param message Nachricht, welche bearbeitet werden soll
     */
    public static void processMessage(QueueMessage<?> message) {
        if (controller != null) {
            logger.log(Level.INFO, "Neue Nachricht vom Typ \"{0}\" wird verarbeitet", message.subType());

            switch ((LobbyListenerType) message.subType()) {
                case PLAYER_JOINED -> controller.playerAdded((LobbyMessage) message.data());
                case PLAYER_LEFT -> controller.playerRemoved((LobbyMessage) message.data());
                case HOST_LEFT -> controller.hostLeft((String) message.data());
                case MESSAGE_SENT -> controller.messageReceived((Message) message.data());
                case GAME_STARTED -> controller.gameStarted((String) message.data());
            }
        }
    }

    /**
     * Setzt die Controller-Klasse für den Listener
     *
     * @param controller Referenz der Controller-Klasse
     */
    public static void setController(LobbyController controller) {
        LobbyListener.controller = controller;
    }
}
