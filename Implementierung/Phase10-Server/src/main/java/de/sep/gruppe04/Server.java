package de.sep.gruppe04;

import de.sep.gruppe04.implementations.*;
import de.sep.gruppe04.phase10shared.interfaces.*;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Result;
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
            ILobbyActions lobbyStub = (ILobbyActions) UnicastRemoteObject.exportObject(new LobbyActions(), 0);
            ILobbies lobbiesStub = (ILobbies) UnicastRemoteObject.exportObject(new Lobbies(), 0);
            ILogin loginStub = (ILogin) UnicastRemoteObject.exportObject(new Login(), 0);

            // Registrierung der Dienste
            Naming.rebind("Queue", queueStub);
            Logger.log(Level.INFO, methodSource, "Queue registriert");
            Naming.rebind("Account", accountStub);
            Logger.log(Level.INFO, methodSource, "Account registriert");
            Naming.rebind("GameRoom", gameRoomStub);
            Logger.log(Level.INFO, methodSource, "GameRoom registriert");
            Naming.rebind("Lobby", lobbyStub);
            Logger.log(Level.INFO, methodSource, "Lobby registriert");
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
     * Fügt einen Spieler einer Lobby hinzu
     * @param host Host der Lobby, der der Spieler hinzugefügt werden soll
     * @param player Spieler, der hinzugefügt werden soll
     */
    public static Result<Integer> addPlayer(String host, LobbyPlayer player) {
        Lobby lobby = null;
        for (Lobby lobbyElement: lobbies) {
            if (lobbyElement.host.equals(host)) {
                lobby = lobbyElement;
                break;
            }
        }

        if (lobby != null) {
            lobby.addPlayer(player.username(), player.isBot(), player.isHard());
            // TODO: Nötig?
            lobbies.remove(lobby);
            lobbies.add(lobby);

            return new Result<>(0);
        }

        return new Result<>("Lobby konnte nicht gefunden werden");
    }

    /**
     * Entfernt einen Spieler aus einer Lobby
     * @param host Host der Lobby, aus der der Spieler entfernt werden soll
     * @param username Name des Nutzers, der entfernt werden soll
     */
    public static Result<Integer> removePlayer(String host, String username) {
        Lobby lobby = null;
        for (Lobby lobbyElement: lobbies) {
            if (lobbyElement.host.equals(host)) {
                lobby = lobbyElement;
                break;
            }
        }

        if (lobby != null) {
            lobby.removePlayer(username);
            // TODO: Nötig?
            lobbies.remove(lobby);
            lobbies.add(lobby);

            return new Result<>(0);
        }

        return new Result<>("Lobby konnte nicht gefunden werden");
    }

    /**
     * Entfernt eine Lobby
     * @param host Name des Host der Lobby, die entfernt werden soll
     */
    public static Result<Integer> removeLobby(String host) {
        for (Lobby lobbyElement: lobbies) {
            if (lobbyElement.host.equals(host)) {
                lobbies.remove(lobbyElement);
                return new Result<>(0);
            }
        }

        return new Result<>("Lobby konnte nicht gefunden werden");
    }

    public static List<Lobby> getLobbies () {
        return lobbies;
    }

    public static Lobby getLobby(String host) {
        for (Lobby lobbyElement: lobbies) {
            if (lobbyElement.host.equals(host)) {
                return lobbyElement;
            }
        }

        return null;
    }
}