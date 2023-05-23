package de.sep.gruppe04.objects;

public class Bot extends Player{
    private final boolean isHard;
    private final ServerGameRoom gameRoom;

    public Bot(String username, boolean isHard, ServerGameRoom gameRoom) {
        super(username, true);

        this.isHard = isHard;
        this.gameRoom = gameRoom;
    }

    public void doTurn() {

    }
}
