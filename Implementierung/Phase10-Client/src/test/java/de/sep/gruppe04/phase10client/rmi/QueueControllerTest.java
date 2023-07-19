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
    }

    @AfterEach
    public void teardownEach() {
        reset(mockQueue);

        mockConnection.close();
    }

    @Test
    void create() {
        // Given
        mockConnection.when(RMIConnection::connectToQueue).thenReturn(mockQueue);

        // When
        QueueController.create();

        // Then
        try {
            verify(mockQueue, times(1)).create("TestUser");
        } catch (RemoteException e) {
            fail();
        }

        QueueController.destroy();
    }

    @Test
    void createNoQueueStub() {
        // Given
        mockConnection.when(RMIConnection::connectToQueue).thenReturn(null);

        // When
        QueueController.create();

        // Then
        try {
            verify(mockQueue, times(0)).create("TestUser");
        } catch (RemoteException e) {
            fail();
        }
    }

    @Test
    void createConnectionError() {
        // Given
        mockConnection.when(RMIConnection::connectToQueue).thenReturn(mockQueue);

        try {
            doThrow(new RemoteException("Test")).when(mockQueue).create(anyString());
        } catch (RemoteException ignored) {

        }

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
        mockConnection.when(RMIConnection::connectToQueue).thenReturn(mockQueue);

        QueueController.create();

        // When
        QueueController.updateQueueType(LOBBY);

        // Then
        assertEquals(LOBBY, QueueController.getCurrentType());

        QueueController.destroy();
    }

    @Test
    void destroy() {
        // Given
        mockConnection.when(RMIConnection::connectToQueue).thenReturn(mockQueue);

        QueueController.create();

        try {
            // When
            QueueController.destroy();

            // Then
            verify(mockQueue).destroy("TestUser");
        } catch (RemoteException e) {
            fail();
        }
    }

    @Test
    void destroyConnectionError() {
        // Given
        mockConnection.when(RMIConnection::connectToQueue).thenReturn(mockQueue);

        try {
            doThrow(new RemoteException("Test")).when(mockQueue).destroy(anyString());
        } catch (RemoteException ignored) {

        }

        QueueController.create();

        try {
            // When
            QueueController.destroy();

            // Then
            verify(mockQueue).destroy("TestUser");
        } catch (RemoteException e) {
            fail();
        }
    }
}