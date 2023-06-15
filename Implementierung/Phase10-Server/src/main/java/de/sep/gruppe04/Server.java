package de.sep.gruppe04;

import de.sep.gruppe04.implementations.*;
import de.sep.gruppe04.phase10shared.interfaces.server.*;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.utils.Logger;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

public class Server {
    private static final List<Lobby> lobbies = new ArrayList<>();

    public Server() {
        super();
    }

    public static void main(String[] args) {
        Logger.createLogFile();

        initializeRMI();
        startRMI();
    }

    /**
     * Erstellt den RMI Server
     */
    private static void initializeRMI() {
        String methodSource = "Server - initializeRMI";

        System.setProperty("java.rmi.server.hostname", "127.0.0.1");

        try {
            LocateRegistry.createRegistry(Registry.REGISTRY_PORT);
            Logger.log(Level.INFO, methodSource, "Registry kreiert");
        } catch (RemoteException exception) {
            Logger.log(Level.WARNING, methodSource, "Server exception:\n " + exception);
        }
    }

    /**
     * Startet den RMI Server
     */
    private static void startRMI() {
        String methodSource = "Server - startRMI";

        Logger.log(Level.INFO, methodSource, "RMI Server wird gestartet");

        try
        {
            // Erstelle Stubs
            IQueue queueStub = (IQueue) UnicastRemoteObject.exportObject(new Queue(), 0);
            IAccount accountStub = (IAccount) UnicastRemoteObject.exportObject(new Account(), 0);
            IGameRoom gameRoomStub = (IGameRoom) UnicastRemoteObject.exportObject(new GameRoom(), 0);
            IHostedLobby hostedLobbyStub = (IHostedLobby) UnicastRemoteObject.exportObject(new HostedLobby(), 0);
            IJoinedLobby joinedLobbyStub = (IJoinedLobby) UnicastRemoteObject.exportObject(new JoinedLobby(), 0);
            ILobbies lobbiesStub = (ILobbies) UnicastRemoteObject.exportObject(new Lobbies(), 0);
            ILogin loginStub = (ILogin) UnicastRemoteObject.exportObject(new Login(), 0);

            // Registrierung der Dienste
            Naming.rebind("Queue", queueStub);
            Logger.log(Level.INFO, methodSource, "Queue registriert");
            Naming.rebind("Account", accountStub);
            Logger.log(Level.INFO, methodSource, "Account registriert");
            Naming.rebind("GameRoom", gameRoomStub);
            Logger.log(Level.INFO, methodSource, "GameRoom registriert");
            Naming.rebind("HostedLobby", hostedLobbyStub);
            Logger.log(Level.INFO, methodSource, "HostedLobby registriert");
            Naming.rebind("JoinedLobby", joinedLobbyStub);
            Logger.log(Level.INFO, methodSource, "JoinedLobby registriert");
            Naming.rebind("Lobbies", lobbiesStub);
            Logger.log(Level.INFO, methodSource, "Lobbies registriert");
            Naming.rebind("Login", loginStub);
            Logger.log(Level.INFO, methodSource, "Login registriert");

            Logger.log(Level.INFO, methodSource, "Server gestartet");

        } catch (MalformedURLException | RemoteException exception) {
            Logger.log(Level.WARNING, methodSource, "Server exception:\n " + exception);
        }
    }

    /**
     * Fügt eine neue Lobby hinzu
     * @param lobby Lobby, die hinzugefügt wird
     */
    public static void addLobby(Lobby lobby) {
        lobbies.add(lobby);
    }

    /**
     * Updated eine Lobby, wenn sich die Anzahl der Nutzer ändert
     * @param lobby Lobby, die geändert wird
     */
    public static void updateUsers(Lobby lobby) {
        Lobby oldLobby = null;
        for (Lobby lobbyElement: lobbies) {
            if (lobbyElement.id == lobby.id) {
                oldLobby = lobbyElement;
                break;
            }
        }

        if (oldLobby != null) {
            lobbies.remove(oldLobby);
        }

        lobbies.add(lobby);
    }

    /**
     * Entfernt eine Lobby
     * @param lobby Lobby, die entfernt wird
     */
    public static void removeLobby(Lobby lobby) {
        for (Lobby lobbyElement: lobbies) {
            if (lobbyElement.id == lobby.id) {
                lobbies.remove(lobbyElement);
                break;
            }
        }
    }

    public static List<Lobby> getLobbies () {
        return lobbies;
    }
}