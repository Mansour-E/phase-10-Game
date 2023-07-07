package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.game_room.GameRoomController;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;

import java.util.logging.Level;
import java.util.logging.Logger;

public class GameRoomListener {
    private static final Logger logger = Logger.getLogger("GameRoomListener");

    private static GameRoomController controller;

    /**
     * Bestimmt, welche Funktion anhand des Typs ausgeführt werden muss
     *
     * @param message Nachricht, welche bearbeitet werden soll
     */
    public static void processMessage(QueueMessage<?> message) {
        if (controller != null) {
            logger.log(Level.INFO, "Neue Nachricht vom Typ \"{0}\" wird verarbeitet", message.subType());

            switch ((GameRoomListenerType) message.subType()) {
                case GAME_STATE_CHANGED -> controller.stateChanged((GameState) message.data());
                case PLAYER_LEFT -> controller.playerLeft((GameRoomMessage) message.data());
                case GAME_OVER -> controller.gameOver((GameRoomMessage) message.data());
                case MESSAGE_SENT -> controller.messageReceived((Message) message.data());
            }
        }
    }

    /**
     * Setzt die Controller-Klasse für den Listener
     *
     * @param controller Referenz der Controller-Klasse
     */
    public static void setController(GameRoomController controller) {
        GameRoomListener.controller = controller;
    }
}
