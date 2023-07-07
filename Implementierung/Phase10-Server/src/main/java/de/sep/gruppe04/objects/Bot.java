package de.sep.gruppe04.objects;

public class Bot extends Player {
    private final boolean isHard;
    private ServerGameRoom gameRoom;

    /**
     * Erstellt einen neuen Bot
     *
     * @param username Name des Bots
     * @param isHard   Schwierigkeitslevel
     */
    public Bot(String username, boolean isHard) {
        super(username, true);

        this.isHard = isHard;
    }

    /**
     * Legt den Spielraum, in dem sich dieser Bot befindet fest
     *
     * @param gameRoom Der Spielraum des Bots
     */
    public void setGameRoom(ServerGameRoom gameRoom) {
        this.gameRoom = gameRoom;
    }

    /**
     * Lässt den Bot seinen Zug durchführen
     */
    public void doTurn() {
        // TODO
    }
}
