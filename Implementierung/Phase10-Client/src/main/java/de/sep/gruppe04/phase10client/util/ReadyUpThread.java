package de.sep.gruppe04.phase10client.util;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.IGameRoom;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

@ExcludeFromCoverage
public class ReadyUpThread implements Runnable {
    private static final Logger logger = Logger.getLogger("ReadyUpThread");

    private static IGameRoom gameRoomStub;

    /**
     * Sendet eine "Ready"-Message an den ServerGameRoom
     * @param stub Die Schnittstelle zum ServerGameRoom
     */
    public static void readyUp(IGameRoom stub) {
        gameRoomStub = stub;

        Thread readyUpThread = new Thread(new ReadyUpThread());
        readyUpThread.start();
    }

    /**
     * Sendet die eigentliche Nachricht (in einem eigenen Thread)
     */
    @Override
    public void run() {
        if (gameRoomStub != null) {
            try {
                Result<Integer> readyResult = gameRoomStub.readyUp(App.getCurrentLobby().host);

                if (!readyResult.isSuccess()) {
                    logger.log(Level.WARNING, "Fehler beim ReadyUp");
                }
            } catch (RemoteException exception) {
                logger.log(Level.WARNING, "Fehler bei Kommunikation mit Server:");
                exception.printStackTrace();
            }
        } else {
            logger.log(Level.WARNING, "Der gameRoomStub war null");
        }
    }
}
