package de.sep.gruppe04.phase10client.rmi;

import de.sep.gruppe04.phase10shared.interfaces.*;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RMIConnection {
    private static final Logger logger = Logger.getLogger("RMIConnection");
    private static final String IP_ADDRESS = "45.131.66.123"; //45.131.66.123
    private static final String BASE_URL = "rmi://" + IP_ADDRESS;

    /**
     * Implementierung des Queue-Interfaces wird geladen
     *
     * @return Implementierung des Queue-Interfaces
     */
    public static IQueue connectToQueue() {
        String url = BASE_URL + "/Queue";

        logger.log(Level.INFO, "Verbindung zum Queue-Stub wird hergestellt. URL: {0}", url);

        try {
            return (IQueue) Naming.lookup(url);
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Queue exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des Login-Interfaces wird geladen
     *
     * @return Implementierung des Login-Interfaces
     */
    public static ILogin connectToLogin() {
        String url = BASE_URL + "/Login";

        logger.log(Level.INFO, "Verbindung zum Login-Stub wird hergestellt. URL: {0}", url);

        try {
            return (ILogin) Naming.lookup(url);
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Login exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des Lobbies-Interfaces wird geladen
     *
     * @return Implementierung des Lobbies-Interfaces
     */
    public static ILobbies connectToLobbies() {
        String url = BASE_URL + "/Lobbies";

        logger.log(Level.INFO, "Verbindung zum Lobbies-Stub wird hergestellt. URL: {0}", url);

        try {
            return (ILobbies) Naming.lookup(url);
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Lobbies exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des Account-Interfaces wird geladen
     *
     * @return Implementierung des Account-Interfaces
     */
    public static IAccount connectToAccount() {
        String url = BASE_URL + "/Account";

        logger.log(Level.INFO, "Verbindung zum Lobbies-Stub wird hergestellt. URL: {0}", url);

        try {
            return (IAccount) Naming.lookup(url);
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Account exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des Lobby-Interfaces wird geladen
     *
     * @return Implementierung des Lobby-Interfaces
     */
    public static ILobbyActions connectToLobby() {
        String url = BASE_URL + "/Lobby";

        logger.log(Level.INFO, "Verbindung zum Lobby-Stub wird hergestellt. URL: {0}", url);

        try {
            return (ILobbyActions) Naming.lookup(url);
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Lobby exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des GameRoom-Interfaces wird geladen
     *
     * @return Implementierung des GameRoom-Interfaces
     */
    public static IGameRoom connectToGameRoom() {
        String url = BASE_URL + "/GameRoom";

        logger.log(Level.INFO, "Verbindung zum GameRoom-Stub wird hergestellt. URL: {0}", url);

        try {
            return (IGameRoom) Naming.lookup(url);
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "GameRoom exception:");
            exception.printStackTrace();
        }

        return null;
    }
}
