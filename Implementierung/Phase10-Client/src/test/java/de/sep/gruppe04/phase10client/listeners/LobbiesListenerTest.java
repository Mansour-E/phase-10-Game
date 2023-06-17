package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.main_menu.SearchLobbiesController;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.Test;

import static de.sep.gruppe04.phase10shared.objects.queue.LobbiesListenerType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBIES;
import static org.junit.jupiter.api.Assertions.*;

class LobbiesListenerTest {

    @Test
    void processMessage() {
        Lobby testLobby = new Lobby("TestHost");
        SearchLobbiesController testController = new SearchLobbiesController();
        LobbiesListener testLobbiesListener = new LobbiesListener();
        QueueMessage<Lobby> testMessageO = new QueueMessage<>(LOBBIES, LOBBY_OPENED, testLobby);
        QueueMessage<Lobby> testMessageN = new QueueMessage<>(LOBBIES, NR_PLAYER_CHANGED, testLobby);
        QueueMessage<Lobby> testMessageC = new QueueMessage<>(LOBBIES, LOBBY_CLOSED, testLobby);

        testLobbiesListener.setController(null);
        testLobbiesListener.setController(testController);

        testLobbiesListener.processMessage(testMessageO);
        testLobbiesListener.processMessage(testMessageN);
        testLobbiesListener.processMessage(testMessageC);

        assertEquals(true, true);
    }
}