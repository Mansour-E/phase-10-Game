package de.sep.gruppe04.objects;

public class Bot extends Player{
    private final boolean isHard;
    private final ServerGameRoom gameRoom;

    /**
     * Erstellt einen neuen Bot
     * @param username Name des Bots
     * @param isHard Schwierigkeitslevel
     * @param gameRoom Spielraum in dem sich der Bot befindet
     */
    public Bot(String username, boolean isHard, ServerGameRoom gameRoom) {
        super(username, true);

        this.isHard = isHard;
        this.gameRoom = gameRoom;
    }

    /**
     * Lässt den Bot seinen Zug durchführen
     */
    public void doTurn() {
        // TODO
    }
}
