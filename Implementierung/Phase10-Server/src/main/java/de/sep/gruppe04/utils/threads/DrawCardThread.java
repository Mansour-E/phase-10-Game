package de.sep.gruppe04.utils.threads;

import de.sep.gruppe04.objects.Player;
import de.sep.gruppe04.objects.ServerGameRoom;

public class DrawCardThread implements Runnable {
    private static ServerGameRoom gameRoom;
    private static Player player;
    private static boolean fromDiscardPile;

    public static void draw(ServerGameRoom gameRoomToLeave, Player user, boolean discardPile) {
        gameRoom = gameRoomToLeave;
        player = user;
        fromDiscardPile = discardPile;

        Thread drawThread = new Thread(new DrawCardThread());
        drawThread.start();
    }

    @Override
    public void run() {
        gameRoom.handleDraw(fromDiscardPile, player);
    }
}
