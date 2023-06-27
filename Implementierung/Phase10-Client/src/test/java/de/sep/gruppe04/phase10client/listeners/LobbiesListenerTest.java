package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.main_menu.SearchLobbiesController;
import de.sep.gruppe04.phase10client.rmi.QueueController;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static de.sep.gruppe04.phase10shared.objects.queue.LobbiesListenerType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBIES;
import static org.mockito.Mockito.*;

class LobbiesListenerTest {
    private static Lobby testLobby;

    static SearchLobbiesController testController;

    @BeforeAll
    public static void setup() {
        testController = mock(SearchLobbiesController.class);

        testLobby = new Lobby("TestHost");

        LobbiesListener.setController(testController);
    }

    @Test
    void processMessageO() {
        // Given
        QueueMessage<Lobby> testMessageO = new QueueMessage<>(LOBBIES, LOBBY_OPENED, testLobby);

        // When
        LobbiesListener.processMessage(testMessageO);

        // Then
        verify(testController).lobbyOpened(testLobby);

    }

    @Test
    void processMessageN() {
        // Given
        QueueMessage<Lobby> testMessageN = new QueueMessage<>(LOBBIES, NR_PLAYER_CHANGED, testLobby);

        // When
        LobbiesListener.processMessage(testMessageN);

        // Then
        verify(testController).nrUserInLobbyChanged(testLobby);
    }

    @Test
    void processMessageC() {
        // Given
        QueueMessage<String> testMessageC = new QueueMessage<>(LOBBIES, LOBBY_CLOSED, "testHost");

        // When
        LobbiesListener.processMessage(testMessageC);

        // Then
        verify(testController).lobbyClosed("testHost");
    }

    @Test
    void noController() {
        // Given
        LobbiesListener.setController(null);
        QueueMessage<String> testMessageC = new QueueMessage<>(LOBBIES, LOBBY_CLOSED, "testHost");

        // When
        LobbiesListener.processMessage(testMessageC);

        // Then
        verify(testController, times(1)).lobbyClosed("testHost");
    }

}