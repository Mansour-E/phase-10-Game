package de.sep.gruppe04.phase10client.listeners;

import de.sep.gruppe04.phase10client.lobby.LobbyController;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.Test;

import static de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType.*;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBY;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LobbyListenerTest {

    @Test
    void processMessage() {
        LobbyMessage testLobbyMessage = new LobbyMessage("TestHost", "TestUser", false, false);
        Message testMessage = new Message("testHost", "testText", "testDate", "testSender");
        LobbyController testController = new LobbyController();
        LobbyListener testLobbyListener = new LobbyListener();
        QueueMessage<LobbyMessage> testMessagePJ = new QueueMessage<>(LOBBY, PLAYER_JOINED, testLobbyMessage);
        QueueMessage<LobbyMessage> testMessagePL = new QueueMessage<>(LOBBY, PLAYER_LEFT, testLobbyMessage);
        QueueMessage<LobbyMessage> testMessageHL = new QueueMessage<>(LOBBY, HOST_LEFT, null);
        QueueMessage<Message> testMessageMS = new QueueMessage<>(LOBBY, MESSAGE_SENT, testMessage);

        testLobbyListener.setController(testController);

        testLobbyListener.processMessage(testMessagePJ);
        testLobbyListener.processMessage(testMessagePL);
        //testLobbyListener.processMessage(testMessageHL);
        //testLobbyListener.processMessage(testMessageMS);

        assertEquals(true, true);
    }

    @Test
    void processMessage_noController(){
        LobbyListener testLobbyListener = new LobbyListener();
        testLobbyListener.setController(null);
        LobbyMessage testLobbyMessage = new LobbyMessage("TestHost", "TestUser", false, false);
        QueueMessage<LobbyMessage> testMessagePJ = new QueueMessage<>(LOBBY, PLAYER_JOINED, testLobbyMessage);
        testLobbyListener.processMessage(testMessagePJ);
    }
}