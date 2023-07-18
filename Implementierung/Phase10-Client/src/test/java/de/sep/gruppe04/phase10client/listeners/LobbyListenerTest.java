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
    private static LobbyMessage testLobbyMessage;
    private static Message testMessage;

    @BeforeAll
    public static void setup() {
        testController = mock(LobbyController.class);

        testLobbyMessage = new LobbyMessage("TestHost", "TestUser", false, false);
        testMessage = new Message("testHost", "testText", "testDate", "testSender");

        LobbyListener.setController(testController);
    }

    @Test
    void processMessagePJ() {
        // Given
        QueueMessage<LobbyMessage> testMessagePJ = new QueueMessage<>(LOBBY, PLAYER_JOINED, testLobbyMessage);

        // When
        LobbyListener.processMessage(testMessagePJ);

        // Then
        verify(testController).playerAdded(testMessagePJ.data());
    }

    @Test
    void processMessagePL() {
        // Given
        QueueMessage<LobbyMessage> testMessagePL = new QueueMessage<>(LOBBY, PLAYER_LEFT, testLobbyMessage);

        // When
        LobbyListener.processMessage(testMessagePL);

        // Then
        verify(testController).playerRemoved(testMessagePL.data());
    }

    @Test
    void processMessageHL() {
        // Given
        QueueMessage<String> testMessageHL = new QueueMessage<>(LOBBY, HOST_LEFT, "host");

        // When
        LobbyListener.processMessage(testMessageHL);

        // Then
        verify(testController).hostLeft("host");
    }

    @Test
    void processMessageMS() {
        // Given
        QueueMessage<Message> testMessageMS = new QueueMessage<>(LOBBY, MESSAGE_SENT, testMessage);

        // When
        LobbyListener.processMessage(testMessageMS);

        // Then
        verify(testController).messageReceived(testMessageMS.data());
    }

    @Test
    void processMessageGS() {
        // Given
        QueueMessage<String> testMessageGS = new QueueMessage<>(LOBBY, GAME_STARTED, "host");

        // When
        LobbyListener.processMessage(testMessageGS);

        // Then
        verify(testController).gameStarted(testMessageGS.data());
    }


    @Test
    void noController() {
        // Given
        LobbyListener.setController(null);
        QueueMessage<String> testMessageHL = new QueueMessage<>(LOBBY, HOST_LEFT, "host");

        // When
        LobbyListener.processMessage(testMessageHL);

        // Then
        verify(testController, times(1)).hostLeft("host");
    }
}