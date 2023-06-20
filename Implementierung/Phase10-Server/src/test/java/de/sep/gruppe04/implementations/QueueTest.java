package de.sep.gruppe04.implementations;

import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static de.sep.gruppe04.implementations.Queue.getQueueData;
import static de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType.PLAYER_JOINED;
import static de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType.LOBBIES;
import static org.junit.jupiter.api.Assertions.*;

class QueueTest {
    private static Queue queue;

    @BeforeAll
    static void setup(){
        queue = new Queue();
    }

    @Test
    void create() {
        // Für einen Nutzer wird eine Queue erstellt

        // Given
        String username = "username";

        // When
        queue.create(username);

        // Then
        assertTrue(getQueueData().containsKey(username));
    }

    @Test
    void listenSuccessful() {
        // 1. gibt aus Queue alle Messages für key user
        // 2. gibt message[0] weil keine neuen messages

        // Given
        String username = "username";
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();
        QueueMessage<?>[] queueMessage = new QueueMessage<?>[]{new QueueMessage<>(LOBBIES, PLAYER_JOINED, 0)};

        // Einfügen von queueObjekten zum Testen
        retrievedQueueData.put(username, queueMessage);

        // When
        QueueMessage<?>[] receivedMessagesFirst =  queue.listen(username);
        QueueMessage<?>[] receivedMessagesSecond = queue.listen(username);

        // Then
        assertEquals(queueMessage, receivedMessagesFirst);
        assertEquals(0, receivedMessagesSecond.length);

    }

    @Test
    void listenNoUser() {
        // Wenn der Nutzer keine Queue hat, erhält er immer ein leeres Nachrichten-Array

        // Given
        HashMap<String, QueueMessage<?>[]> retrievedQueueData = getQueueData();
        QueueMessage<?>[] queueMessage = new QueueMessage<?>[]{new QueueMessage<>(LOBBIES, PLAYER_JOINED, 0)};
        retrievedQueueData.put("username", queueMessage);

        // When
        QueueMessage<?>[] receivedMessages =  queue.listen("noUsername");

        // Then
        assertEquals(0, receivedMessages.length);
    }

    @Test
    void destroy() {

    }

    @Test
    void addMessage() {

    }
}