package de.sep.gruppe04.phase10client.rmi;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.LobbiesListener;
import de.sep.gruppe04.phase10client.listeners.LobbyListener;
import de.sep.gruppe04.phase10shared.interfaces.IQueue;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.*;
import org.mockito.Mock;
import org.mockito.MockedStatic;

import java.rmi.RemoteException;

import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBY;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

class QueueControllerTest {
    @Mock
    private static IQueue mockQueue;
    private static MockedStatic<LobbiesListener> mockLobbies;
    private static MockedStatic<LobbyListener> mockLobby;
    private static MockedStatic<RMIConnection> mockConnection;

    @BeforeAll
    public static void setup() {
        mockQueue = mock(IQueue.class);

        mockLobby = mockStatic(LobbyListener.class);
        mockLobbies = mockStatic(LobbiesListener.class);

        try {
            when(mockQueue.listen("TestUser")).thenReturn(new QueueMessage[0]);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }

        App.setCurrentUser("TestUser");
    }

    @AfterAll
    public static void teardown() {
        mockLobby.close();
        mockLobbies.close();
    }

    @BeforeEach
    public void setupEach() {
        mockQueue = mock(IQueue.class);

        mockConnection = mockStatic(RMIConnection.class);

        mockConnection.when(RMIConnection::connectToQueue).thenReturn(mockQueue);
    }

    @AfterEach
    public void teardownEach() {
        QueueController.destroy();
        reset(mockQueue);

        mockConnection.close();
    }

    @Test
    void create() {
        // When
        QueueController.create();

        // Then
        try {
            verify(mockQueue, times(1)).create("TestUser");
        } catch (RemoteException e) {
            fail();
        }
    }

    @Test
    void updateQueueType() {
        // Given
        QueueController.create();

        // When
        QueueController.updateQueueType(LOBBY);

        // Then
        assertEquals(LOBBY, QueueController.getCurrentType());
    }

    @Test
    void destroy() {
        // Given
        QueueController.create();

        try {
            // When
            QueueController.destroy();

            // Then
            verify(mockQueue).destroy("TestUser");
        } catch (RemoteException e) {
            fail("failed to destroy");
        }
    }
}