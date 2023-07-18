package de.sep.gruppe04.utils.threads;

import de.sep.gruppe04.objects.Card;
import de.sep.gruppe04.objects.Player;
import de.sep.gruppe04.objects.ServerGameRoom;

public class DiscardCardThread implements Runnable {
    private static ServerGameRoom gameRoom;
    private static Player player;
    private static Card card;
    private static String userToSkip;

    public static void discard(ServerGameRoom gameRoomToLeave, Player user, Card cardToDiscard, String skippedUser) {
        gameRoom = gameRoomToLeave;
        player = user;
        card = cardToDiscard;
        userToSkip = skippedUser;

        Thread discardThread = new Thread(new DiscardCardThread());
        discardThread.start();
    }

    @Override
    public void run() {
        gameRoom.handleDiscard(player, card, userToSkip);
    }
}
