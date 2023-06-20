package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.lobby.LobbyController;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBY;
import static org.mockito.Mockito.*;

class LobbyListenerTest {

    private static LobbyController testController;
    private static LobbyListener testLobbyListener;
    private static LobbyMessage testLobbyMessage;
    private static Message testMessage;

    @BeforeAll
    public static void setup() {
        testController = mock(LobbyController.class);
        testLobbyListener = new LobbyListener();
        testLobbyMessage = new LobbyMessage("TestHost", "TestUser", false, false);
        testMessage = new Message("testHost", "testText", "testDate", "testSender");
        testLobbyListener.setController(testController);
    }

    @Test
    void processMessagePJ() {
        QueueMessage<LobbyMessage> testMessagePJ = new QueueMessage<>(LOBBY, PLAYER_JOINED, testLobbyMessage);

        testLobbyListener.processMessage(testMessagePJ);
        verify(testController).playerAdded(testMessagePJ.data());
    }

    @Test
    void processMessagePL() {
        QueueMessage<LobbyMessage> testMessagePL = new QueueMessage<>(LOBBY, PLAYER_LEFT, testLobbyMessage);
        testLobbyListener.processMessage(testMessagePL);
        verify(testController).playerRemoved(testMessagePL.data());
    }

    @Test
    void processMessageHL() {
        QueueMessage<LobbyMessage> testMessageHL = new QueueMessage<>(LOBBY, HOST_LEFT, null);
        testLobbyListener.processMessage(testMessageHL);
        verify(testController).hostLeft();
    }
    @Test
    void processMessageMS() {
        QueueMessage<Message> testMessageMS = new QueueMessage<>(LOBBY, MESSAGE_SENT, testMessage);
        testLobbyListener.processMessage(testMessageMS);
        verify(testController).messageReceived(testMessageMS.data());
    }

    @Test
    void noController() {
        testLobbyListener.setController(null);
        QueueMessage<LobbyMessage> testMessageHL = new QueueMessage<>(LOBBY, HOST_LEFT, null);
        testLobbyListener.processMessage(testMessageHL);
        verify(testController, times(1)).hostLeft();
    }

}