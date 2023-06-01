package de.sep.gruppe04.phase10client.implementations;


import de.sep.gruppe04.phase10shared.interfaces.client.IGameRoomListener;
import de.sep.gruppe04.phase10shared.objects.GameState;
import de.sep.gruppe04.phase10shared.objects.Message;

public class GameRoomListener implements IGameRoomListener {
    /**
     * Teilt allen nötigen Clients mit, dass der Status des Spiels verändert hat und wie
     * @param newGameState Der veränderte Status des Spiels
     */
    @Override
    public void gameStateChange(GameState newGameState) {

    }

    /**
     * Teilt allen nötigen Clients mit, dass eine Nachricht gesendet wurde
     * @param message Nachricht bestehend aus der eigentlichen Nachricht, einem Time-Stamp und dem Absender
     */
    @Override
    public void messageSent(Message message) {

    }
}
