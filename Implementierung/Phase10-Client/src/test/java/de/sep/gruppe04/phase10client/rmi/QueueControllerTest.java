package de.sep.gruppe04.phase10client.rmi;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.listeners.GameRoomListener;
import de.sep.gruppe04.phase10client.listeners.LobbiesListener;
import de.sep.gruppe04.phase10client.listeners.LobbyListener;
import de.sep.gruppe04.phase10shared.interfaces.IQueue;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.rmi.RemoteException;

import static de.sep.gruppe04.phase10shared.objects.queue.LobbiesListenerType.LOBBY_CLOSED;
import static de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType.HOST_LEFT;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBIES;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBY;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class QueueControllerTest {

    private static QueueController testController;

    @Mock
    private static IQueue mockQueue;
    private static App mockApp;
    private static volatile QueueMessageType mockType;
    private static LobbiesListener mockLobbies;
    private static LobbyListener mockLobby;
    private static GameRoomListener mockRoom;

    @BeforeAll
    public static void setup() {
        //when(mockApp.getCurrentUser()).thenReturn("testUser");

        testController = new QueueController();
        testController.create();
    }


    @Test
    void create() {
    }

    @Test
    void updateQueueType() {
        testController.updateQueueType(mockType);
        //verify(mocktype)
    }

    @Test
    void destroy() {
        try {
            testController.destroy();
            verify(mockQueue).destroy("testUser");
        } catch (RemoteException e) {
            fail("failed to destroy");
        }
    }

    @Test
    void run() {
        QueueMessage<LobbyMessage> testMessageHL = new QueueMessage<>(LOBBY, HOST_LEFT, null);
        QueueMessage<String> testMessageC = new QueueMessage<>(LOBBIES, LOBBY_CLOSED, "testHost");
        QueueMessage<?>[] messages = new QueueMessage[2];
        messages[0] = testMessageHL;
        messages[1] = testMessageC;

        try {
            when(mockQueue.listen("testUser")).thenReturn(messages);
            testController.create();
            verify(mockLobby).processMessage(testMessageHL);
            verify(mockLobbies).processMessage(testMessageC);
            //verify(mockQueue).processMessage(...);
        } catch (RemoteException e) {
            fail("failed to create");
        }
    }
}