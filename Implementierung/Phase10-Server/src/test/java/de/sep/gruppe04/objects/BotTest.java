package de.sep.gruppe04.objects;

import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Turn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class BotTest {

    private static Bot testBot;
    private static ServerGameRoom testServer;

    @BeforeEach
    public void setup() {
        testServer = mock(ServerGameRoom.class);

        testBot = new Bot("testBot", true);
        testBot.setGameRoom(testServer);

        List<Player> players = new ArrayList<>();
        players.add(testBot);
        when(testServer.getPlayers()).thenReturn(players);
    }

    @Test
    void doTurnRandom() {
        testBot = new Bot("testBot", false);
        testBot.setGameRoom(testServer);

        List<Player> players = new ArrayList<>();
        players.add(testBot);
        when(testServer.getPlayers()).thenReturn(players);

        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testBot.updateHand(testHand);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE)));

        when(testServer.drawCard(testBot.username, false)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        for (int i = 0; i < 100; i++) {
            testBot.doTurn();
        }

        assertEquals(5, testBot.getHand().size());
        assertEquals(5, testHand.stream().filter(c -> CardNumber.ONE.equals(c.number())).count());

    }

    @Test
    void noPhasePlayed() {

        List<Card> testHand = new ArrayList<>();
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        testBot.updateHand(testHand);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE)));

        when(testServer.drawCard(testBot.username, false)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();

        assertEquals(3, testHand.stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(2, testHand.stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
        assertEquals(0, testHand.stream().filter(c -> CardNumber.THREE.equals(c.number())).count());
    }

    @Test
    void phase1() {

        List<Card> testHand = new ArrayList<>();
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testBot.updateHand(testHand);

        List<List<Card>> testPhase = new ArrayList<>();

        List<Card> testPhase1 = new ArrayList<>();
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));

        List<Card> testPhase2 = new ArrayList<>();
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));

        testPhase.add(testPhase1);
        testPhase.add(testPhase2);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE)));

        when(testServer.drawCard(testBot.username, false)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.playPhase(eq(testBot.username), any())).then(invocationOnMock -> {
            testHand.clear();
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
            testBot.updateHand(testHand);
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE), testBot.username, true, true)).thenReturn(new Result<>("Karte hat nicht die selbe Zahl, wie Karten in der Phase"));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE), testBot.username, true, false)).thenReturn(new Result<>("Karte hat nicht die selbe Zahl, wie Karten in der Phase"));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE), testBot.username, false, true)).thenReturn(new Result<>("Karte hat nicht die selbe Zahl, wie Karten in der Phase"));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE), testBot.username, false, false)).thenReturn(new Result<>("Karte hat nicht die selbe Zahl, wie Karten in der Phase"));

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE), testBot.username, true, true)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
            testBot.updateHand(testHand);
            testPhase.get(0).add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();

        assertEquals(0, testBot.getHand().size());
        assertEquals(4, testBot.getPhase().get(0).size());
        assertEquals(4, testBot.getPhase().get(0).stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(3, testBot.getPhase().get(1).size());
        assertEquals(3, testBot.getPhase().get(1).stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
    }

    @Test
    void phase2() {
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FOUR));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));

        testBot.updateHand(testHand);

        List<List<Card>> testPhase = new ArrayList<>();

        List<Card> testPhase1 = new ArrayList<>();
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));

        List<Card> testPhase2 = new ArrayList<>();
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FOUR));
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));

        testPhase.add(testPhase1);
        testPhase.add(testPhase2);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE)));

        when(testServer.drawCard(testBot.username, true)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.playPhase(eq(testBot.username), any())).then(invocationOnMock -> {
            testHand.clear();
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));
            testBot.updateHand(testHand);
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE), testBot.username, true, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE), testBot.username, true, false)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE), testBot.username, false, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE), testBot.username, false, false)).thenReturn(new Result<>(""));

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE), testBot.username, true, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE), testBot.username, true, false)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE), testBot.username, false, true)).thenReturn(new Result<>(""));

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE), testBot.username, false, false)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
            testBot.updateHand(testHand);
            testPhase.get(1).add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();

        assertEquals(0, testBot.getHand().size());
        assertEquals(3, testBot.getPhase().get(0).size());
        assertEquals(3, testBot.getPhase().get(0).stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(5, testBot.getPhase().get(1).size());
        assertEquals(1, testBot.getPhase().get(1).stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(1, testBot.getPhase().get(1).stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
        assertEquals(1, testBot.getPhase().get(1).stream().filter(c -> CardNumber.THREE.equals(c.number())).count());
        assertEquals(1, testBot.getPhase().get(1).stream().filter(c -> CardNumber.FOUR.equals(c.number())).count());
        assertEquals(1, testBot.getPhase().get(1).stream().filter(c -> CardNumber.FIVE.equals(c.number())).count());
    }

    @Test
    void phase3() {
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));

        testBot.updateHand(testHand);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT)));

        when(testServer.drawCard(testBot.username, false)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        assertEquals(4, testBot.getHand().size());
        assertEquals(3, testBot.getHand().stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.TWELVE.equals(c.number())).count());

        testBot.doTurn();
    }

    @Test
    void phase4() {
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        //testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));

        testHand.add(new Card(CardType.JOKER, null, null));
        testHand.add(new Card(CardType.JOKER, null, null));
        testHand.add(new Card(CardType.JOKER, null, null));

        testBot.updateHand(testHand);

        List<List<Card>> testPhase = new ArrayList<>();

        List<Card> testPhase1 = new ArrayList<>();

        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.SEVEN));
        testPhase1.add(new Card(CardType.JOKER, null, null));
        testPhase1.add(new Card(CardType.JOKER, null, null));
        testPhase1.add(new Card(CardType.JOKER, null, null));

        List<Card> testPhase2 = new ArrayList<>();

        testPhase.add(testPhase1);
        testPhase.add(testPhase2);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT)));

        when(testServer.drawCard(testBot.username, true)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.playPhase(eq(testBot.username), any())).then(invocationOnMock -> {
            testHand.clear();
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT));
            //testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE));
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
            testBot.updateHand(testHand);
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE), testBot.username, true, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE), testBot.username, true, false)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE), testBot.username, false, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE), testBot.username, false, false)).thenReturn(new Result<>(""));

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE), testBot.username, true, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE), testBot.username, true, false)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE), testBot.username, false, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE), testBot.username, false, false)).thenReturn(new Result<>(""));

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT), testBot.username, true, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT), testBot.username, true, false)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT));
            testBot.updateHand(testHand);
            testPhase.get(0).add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.EIGHT));
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.FIVE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();

        assertTrue(testBot.getHand().isEmpty());
        assertEquals(8, testBot.getPhase().get(0).size());
        assertEquals(1, testBot.getPhase().get(0).stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(1, testBot.getPhase().get(0).stream().filter(c -> CardNumber.THREE.equals(c.number())).count());
        assertEquals(1, testBot.getPhase().get(0).stream().filter(c -> CardNumber.FIVE.equals(c.number())).count());
        assertEquals(1, testBot.getPhase().get(0).stream().filter(c -> CardNumber.EIGHT.equals(c.number())).count());
        assertEquals(3, testBot.getPhase().get(0).stream().filter(c -> CardType.JOKER.equals(c.type())).count());
    }

    @Test
    void phase5() {
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FOUR));

        testBot.updateHand(testHand);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE)));

        when(testServer.drawCard(testBot.username, true)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWELVE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();

        assertEquals(5, testBot.getHand().size());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.THREE.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.FOUR.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.FIVE.equals(c.number())).count());
    }

    @Test
    void phase6() {
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.SKIP, null, null));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.THREE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FOUR));

        testBot.updateHand(testHand);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE)));

        when(testServer.drawCard(testBot.username, true)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.SKIP, null, null), "testOpponent")).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.SKIP, null, null));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        Player testOpponent = new Player("testOpponent");

        List<Player> players = new ArrayList<>();
        players.add(testBot);
        players.add(testOpponent);
        when(testServer.getPlayers()).thenReturn(players);

        testBot.doTurn();

        assertEquals(5, testBot.getHand().size());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.THREE.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.FOUR.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.FIVE.equals(c.number())).count());
    }

    @Test
    void phase7() {
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testHand.add(new Card(CardType.JOKER, null, null));
        testHand.add(new Card(CardType.JOKER, null, null));

        testBot.updateHand(testHand);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE)));

        when(testServer.drawCard(testBot.username, false)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();

        assertEquals(6, testBot.getHand().size());
        assertEquals(2, testBot.getHand().stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(2, testBot.getHand().stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
        assertEquals(2, testBot.getHand().stream().filter(c -> CardType.JOKER.equals(c.type())).count());
    }

    @Test
    void phase8() {
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.NINE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));

        testHand.add(new Card(CardType.JOKER, null, null));
        testHand.add(new Card(CardType.JOKER, null, null));
        testHand.add(new Card(CardType.JOKER, null, null));

        testBot.updateHand(testHand);

        List<List<Card>> testPhase = new ArrayList<>();

        List<Card> testPhase1 = new ArrayList<>();

        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.FIVE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.SEVEN));
        testPhase1.add(new Card(CardType.JOKER, null, null));
        testPhase1.add(new Card(CardType.JOKER, null, null));
        testPhase1.add(new Card(CardType.JOKER, null, null));

        List<Card> testPhase2 = new ArrayList<>();

        testPhase.add(testPhase1);
        testPhase.add(testPhase2);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE)));

        when(testServer.drawCard(testBot.username, false)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.playPhase(eq(testBot.username), any())).then(invocationOnMock -> {
            testHand.clear();
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.NINE));
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE));
            testBot.updateHand(testHand);
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.NINE), testBot.username, true, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.NINE), testBot.username, true, false)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.NINE), testBot.username, false, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.NINE), testBot.username, false, false)).thenReturn(new Result<>(""));

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE), testBot.username, true, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE), testBot.username, true, false)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE), testBot.username, false, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE), testBot.username, false, false)).thenReturn(new Result<>(""));

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE), testBot.username, true, true)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
            testBot.updateHand(testHand);
            testPhase.get(0).add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.THREE));
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.THREE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.NINE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.NINE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();
        testBot.doTurn();

        assertTrue(testBot.getHand().isEmpty());
        assertEquals(5, testBot.getPhase().get(0).stream().filter(c -> CardColor.GREEN.equals(c.color())).count());
        assertEquals(3, testBot.getPhase().get(0).stream().filter(c -> CardType.JOKER.equals(c.type())).count());

    }

    @Test
    void phase8b() {
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.SKIP, null, null));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));

        testBot.updateHand(testHand);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE)));

        when(testServer.drawCard(testBot.username, true)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.SKIP, null, null), "testOpponent")).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.SKIP, null, null));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        Player testOpponent = new Player("testOpponent");
        List<List<Card>> opponentPhase = new ArrayList<>();
        opponentPhase.add(testHand);
        opponentPhase.add(new ArrayList<>());
        testOpponent.updatePhase(opponentPhase);

        List<Player> players = new ArrayList<>();
        players.add(testBot);
        players.add(testOpponent);
        when(testServer.getPlayers()).thenReturn(players);

        testBot.doTurn();

        assertEquals(3, testBot.getHand().size());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(1, testBot.getHand().stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
    }

    @Test
    void phase9() {
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testHand.add(new Card(CardType.JOKER, null, null));
        testHand.add(new Card(CardType.JOKER, null, null));

        testBot.updateHand(testHand);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE)));

        when(testServer.drawCard(testBot.username, false)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.FIVE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();

        assertEquals(6, testBot.getHand().size());
        assertEquals(2, testBot.getHand().stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(2, testBot.getHand().stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
        assertEquals(2, testBot.getHand().stream().filter(c -> CardType.JOKER.equals(c.type())).count());
    }

    @Test
    void phase10() {
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();
        testBot.advancePhase();

        List<Card> testHand = new ArrayList<>();

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE));

        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        testHand.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testHand.add(new Card(CardType.JOKER, null, null));
        testHand.add(new Card(CardType.JOKER, null, null));

        testBot.updateHand(testHand);

        List<List<Card>> testPhase = new ArrayList<>();

        List<Card> testPhase1 = new ArrayList<>();

        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.ONE));
        testPhase1.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.ONE));

        List<Card> testPhase2 = new ArrayList<>();
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.RED, CardNumber.TWO));
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.GREEN, CardNumber.TWO));
        testPhase2.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));

        testPhase.add(testPhase1);
        testPhase.add(testPhase2);

        when(testServer.getTopCardFromDiscardPile()).thenReturn((new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO)));

        when(testServer.drawCard(testBot.username, true)).then(invocationOnMock -> {
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.TWO));
            testBot.updateHand(testHand);
            testBot.updateOwnTurn(Turn.AFTER_DRAW);
            return new Result<>(0);
        });

        when(testServer.playPhase(eq(testBot.username), any())).then(invocationOnMock -> {
            testHand.clear();
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
            testHand.add(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE));
            testBot.updateHand(testHand);
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE), testBot.username, true, true)).thenReturn(new Result<>(""));
        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE), testBot.username, true, false)).thenReturn(new Result<>(""));

        when(testServer.dockCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE), testBot.username, false, true)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
            testBot.updateHand(testHand);
            testPhase.get(1).add(new Card(CardType.NUMBER_CARD, CardColor.PURPLE, CardNumber.ONE));
            testBot.updatePhase(testPhase);
            return new Result<>(0);
        });


        when(testServer.discardCard(testBot.username, new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE), null)).then(invocationOnMock -> {
            testHand.remove(new Card(CardType.NUMBER_CARD, CardColor.YELLOW, CardNumber.TWELVE));
            testBot.updateHand(testHand);
            return new Result<>(0);
        });

        testBot.doTurn();

        assertTrue(testBot.getHand().isEmpty());
        assertEquals(5, testBot.getPhase().get(0).stream().filter(c -> CardNumber.ONE.equals(c.number())).count());
        assertEquals(3, testBot.getPhase().get(1).stream().filter(c -> CardNumber.TWO.equals(c.number())).count());
    }
}