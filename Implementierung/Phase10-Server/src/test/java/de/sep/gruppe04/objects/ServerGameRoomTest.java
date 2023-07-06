package de.sep.gruppe04.objects;

import de.sep.gruppe04.implementations.Queue;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Turn;
import de.sep.gruppe04.phase10shared.objects.queue.GameRoomMessage;
import de.sep.gruppe04.phase10shared.objects.queue.LobbyListenerType;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import de.sep.gruppe04.utils.Logger;
import de.sep.gruppe04.utils.PhaseValidator;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.times;

public class ServerGameRoomTest {
    // TODO: QueueMessages überprüfen

    private static MockedStatic<Logger> loggerMockedStatic;
    private static MockedStatic<PhaseValidator> phaseValidatorMockedStatic;
    private static MockedStatic<Queue> queueMockedStatic;

    @BeforeAll
    public static void setup() {
        loggerMockedStatic = mockStatic(Logger.class);
    }

    @BeforeEach
    public void setupEach() {
        phaseValidatorMockedStatic = mockStatic(PhaseValidator.class);
        queueMockedStatic = mockStatic(Queue.class);
    }

    @AfterAll
    public static void teardown() {
        loggerMockedStatic.close();
    }

    @AfterEach
    public void teardownEach() {
        phaseValidatorMockedStatic.close();
        queueMockedStatic.close();
    }

    @Test
    void drawCardValidFromDrawPile() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> drawResult = gameRoom.drawCard("user", false);

