package de.sep.gruppe04.utils.threads;

import de.sep.gruppe04.objects.Card;
import de.sep.gruppe04.objects.Player;
import de.sep.gruppe04.objects.ServerGameRoom;

import java.util.List;

public class PlayPhaseThread implements Runnable {
    private static ServerGameRoom gameRoom;
    private static Player player;
    private static List<List<Card>> phaseToPlay;

    public static void play(ServerGameRoom gameRoomToLeave, Player user, List<List<Card>> phase) {
        gameRoom = gameRoomToLeave;
        player = user;
        phaseToPlay = phase;

        Thread playPhaseThread = new Thread(new PlayPhaseThread());
        playPhaseThread.start();
    }

    @Override
    public void run() {
        gameRoom.handlePlayPhase(player, phaseToPlay);
    }
}
