package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.main_menu.SearchLobbiesController;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.queue.LobbiesListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;

public class LobbiesListener {
    private static volatile SearchLobbiesController controller;

    /**
     * Bestimmt, welche Funktion anhand des Typs ausgeführt werden muss
     * @param message Nachricht, welche bearbeitet werden soll
     */
    public static void processMessage(QueueMessage<?> message) {
        if (controller != null) {
            switch ((LobbiesListenerType) message.subType()) {
                case LOBBY_OPENED -> controller.lobbyOpened((Lobby) message.data());
                case NR_PLAYER_CHANGED -> controller.nrUserInLobbyChanged((Lobby) message.data());
                case LOBBY_CLOSED -> controller.lobbyClosed((Lobby) message.data());
            }
        }
    }

    public static void setController(SearchLobbiesController controller) {
        LobbiesListener.controller = controller;
    }
}
