package de.sep.gruppe04.utils.threads;

import de.sep.gruppe04.objects.Card;
import de.sep.gruppe04.objects.Player;
import de.sep.gruppe04.objects.ServerGameRoom;

public class DockCardThread implements Runnable {
    private static ServerGameRoom gameRoom;
    private static Player player;
    private static Player otherPlayer;
    private static Card card;
    private static boolean appendToPart1;
    private static boolean appendToFront;

    public static void dock(ServerGameRoom gameRoomToLeave, Player user,  Player otherUser, Card cardToDock, boolean part1, boolean front) {
        gameRoom = gameRoomToLeave;
        player = user;
        otherPlayer = otherUser;
        card = cardToDock;
        appendToPart1 = part1;
        appendToFront = front;

        Thread dockThread = new Thread(new DockCardThread());
        dockThread.start();
    }

    @Override
    public void run() {
        gameRoom.handleDock(player, otherPlayer, card, appendToPart1, appendToFront);
    }
}