        // Then
        assertTrue(drawResult.isSuccess());
        assertEquals(11, player.getHand().size());
    }

    @Test
    void drawCardValidFromDiscardPile() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> drawResult = gameRoom.drawCard("user", true);

        // Then
        assertTrue(drawResult.isSuccess());
        assertEquals(11, player.getHand().size());
    }

    @Test
    void drawCardNoUser() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> drawResult = gameRoom.drawCard("otherUser", true);

        // Then
        assertFalse(drawResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", drawResult.getError());
    }

    @Test
    void drawCardNotCorrectTurn() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> drawResult = gameRoom.drawCard("user", true);

        // Then
        assertFalse(drawResult.isSuccess());
        assertEquals("Ziehen ist nur am Anfang des eigenen Zugs möglich", drawResult.getError());
        assertEquals(10, player.getHand().size());
    }

    @Test
    void discardCardValid() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> discardResult = gameRoom.discardCard("user", player.getHand().get(0), "");

        // Then
        assertTrue(discardResult.isSuccess());
        assertEquals(9, player.getHand().size());
    }

    @Test
    void discardCardNoUser() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> discardResult = gameRoom.discardCard("otherUser", new Card(CardType.SKIP, null, null), "");

        // Then
        assertFalse(discardResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", discardResult.getError());
    }

    @Test
    void discardCardNotCorrectTurn() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> discardResult = gameRoom.discardCard("user", player.getHand().get(0), "");

        // Then
        assertFalse(discardResult.isSuccess());
        assertEquals("Karte ablegen ist nur im eigenen Zug nach dem Ziehen möglich", discardResult.getError());
        assertEquals(10, player.getHand().size());
    }

    @Test
    void dockCardValid() {
        // Given
        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.JOKER, null, null));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));

        List<Card> phase = new ArrayList<>();
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);
        Player otherPlayer = new Player("otherUser", false);
        otherPlayer.updateOwnTurn(Turn.WAIT_FOR_TURN);

        List<Player> players = new ArrayList<>();
        players.add(player);
        players.add(otherPlayer);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        player.updateHand(hand);
        player.updatePhase(phase);
        otherPlayer.updatePhase(phase);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser");

        // Then
        assertTrue(dockResult.isSuccess());
        assertEquals(1, player.getHand().size());
        assertEquals(7, otherPlayer.getPhase().size());
    }

    @Test
    void dockCardValidRoundOver() {
        // Given
        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.JOKER, null, null));

        List<Card> phase = new ArrayList<>();
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);
        Player otherPlayer = new Player("otherUser", false);
        otherPlayer.updateOwnTurn(Turn.WAIT_FOR_TURN);

        List<Player> players = new ArrayList<>();
        players.add(player);
        players.add(otherPlayer);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        player.updateHand(hand);
        player.updatePhase(phase);
        otherPlayer.updatePhase(phase);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser");

        // Then
        assertTrue(dockResult.isSuccess());
        assertEquals(10, player.getHand().size());
        assertEquals(0, player.getPhase().size());
        assertEquals(0, otherPlayer.getPhase().size());
    }

    @Test
    void dockCardInvalidCard() {
        // Given
        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TEN));

        List<Card> phase = new ArrayList<>();
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);
        Player otherPlayer = new Player("otherUser", false);
        otherPlayer.updateOwnTurn(Turn.WAIT_FOR_TURN);

        List<Player> players = new ArrayList<>();
        players.add(player);
        players.add(otherPlayer);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        player.updateHand(hand);
        player.updatePhase(phase);
        otherPlayer.updatePhase(phase);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Diese Karte kann nicht an diese Phase angedockt werden", dockResult.getError());
        assertEquals(2, player.getHand().size());
        assertEquals(6, player.getPhase().size());
        assertEquals(6, otherPlayer.getPhase().size());
    }

    @Test
    void dockCardNoOtherPhase() {
        // Given
        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.JOKER, null, null));

        List<Card> phase = new ArrayList<>();
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);
        Player otherPlayer = new Player("otherUser", false);
        otherPlayer.updateOwnTurn(Turn.WAIT_FOR_TURN);

        List<Player> players = new ArrayList<>();
        players.add(player);
        players.add(otherPlayer);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        player.updateHand(hand);
        player.updatePhase(phase);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Das Andocken ist nur möglich, wenn der Spieler, an den angedockt werden soll, auch eine Phase ausgespielt hat", dockResult.getError());
        assertEquals(1, player.getHand().size());
        assertEquals(0, otherPlayer.getPhase().size());
    }

    @Test
    void dockCardNoOtherPlayer() {
        // Given
        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.JOKER, null, null));

        List<Card> phase = new ArrayList<>();
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        player.updateHand(hand);
        player.updatePhase(phase);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", dockResult.getError());
        assertEquals(1, player.getHand().size());
    }

    @Test
    void dockCardNoOwnPhase() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Andocken ist nur im eigenen Zug nach dem Ziehen möglich, während man selbst eine Phase ausgespielt hat", dockResult.getError());
    }

    @Test
    void dockCardNotCorrectTurn() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Andocken ist nur im eigenen Zug nach dem Ziehen möglich, während man selbst eine Phase ausgespielt hat", dockResult.getError());
    }

    @Test
    void dockCardNoUser() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> dockResult = gameRoom.dockCard("otherUser", player.getHand().get(0), "otherUser");

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", dockResult.getError());
    }

    @Test
    void playPhaseValid() {
        // Given
        phaseValidatorMockedStatic.when(() -> PhaseValidator.validatePhase(any(), any())).thenReturn(true);

        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));

        List<Card> phase = hand.subList(0, 6);

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        player.updateHand(hand);

        // When
        Result<Integer> phaseResult = gameRoom.playPhase("user", phase);

        // Then
        assertTrue(phaseResult.isSuccess());
        assertEquals(1, player.getHand().size());
        assertEquals(6, player.getPhase().size());
    }

    @Test
    void playPhaseValidRoundOver() {
        // Given
        phaseValidatorMockedStatic.when(() -> PhaseValidator.validatePhase(any(), any())).thenReturn(true);

        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        List<Card> phase = hand.subList(0, 6);

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        player.updateHand(hand);

        // When
        Result<Integer> phaseResult = gameRoom.playPhase("user", phase);

        // Then
        assertTrue(phaseResult.isSuccess());
        assertEquals(10, player.getHand().size());
        assertEquals(0, player.getPhase().size());
    }

    @Test
    void playPhaseInvalid() {
        // Given
        phaseValidatorMockedStatic.when(() -> PhaseValidator.validatePhase(any(), any())).thenReturn(false);

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> phaseResult = gameRoom.playPhase("user", new ArrayList<>());

        // Then
        assertFalse(phaseResult.isSuccess());
        assertEquals("Die Phase war nicht valide", phaseResult.getError());
        assertEquals(0, player.getPhase().size());
    }

    @Test
    void playPhaseAlreadyPhasePlayed() {
        //Given
        List<Card> phase = new ArrayList<>();
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        phase.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        player.updatePhase(phase);

        // When
        Result<Integer> phaseResult = gameRoom.playPhase("user", new ArrayList<>());

        // Then
        assertFalse(phaseResult.isSuccess());
        assertEquals("Phase ausspielen nur im eigenen Zug möglich, wenn man noch keine Phase ausgespielt hat", phaseResult.getError());
        assertEquals(6, player.getPhase().size());
    }

    @Test
    void playPhaseNotCorrectTurn() {
        //Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> phaseResult = gameRoom.playPhase("user", new ArrayList<>());

        // Then
        assertFalse(phaseResult.isSuccess());
        assertEquals("Phase ausspielen nur im eigenen Zug möglich, wenn man noch keine Phase ausgespielt hat", phaseResult.getError());
        assertEquals(0, player.getPhase().size());
    }

    @Test
    void playPhaseNoUser() {
        //Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        Result<Integer> phaseResult = gameRoom.playPhase("otherUser", new ArrayList<>());

        // Then
        assertFalse(phaseResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", phaseResult.getError());
        assertEquals(0, player.getPhase().size());
    }

    @Test
    void playerLeft() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        gameRoom.playerLeft("user");

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(1));
    }

    @Test
    void playerLeftNotInLobby() {
        // Given
        Player player = new Player("user", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        List<Player> players = new ArrayList<>();
        players.add(player);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        gameRoom.playerLeft("otherUser");

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(0));
    }

    @Test
    void firstPlayerLeftWhenOtherPlayersTurn() {
        // Given
        Player player = new Player("user", false);
        Player otherPlayer = new Player("otherUser", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);
        otherPlayer.updateOwnTurn(Turn.WAIT_FOR_TURN);

        List<Player> players = new ArrayList<>();
        players.add(player);
        players.add(otherPlayer);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        gameRoom.discardCard("user", player.getHand().get(0), "");

        // When
        gameRoom.playerLeft("user");

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(3));
    }

    @Test
    void laterPlayerLeft() {
        // Given
        Player player = new Player("user", false);
        Player otherPlayer = new Player("otherUser", false);
        player.updateOwnTurn(Turn.AFTER_DRAW);
        otherPlayer.updateOwnTurn(Turn.WAIT_FOR_TURN);

        List<Player> players = new ArrayList<>();
        players.add(player);
        players.add(otherPlayer);

        ServerGameRoom gameRoom = new ServerGameRoom("host", players);

        // When
        gameRoom.playerLeft("otherUser");

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(1));
    }
}
