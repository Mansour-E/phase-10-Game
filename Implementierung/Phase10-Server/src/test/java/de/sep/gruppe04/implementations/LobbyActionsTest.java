package de.sep.gruppe04.implementations;

import de.sep.gruppe04.Server;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import de.sep.gruppe04.utils.Logger;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LobbyActionsTest {
    private static LobbyActions lobbyActions;

    private static MockedStatic<Server> serverMockedStatic;
    private static MockedStatic<Queue> queueMockedStatic;
    private static MockedStatic<Logger> loggerMockedStatic;

    @BeforeAll
    public static void setup() {
        lobbyActions = new LobbyActions();

        serverMockedStatic = mockStatic(Server.class);
        loggerMockedStatic = mockStatic(Logger.class);
    }

    @AfterAll
    public static void teardown() {
        serverMockedStatic.close();
        loggerMockedStatic.close();
    }

    @BeforeEach
    public void setupEach() {
        queueMockedStatic = mockStatic(Queue.class);
    }

    @AfterEach
    public void teardownEach() {
        queueMockedStatic.close();
    }

    @Test
    void addBotToValidLobby() {
        // Valider Host einer Lobby -> Result.isSuccess() == true

        // Given
        Lobby lobby = new Lobby("userLobby");
        serverMockedStatic.when(() -> Server.addPlayer(eq("userLobby"), any(LobbyPlayer.class))).thenReturn(new Result<>(0));
        serverMockedStatic.when(() -> Server.getLobby("userLobby")).thenReturn(lobby);

        // When
        Result<Integer> lobbyResult = lobbyActions.addBot(true, "userLobby");

        //Then
        assertTrue(lobbyResult.isSuccess());
        assertEquals(0, lobbyResult.getValue());
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(2));
    }

    @Test
    void addBotToInvalidLobby() {
        // Invalider Host einer Lobby -> Result.isSuccess() == false

        // Given
        serverMockedStatic.when(() -> Server.addPlayer(eq("noUserLobby"), any(LobbyPlayer.class))).thenReturn(new Result<>("Lobby konnte nicht gefunden werden"));

        // When
        Result<Integer> lobbyResult = lobbyActions.addBot(true, "noUserLobby");

        //Then
        assertFalse(lobbyResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", lobbyResult.getError());
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(0));
    }

    @Test
    void kick() {
        // Nutzer wird aus Lobby geworfen -> Result.isSuccess() == true

        // Given
        serverMockedStatic.when(() -> Server.removePlayer("userLobby", "playerName")).thenReturn(new Result<>(0));

        //When
        Result<Integer> kickResult = lobbyActions.kick("playerName", false, false, "userLobby");

        // Then
        assertTrue(kickResult.isSuccess());
        assertEquals(0, kickResult.getValue());
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(2));
    }

    @Test
    void kickNoLobby() {
        // Nutzer wird aus nicht existenter Lobby geworfen -> Result.isSuccess() == false

        // Given
        serverMockedStatic.when(() -> Server.removePlayer("userLobby", "playerName")).thenReturn(new Result<>("Lobby konnte nicht gefunden werden"));

        //When
        Result<Integer> kickResult = lobbyActions.kick("playerName", false, false, "userLobby");

        // Then
        assertFalse(kickResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", kickResult.getError());
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(0));
    }

    @Test
    void startGameWithEnoughPlayers() {
        // Genug Spieler sind in der Lobby -> Result.isSuccess() == true

        // Given
        Lobby lobby = new Lobby("host");
        lobby.addPlayer("user", false, false);
        serverMockedStatic.when(() -> Server.getLobby("host")).thenReturn(lobby);

        // When
        Result<Integer> startResult = lobbyActions.startGame("host");

        // Then
        assertTrue(startResult.isSuccess());
        queueMockedStatic.verify(() -> Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.GAME_STARTED, "host")), times(1));
    }

    @Test
    void startGameWithoutLobby() {
        // Lobby ist nicht vorhanden -> Result.isSuccess() == false

        // Given
        serverMockedStatic.when(() -> Server.getLobby("host")).thenReturn(null);

        // When
        Result<Integer> startResult = lobbyActions.startGame("host");

        // Then
        assertFalse(startResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", startResult.getError());
        queueMockedStatic.verify(() -> Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.GAME_STARTED, "host")), times(0));
    }

    @Test
    void startGameWithoutEnoughPlayers() {
        // Nicht genug Spieler in der Lobby -> Result.isSuccess() == false

        // Given
        Lobby lobby = new Lobby("host");
        serverMockedStatic.when(() -> Server.getLobby("host")).thenReturn(lobby);

        // When
        Result<Integer> startResult = lobbyActions.startGame("host");

        // Then
        assertFalse(startResult.isSuccess());
        assertEquals("Nicht genug Spieler in der Lobby, um das Spiel zu starten", startResult.getError());
        queueMockedStatic.verify(() -> Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.GAME_STARTED, "host")), times(0));
    }

    @Test
    void startGameWithToManyPlayers() {
        // Zu viele Spieler in der Lobby -> Result.isSuccess() == false

        // Given
        Lobby lobby = new Lobby("host");
        lobby.addPlayer("user1", false, false);
        lobby.addPlayer("user2", false, false);
        lobby.addPlayer("user3", false, false);
        lobby.addPlayer("user4", false, false);
        lobby.addPlayer("user5", false, false);
        lobby.addPlayer("user6", false, false);

        serverMockedStatic.when(() -> Server.getLobby("host")).thenReturn(lobby);

        // When
        Result<Integer> startResult = lobbyActions.startGame("host");

        // Then
        assertFalse(startResult.isSuccess());
        assertEquals("Zu viele Spieler in der Lobby", startResult.getError());
        queueMockedStatic.verify(() -> Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.GAME_STARTED, "host")), times(0));
    }

    @Test
    void leaveHost() {
        // Host verlässt die Lobby -> Result.isSuccess() == true

        // Given
        serverMockedStatic.when(() -> Server.removeLobby("userLobby")).thenReturn(new Result<>(0));

        //When
        Result<Integer> leaveResult = lobbyActions.leave("userLobby", "userLobby", true);

        // Then
        assertTrue(leaveResult.isSuccess());
        assertEquals(0, leaveResult.getValue());
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(2));
    }

    @Test
    void leaveHostNoLobby() {
        // Host verlässt eine nicht existente Lobby -> Result.isSuccess() == false

        // Given
        serverMockedStatic.when(() -> Server.removeLobby("userLobby")).thenReturn(new Result<>("Lobby konnte nicht gefunden werden"));

        //When
        Result<Integer> leaveResult = lobbyActions.leave("userLobby", "userLobby", true);

        // Then
        assertFalse(leaveResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", leaveResult.getError());
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(0));
    }

    @Test
    void leavePlayer() {
        // Nutzer verlässt Lobby -> Result.isSuccess() == true

        // Given
        serverMockedStatic.when(() -> Server.removePlayer("userLobby", "playerName")).thenReturn(new Result<>(0));

        //When
        Result<Integer> leaveResult = lobbyActions.leave("playerName", "userLobby", false);

        // Then
        assertTrue(leaveResult.isSuccess());
        assertEquals(0, leaveResult.getValue());
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(2));
    }

    @Test
    void leavePlayerNoLobby() {
        // Nutzer verlässt nicht existente Lobby -> Result.isSuccess() == false

        // Given
        serverMockedStatic.when(() -> Server.removePlayer("userLobby", "playerName")).thenReturn(new Result<>("Lobby konnte nicht gefunden werden"));

        //When
        Result<Integer> leaveResult = lobbyActions.leave("playerName", "userLobby", false);

        // Then
        assertFalse(leaveResult.isSuccess());
        assertEquals("Lobby konnte nicht gefunden werden", leaveResult.getError());
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(0));
    }

    @Test
    void sendMessage() {
        // Nutzer sendet Nachricht an Lobby -> Queue hat Nachricht erhalten

        // Given
        Message message = new Message("hostname", "I am so good at this game", "12.12.12, 13:37", "username");

        //When
        lobbyActions.sendMessage(message);

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(new QueueMessage<>(QueueMessageType.LOBBY, LobbyListenerType.MESSAGE_SENT, message)), times(1));
    }
}