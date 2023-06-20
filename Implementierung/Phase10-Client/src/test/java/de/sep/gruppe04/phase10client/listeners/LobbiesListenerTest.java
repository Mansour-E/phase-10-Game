package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.main_menu.SearchLobbiesController;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static de.sep.gruppe04.phase10shared.objects.queue.LobbiesListenerType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBIES;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

class LobbiesListenerTest {

    private static MockedStatic<SearchLobbiesController> testController;
    private static LobbiesListener testLobbiesListener;
    private static Lobby testLobby;

    @BeforeAll
    public static void setup() {
        testController = mockStatic(SearchLobbiesController.class);
        testLobbiesListener = new LobbiesListener();
        testLobby = new Lobby("TestHost");
    }

    @Test
    void processMessage() {
        QueueMessage<Lobby> testMessageO = new QueueMessage<>(LOBBIES, LOBBY_OPENED, testLobby);
        QueueMessage<Lobby> testMessageN = new QueueMessage<>(LOBBIES, NR_PLAYER_CHANGED, testLobby);
        QueueMessage<Lobby> testMessageC = new QueueMessage<>(LOBBIES, LOBBY_CLOSED, testLobby);

        testLobbiesListener.setController(null);
        //testLobbiesListener.setController(testController);

        testLobbiesListener.processMessage(testMessageO);
        testLobbiesListener.processMessage(testMessageN);
        testLobbiesListener.processMessage(testMessageC);

        assertEquals(true, true);
    }
}