package de.sep.gruppe04.objects;

/**
 * Die Class "Bot" steht für den Bot-Spieler (nicht menschlicher Spieler) im Phase10
 * Der Bot-Spieler kann die Spielregeln simulieren und Entscheidungen auf der aktuellen Spielzustands treffen
 * Bot erbt von Class "Player"
 */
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
