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
    private static final String ipAddress = "45.131.66.123";

    /**
     * Implementierung des Queue-Interfaces wird geladen
     * @return Implementierung des Queue-Interfaces
     */
    public static IQueue connectToQueue() {
        String url = "rmi://" + ipAddress + "/Queue";

        logger.log(Level.INFO, "Verbindung zum Queue-Stub wird hergestellt. URL: {0}", url);

        try {
            return (IQueue) Naming.lookup("Queue");
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Queue exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des Login-Interfaces wird geladen
     * @return Implementierung des Login-Interfaces
     */
    public static ILogin connectToLogin() {
        String url = "rmi://" + ipAddress + "/Login";

        logger.log(Level.INFO, "Verbindung zum Login-Stub wird hergestellt. URL: {0}", url);

        try {
            return (ILogin) Naming.lookup("Login");
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Login exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des Lobbies-Interfaces wird geladen
     * @return Implementierung des Lobbies-Interfaces
     */
    public static ILobbies connectToLobbies() {
        String url = "rmi://" + ipAddress + "/Lobbies";

        logger.log(Level.INFO, "Verbindung zum Lobbies-Stub wird hergestellt. URL: {0}", url);

        try {
            return (ILobbies) Naming.lookup("Lobbies");
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Lobbies exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des Account-Interfaces wird geladen
     * @return Implementierung des Account-Interfaces
     */
    public static IAccount connectToAccount() {
        String url = "rmi://" + ipAddress + "/Account";

        logger.log(Level.INFO, "Verbindung zum Lobbies-Stub wird hergestellt. URL: {0}", url);

        try {
            return (IAccount) Naming.lookup("Account");
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Lobbies exception:");
            exception.printStackTrace();
        }

        return null;
    }

    /**
     * Implementierung des Account-Interfaces wird geladen
     * @return Implementierung des Account-Interfaces
     */
    public static ILobbyActions connectToLobby() {
        String url = "rmi://" + ipAddress + "/Lobby";

        logger.log(Level.INFO, "Verbindung zum Lobby-Stub wird hergestellt. URL: {0}", url);

        try {
            return (ILobbyActions) Naming.lookup("Lobby");
        } catch (NotBoundException | MalformedURLException | RemoteException exception) {
            logger.log(Level.WARNING, "Lobbies exception:");
            exception.printStackTrace();
        }

        return null;
    }
}
