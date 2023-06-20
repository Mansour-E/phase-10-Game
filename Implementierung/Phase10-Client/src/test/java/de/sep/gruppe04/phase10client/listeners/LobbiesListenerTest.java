package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.main_menu.SearchLobbiesController;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static de.sep.gruppe04.phase10shared.objects.queue.LobbiesListenerType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBIES;
import static org.mockito.Mockito.*;

class LobbiesListenerTest {

    private static LobbiesListener testLobbiesListener;
    private static Lobby testLobby;

    static SearchLobbiesController testController;

    @BeforeAll
    public static void setup() {
        testLobbiesListener = new LobbiesListener();
        testLobby = new Lobby("TestHost");
        testController = mock(SearchLobbiesController.class);
        testLobbiesListener.setController(testController);
    }

    @Test
    void processMessageO() {
        QueueMessage<Lobby> testMessageO = new QueueMessage<>(LOBBIES, LOBBY_OPENED, testLobby);
        testLobbiesListener.processMessage(testMessageO);
        verify(testController).lobbyOpened(testLobby);

    }

    @Test
    void processMessageN() {
        QueueMessage<Lobby> testMessageN = new QueueMessage<>(LOBBIES, NR_PLAYER_CHANGED, testLobby);
        testLobbiesListener.processMessage(testMessageN);
        verify(testController).nrUserInLobbyChanged(testLobby);
    }

    @Test
    void processMessageC() {
        QueueMessage<String> testMessageC = new QueueMessage<>(LOBBIES, LOBBY_CLOSED, "testHost");
        testLobbiesListener.processMessage(testMessageC);
        verify(testController).lobbyClosed("testHost");
    }

    @Test
    void noController() {
        testLobbiesListener.setController(null);
        QueueMessage<String> testMessageC = new QueueMessage<>(LOBBIES, LOBBY_CLOSED, "testHost");
        testLobbiesListener.processMessage(testMessageC);
        verify(testController, times(1)).lobbyClosed("testHost");
    }

}