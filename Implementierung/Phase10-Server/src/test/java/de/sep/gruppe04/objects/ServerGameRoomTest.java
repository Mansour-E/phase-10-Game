package de.sep.gruppe04.objects;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.implementations.Queue;
import de.sep.gruppe04.phase10shared.objects.Phase;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Turn;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.utils.Logger;
import de.sep.gruppe04.utils.PhaseValidator;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static de.sep.gruppe04.objects.AppendType.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class ServerGameRoomTest {
    // TODO: QueueMessages überprüfen

    private static DBPlayerManager dbPlayerManagerMocked;
    private static MockedStatic<Logger> loggerMockedStatic;
    private static MockedStatic<PhaseValidator> phaseValidatorMockedStatic;
    private static MockedStatic<Queue> queueMockedStatic;

    @BeforeAll
    public static void setup() {
        dbPlayerManagerMocked = mock(DBPlayerManager.class);
        loggerMockedStatic = mockStatic(Logger.class);
    }

    @AfterAll
    public static void teardown() {
        loggerMockedStatic.close();
    }

    private static List<List<Card>> createPhase() {
        List<Card> phasePart1 = new ArrayList<>();
        List<Card> phasePart2 = new ArrayList<>();
        phasePart1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        phasePart1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        phasePart1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        phasePart2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        phasePart2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        phasePart2.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        return List.of(phasePart1, phasePart2);
    }

    private static List<Card> createPhaseHand(boolean withOther) {
        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.FIVE));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        if (withOther) {
            hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));
        }

        return hand;
    }

    private static Player createPlayer(String username) {
        Player player = new HumanPlayer(username);
        player.updateOwnTurn(Turn.WAIT_FOR_TURN);

        return player;
    }

    private static ServerGameRoom createGameRoom(Player... player) {
        List<Player> players = new ArrayList<>(Arrays.asList(player));

        ServerGameRoom gameRoom = new ServerGameRoom("host", players, dbPlayerManagerMocked);

        for (int i = 0; i < players.size(); i++) {
            gameRoom.readyUp();
        }

        return gameRoom;
    }

    private static void checkDock(Player player, Player otherPlayer, int hand, int phase1part1, int phase1part2, int phase2part1, int phase2part2) {
        assertEquals(phase2part1, player.getPhase().get(0).size());
        assertEquals(phase2part2, player.getPhase().get(1).size());
        assertEquals(hand, otherPlayer.getHand().size());
        assertEquals(phase1part1, otherPlayer.getPhase().get(0).size());
        assertEquals(phase1part2, otherPlayer.getPhase().get(1).size());
    }

    @BeforeEach
    public void setupEach() {
        phaseValidatorMockedStatic = mockStatic(PhaseValidator.class);
        queueMockedStatic = mockStatic(Queue.class);
    }

    @AfterEach
    public void teardownEach() {
        phaseValidatorMockedStatic.close();
        queueMockedStatic.close();
    }

    @Test
    void drawCardValidFromDrawPile() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<Player> drawResult = gameRoom.drawCard("user", false);

        // Then
        assertTrue(drawResult.isSuccess());

        // When
        gameRoom.handleDraw(false, drawResult.getValue());

        // Then
        assertEquals(11, player.getHand().size());
    }

    @Test
    void drawCardValidFromDiscardPile() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<Player> drawResult = gameRoom.drawCard("user", true);

        // Then
        assertTrue(drawResult.isSuccess());

        // When
        gameRoom.handleDraw(true, drawResult.getValue());

        // Then
        assertEquals(11, player.getHand().size());
    }

    @Test
    void drawCardValidFromDiscardPileButDiscardPileEmpty() {
        // Given
        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        Result<Player> drawFirstResult = gameRoom.drawCard("otherUser", true);
        assertTrue(drawFirstResult.isSuccess());
        gameRoom.handleDraw(true, drawFirstResult.getValue());

        otherPlayer.updateOwnTurn(Turn.WAIT_FOR_TURN);
        player.updateOwnTurn(Turn.DRAW);

        // When
        Result<Player> drawResult = gameRoom.drawCard("user", true);

        // Then
        assertFalse(drawResult.isSuccess());
        assertEquals("Der Ablagestapel ist leer", drawResult.getError());
    }

    @Test
    void drawCardNoUser() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<Player> drawResult = gameRoom.drawCard("otherUser", true);

        // Then
        assertFalse(drawResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", drawResult.getError());
    }

    @Test
    void drawCardNotCorrectTurn() {
        // Given
        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        // When
        Result<Player> drawResult = gameRoom.drawCard("user", true);

        // Then
        assertFalse(drawResult.isSuccess());
        assertEquals("Ziehen ist nur am Anfang des eigenen Zugs möglich", drawResult.getError());
        assertEquals(10, player.getHand().size());
    }

    @Test
    void discardCardValid() {
        // Given
        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        otherPlayer.updateOwnTurn(Turn.AFTER_DRAW);

        // When
        Result<Player> discardResult = gameRoom.discardCard("otherUser");

        // Then
        assertTrue(discardResult.isSuccess());

        // When
        gameRoom.handleDiscard(discardResult.getValue(), otherPlayer.getHand().get(0), "");

        // Then
        assertEquals(9, otherPlayer.getHand().size());
    }

    @Test
    void discardCardNoUser() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<Player> discardResult = gameRoom.discardCard("otherUser");

        // Then
        assertFalse(discardResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", discardResult.getError());
    }

    @Test
    void discardCardNotCorrectTurn() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<Player> discardResult = gameRoom.discardCard("user");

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
        hand.add(new Card(CardType.JOKER, null, null));
        hand.add(new Card(CardType.JOKER, null, null));
        hand.add(new Card(CardType.JOKER, null, null));
        hand.add(new Card(CardType.JOKER, null, null));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));

        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        otherPlayer.updateHand(hand);
        otherPlayer.updatePhase(createPhase());
        otherPlayer.updateOwnTurn(Turn.AFTER_DRAW);
        player.updatePhase(createPhase());

        // When
        phaseValidatorMockedStatic.when(() -> PhaseValidator.appendToPhase(anyList(), anyList(), any(Phase.class), any(Card.class), anyBoolean(), anyBoolean())).thenReturn(new Result<>(MULTIPLE));
        Result<DockWithPlayers> dockResult1 = gameRoom.dockCard("otherUser", otherPlayer.getHand().get(0), "user", true, false);

        // Then
        assertTrue(dockResult1.isSuccess());

        // When
        gameRoom.handleDock(dockResult1.getValue().player(), dockResult1.getValue().otherPlayer(), otherPlayer.getHand().get(0), true, false);

        // Then
        checkDock(player, otherPlayer, 5, 3, 3, 4, 3);

        // When
        phaseValidatorMockedStatic.when(() -> PhaseValidator.appendToPhase(anyList(), anyList(), any(Phase.class), any(Card.class), anyBoolean(), anyBoolean())).thenReturn(new Result<>(SEQUENCE_END));
        Result<DockWithPlayers> dockResult2 = gameRoom.dockCard("otherUser", otherPlayer.getHand().get(0), "user", false, false);

        // Then
        assertTrue(dockResult2.isSuccess());

        // When
        gameRoom.handleDock(dockResult2.getValue().player(), dockResult2.getValue().otherPlayer(), otherPlayer.getHand().get(0), false, false);

        // Then
        checkDock(player, otherPlayer, 4, 3, 3, 4, 4);

        // When
        phaseValidatorMockedStatic.when(() -> PhaseValidator.appendToPhase(anyList(), anyList(), any(Phase.class), any(Card.class), anyBoolean(), anyBoolean())).thenReturn(new Result<>(COLOR));
        Result<DockWithPlayers> dockResult3 = gameRoom.dockCard("otherUser", otherPlayer.getHand().get(0), "user", false, true);

        // Then
        assertTrue(dockResult3.isSuccess());

        // When
        gameRoom.handleDock(dockResult3.getValue().player(), dockResult3.getValue().otherPlayer(), otherPlayer.getHand().get(0), false, true);

        // Then
        checkDock(player, otherPlayer, 3, 3, 3, 4, 5);

        // When
        phaseValidatorMockedStatic.when(() -> PhaseValidator.appendToPhase(anyList(), anyList(), any(Phase.class), any(Card.class), anyBoolean(), anyBoolean())).thenReturn(new Result<>(SEQUENCE_FIRST));
        Result<DockWithPlayers> dockResult4 = gameRoom.dockCard("otherUser", otherPlayer.getHand().get(0), "user", true, true);

        // Then
        assertTrue(dockResult4.isSuccess());

        // When
        gameRoom.handleDock(dockResult4.getValue().player(), dockResult4.getValue().otherPlayer(), otherPlayer.getHand().get(0), true, true);

        // Then
        checkDock(player, otherPlayer, 2, 3, 3, 5, 5);

        // When
        phaseValidatorMockedStatic.when(() -> PhaseValidator.appendToPhase(anyList(), anyList(), any(Phase.class), any(Card.class), anyBoolean(), anyBoolean())).thenReturn(new Result<>(SEQUENCE_FIRST));
        Result<DockWithPlayers> dockResult5 = gameRoom.dockCard("otherUser", otherPlayer.getHand().get(0), "user", false, true);

        // Then
        assertTrue(dockResult5.isSuccess());

        // When
        gameRoom.handleDock(dockResult5.getValue().player(), dockResult5.getValue().otherPlayer(), otherPlayer.getHand().get(0), false, false);

        // Then
        checkDock(player, otherPlayer, 1, 3, 3, 5, 6);
    }

    @Test
    void dockCardValidRoundOver() {
        // Given
        phaseValidatorMockedStatic.when(() -> PhaseValidator.appendToPhase(anyList(), anyList(), any(Phase.class), any(Card.class), anyBoolean(), anyBoolean())).thenReturn(new Result<>(MULTIPLE));

        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.JOKER, null, null));

        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        otherPlayer.updateHand(hand);
        otherPlayer.updatePhase(createPhase());
        otherPlayer.updateOwnTurn(Turn.AFTER_DRAW);
        player.updatePhase(createPhase());

        // When
        Result<DockWithPlayers> dockResult = gameRoom.dockCard("otherUser", otherPlayer.getHand().get(0), "user", true, true);

        // Then
        assertTrue(dockResult.isSuccess());

        // When
        gameRoom.handleDock(dockResult.getValue().player(), dockResult.getValue().otherPlayer(), otherPlayer.getHand().get(0), true, true);

        // Then
        checkDock(player, otherPlayer, 10, 0, 0, 0, 0);
    }

    @Test
    void dockCardInvalidCard() {
        // Given
        phaseValidatorMockedStatic.when(() -> PhaseValidator.appendToPhase(anyList(), anyList(), any(Phase.class), any(Card.class), anyBoolean(), anyBoolean())).thenReturn(new Result<>("Validierungsfehler"));

        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.SEVEN));
        hand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TEN));

        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        player.updatePhase(createPhase());
        otherPlayer.updateOwnTurn(Turn.AFTER_DRAW);
        otherPlayer.updateHand(hand);
        otherPlayer.updatePhase(createPhase());

        // When
        Result<DockWithPlayers> dockResult = gameRoom.dockCard("otherUser", player.getHand().get(0), "user", true, true);

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Validierungsfehler", dockResult.getError());
        checkDock(player, otherPlayer, 2, 3, 3, 3, 3);
    }

    @Test
    void dockCardNoOtherPhase() {
        // Given
        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.JOKER, null, null));

        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        otherPlayer.updateHand(hand);
        otherPlayer.updatePhase(createPhase());
        otherPlayer.updateOwnTurn(Turn.AFTER_DRAW);

        // When
        Result<DockWithPlayers> dockResult = gameRoom.dockCard("otherUser", player.getHand().get(0), "user", true, true);

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Das Andocken ist nur möglich, wenn der Spieler, an den angedockt werden soll, auch eine Phase ausgespielt hat", dockResult.getError());
        assertEquals(1, otherPlayer.getHand().size());
        assertEquals(0, player.getPhase().get(0).size());
        assertEquals(0, player.getPhase().get(1).size());
    }

    @Test
    void dockCardNoOtherPlayer() {
        // Given
        List<Card> hand = new ArrayList<>();
        hand.add(new Card(CardType.JOKER, null, null));

        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        player.updateHand(hand);
        player.updatePhase(createPhase());
        player.updateOwnTurn(Turn.AFTER_DRAW);

        // When
        Result<DockWithPlayers> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser", true, true);

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", dockResult.getError());
        assertEquals(1, player.getHand().size());
    }

    @Test
    void dockCardNoOwnPhase() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<DockWithPlayers> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser", true, true);

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Andocken ist nur im eigenen Zug nach dem Ziehen möglich, während man selbst eine Phase ausgespielt hat", dockResult.getError());
    }

    @Test
    void dockCardNotCorrectTurn() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<DockWithPlayers> dockResult = gameRoom.dockCard("user", player.getHand().get(0), "otherUser", true, true);

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Andocken ist nur im eigenen Zug nach dem Ziehen möglich, während man selbst eine Phase ausgespielt hat", dockResult.getError());
    }

    @Test
    void dockCardNoUser() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<DockWithPlayers> dockResult = gameRoom.dockCard("otherUser", player.getHand().get(0), "otherUser", true, true);

        // Then
        assertFalse(dockResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", dockResult.getError());
    }

    @Test
    void playPhaseValid() {
        // Given
        phaseValidatorMockedStatic.when(() -> PhaseValidator.validatePhase(anyList(), anyList(), any(Phase.class))).thenReturn(true);

        List<Card> hand = createPhaseHand(true);

        List<List<Card>> phase = List.of(hand.subList(0, 3), hand.subList(3, 6));

        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        player.updateHand(hand);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        // When
        Result<PhaseWithUser> phaseResult = gameRoom.playPhase("user", phase);

        // Then
        assertTrue(phaseResult.isSuccess());

        // When
        gameRoom.handlePlayPhase(phaseResult.getValue().player(), phaseResult.getValue().phaseToPlay());

        // Then
        assertEquals(1, player.getHand().size());
        assertEquals(3, player.getPhase().get(0).size());
        assertEquals(3, player.getPhase().get(1).size());
    }

    @Test
    void playPhaseValidRoundOver() {
        // Given
        phaseValidatorMockedStatic.when(() -> PhaseValidator.validatePhase(anyList(), anyList(), any(Phase.class))).thenReturn(true);

        List<Card> hand = createPhaseHand(false);

        List<List<Card>> phase = List.of(hand.subList(0, 3), hand.subList(3, 6));

        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        player.updateHand(hand);
        player.updateOwnTurn(Turn.AFTER_DRAW);

        // When
        Result<PhaseWithUser> phaseResult = gameRoom.playPhase("user", phase);

        // Then
        assertTrue(phaseResult.isSuccess());

        // When
        gameRoom.handlePlayPhase(phaseResult.getValue().player(), phaseResult.getValue().phaseToPlay());

        // Then
        assertEquals(10, player.getHand().size());
        assertEquals(0, player.getPhase().get(0).size());
        assertEquals(0, player.getPhase().get(1).size());
    }

    @Test
    void playPhaseInvalid() {
        // Given
        phaseValidatorMockedStatic.when(() -> PhaseValidator.validatePhase(anyList(), anyList(), any(Phase.class))).thenReturn(false);

        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        player.updateOwnTurn(Turn.AFTER_DRAW);

        // When
        Result<PhaseWithUser> phaseResult = gameRoom.playPhase("user", List.of(new ArrayList<>(), new ArrayList<>()));

        // Then
        assertFalse(phaseResult.isSuccess());
        assertEquals("Die Phase war nicht valide", phaseResult.getError());
        assertEquals(0, player.getPhase().get(0).size());
        assertEquals(0, player.getPhase().get(1).size());
    }

    @Test
    void playPhaseAlreadyPhasePlayed() {
        //Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        player.updatePhase(createPhase());

        // When
        Result<PhaseWithUser> phaseResult = gameRoom.playPhase("user", new ArrayList<>());

        // Then
        assertFalse(phaseResult.isSuccess());
        assertEquals("Phase ausspielen nur im eigenen Zug möglich, wenn man noch keine Phase ausgespielt hat", phaseResult.getError());
        assertEquals(3, player.getPhase().get(0).size());
        assertEquals(3, player.getPhase().get(1).size());
    }

    @Test
    void playPhaseNotCorrectTurn() {
        //Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<PhaseWithUser> phaseResult = gameRoom.playPhase("user", new ArrayList<>());

        // Then
        assertFalse(phaseResult.isSuccess());
        assertEquals("Phase ausspielen nur im eigenen Zug möglich, wenn man noch keine Phase ausgespielt hat", phaseResult.getError());
        assertEquals(0, player.getPhase().get(0).size());
        assertEquals(0, player.getPhase().get(1).size());
    }

    @Test
    void playPhaseNoUser() {
        //Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        Result<PhaseWithUser> phaseResult = gameRoom.playPhase("otherUser", new ArrayList<>());

        // Then
        assertFalse(phaseResult.isSuccess());
        assertEquals("Nutzer \"otherUser\" nicht in GameRoom von \"host\" gefunden", phaseResult.getError());
        assertEquals(0, player.getPhase().get(0).size());
        assertEquals(0, player.getPhase().get(1).size());
    }

    @Test
    void playerLeft() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        gameRoom.playerLeft("user");

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(6));
    }

    @Test
    void playerLeftNotInLobby() {
        // Given
        Player player = createPlayer("user");

        ServerGameRoom gameRoom = createGameRoom(player);

        // When
        gameRoom.playerLeft("otherUser");

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(3));
    }

    @Test
    void firstPlayerLeftWhenOtherPlayersTurn() {
        // Given
        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        player.updateOwnTurn(Turn.WAIT_FOR_TURN);
        otherPlayer.updateOwnTurn(Turn.DRAW);

        // When
        gameRoom.playerLeft("user");

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(6));
    }

    @Test
    void laterPlayerLeft() {
        // Given
        Player player = createPlayer("user");
        Player otherPlayer = createPlayer("otherUser");

        ServerGameRoom gameRoom = createGameRoom(player, otherPlayer);

        // When
        gameRoom.playerLeft("otherUser");

        // Then
        queueMockedStatic.verify(() -> Queue.addMessage(any(QueueMessage.class)), times(9));
    }
}
