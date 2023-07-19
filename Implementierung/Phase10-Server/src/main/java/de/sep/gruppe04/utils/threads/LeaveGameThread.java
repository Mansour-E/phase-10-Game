package de.sep.gruppe04.utils.threads;

import de.sep.gruppe04.objects.ServerGameRoom;

public class LeaveGameThread implements Runnable {
    private static ServerGameRoom gameRoom;
    private static String username;

    public static void leave(ServerGameRoom gameRoomToLeave, String userToLeave) {
        gameRoom = gameRoomToLeave;
        username = userToLeave;

        Thread leaveThread = new Thread(new LeaveGameThread());
        leaveThread.start();
    }

    @Override
    public void run() {
        gameRoom.playerLeft(username);
    }
}
