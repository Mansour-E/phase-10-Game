package de.sep.gruppe04.phase10client.listeners;

class GameRoomListenerTest {
    // Auskommentiert, da noch kein gameRoomController existiert
    /*
    private static GameRoomListener testGameRoomListener;
    private static Lobby testLobby;
    private static Message testMessage;
    private static GameState testState;
    static SearchLobbiesController testController;

    @BeforeAll
    public static void setup() {
        testGameRoomListener = new GameRoomListener();
        testLobby = new Lobby("TestHost");
        testController = mock(SearchLobbiesController.class);
        testGameRoomListener.setController(testController);
        testMessage = new Message("testHost", "testText", "testDate", "testSender");
        testState = new GameState();
    }

    @Test
    void processMessageGSC() {
        QueueMessage<GameState> testMessageGSC = new QueueMessage<>(GAME_ROOM, GAME_STATE_CHANGED, testState);
        testGameRoomListener.processMessage(testMessageGSC);
        verify(testController).lobbyOpened(testLobby);
    }

    @Test
    void processMessageMS() {
        QueueMessage<Message> testMessageMS = new QueueMessage<>(GAME_ROOM, MESSAGE_SENT, testMessage);
        testGameRoomListener.processMessage(testMessageMS);
        verify(testController).nrUserInLobbyChanged(testLobby);
    }
    */
}