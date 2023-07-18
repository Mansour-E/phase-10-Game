package de.sep.gruppe04;

import de.sep.gruppe04.implementations.*;
import de.sep.gruppe04.objects.Bot;
import de.sep.gruppe04.objects.HumanPlayer;
import de.sep.gruppe04.objects.Player;
import de.sep.gruppe04.objects.ServerGameRoom;
import de.sep.gruppe04.phase10shared.annotations.ExcludeFromCoverage;
import de.sep.gruppe04.phase10shared.interfaces.*;
import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.LobbyPlayer;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.utils.Logger;

import java.net.MalformedURLException;
import java.rmi.AlreadyBoundException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

public class Server {
    private static final List<ServerGameRoom> gameRooms = new ArrayList<>();
    private static List<Lobby> lobbies = new ArrayList<>();

    @ExcludeFromCoverage
    public static void main(String[] args) {
        Logger.createLogFile();

        initializeRMI();
        startRMI();
    }

    /**
     * Erstellt den RMI Server
     */
    @ExcludeFromCoverage
    private static void initializeRMI() {
        String methodSource = "Server - initializeRMI";

        System.setProperty("java.rmi.server.hostname", "45.131.66.123"); //45.131.66.123

        try {
            LocateRegistry.createRegistry(Registry.REGISTRY_PORT);
            Logger.log(Level.INFO, methodSource, "Registry kreiert");
        } catch (RemoteException exception) {
            Logger.log(Level.WARNING, methodSource, "Server exception:\n " + exception);
        }

        System.gc();
    }

    /**
     * Startet den RMI Server
     */
    @ExcludeFromCoverage
    private static void startRMI() {
        String methodSource = "Server - startRMI";

        Logger.log(Level.INFO, methodSource, "RMI Server wird gestartet");

        try {
            // Erstelle Stubs
            IQueue queueStub = (IQueue) UnicastRemoteObject.exportObject(new Queue(), 0);
            IAccount accountStub = (IAccount) UnicastRemoteObject.exportObject(new Account(), 0);
            IGameRoom gameRoomStub = (IGameRoom) UnicastRemoteObject.exportObject(new GameRoom(), 0);
            ILobbyActions lobbyStub = (ILobbyActions) UnicastRemoteObject.exportObject(new LobbyActions(), 0);
            ILobbies lobbiesStub = (ILobbies) UnicastRemoteObject.exportObject(new Lobbies(), 0);
            ILogin loginStub = (ILogin) UnicastRemoteObject.exportObject(new Login(), 0);

            // Registrierung der Dienste
            Naming.bind("Queue", queueStub);
            Logger.log(Level.INFO, methodSource, "Queue registriert");
            Naming.bind("Account", accountStub);
            Logger.log(Level.INFO, methodSource, "Account registriert");
            Naming.bind("GameRoom", gameRoomStub);
            Logger.log(Level.INFO, methodSource, "GameRoom registriert");
            Naming.bind("Lobby", lobbyStub);
            Logger.log(Level.INFO, methodSource, "Lobby registriert");
            Naming.bind("Lobbies", lobbiesStub);
            Logger.log(Level.INFO, methodSource, "Lobbies registriert");
            Naming.bind("Login", loginStub);
            Logger.log(Level.INFO, methodSource, "Login registriert");

            Logger.log(Level.INFO, methodSource, "Server gestartet");

        } catch (MalformedURLException | RemoteException | AlreadyBoundException exception) {
            Logger.log(Level.WARNING, methodSource, "Server exception:\n " + exception);
        }
    }

    /**
     * Fügt eine neue Lobby hinzu
     *
     * @param lobby Lobby, die hinzugefügt wird
     */
    public static void addLobby(Lobby lobby) {
        String methodSource = "Server - addLobby";

        lobbies.add(lobby);
        Logger.log(Level.INFO, methodSource, "Lobby von \"" + lobby.host + "\" hinzugefügt");
    }

    /**
     * Entfernt eine Lobby
     *
     * @param host Name des Host der Lobby, die entfernt werden soll
     */
    public static Result<Integer> removeLobby(String host) {
        String methodSource = "Server - removeLobby";

        for (Lobby lobbyElement : lobbies) {
            if (lobbyElement.host.equals(host)) {
                lobbies.remove(lobbyElement);
                Logger.log(Level.INFO, methodSource, "Lobby von \"" + host + "\" entfernt");
                return new Result<>(0);
            }
        }

        Logger.log(Level.INFO, methodSource, "Lobby von \"" + host + "\" konnte nicht gefunden werden");
        return new Result<>("Lobby konnte nicht gefunden werden");
    }

    /**
     * Fügt einen Spieler einer Lobby hinzu
     *
     * @param host   Host der Lobby, der der Spieler hinzugefügt werden soll
     * @param player Spieler, der hinzugefügt werden soll
     */
    public static Result<Integer> addPlayer(String host, LobbyPlayer player) {
        String methodSource = "Server - addPlayer";

        for (Lobby lobby : lobbies) {
            if (lobby.host.equals(host)) {
                lobby.addPlayer(player.username(), player.isBot(), player.isHard());
                Logger.log(Level.INFO, methodSource, "Spieler \"" + player.username() + "\" zur Lobby von \"" + host + "\" hinzugefügt");
                return new Result<>(0);
            }
        }

        Logger.log(Level.INFO, methodSource, "Lobby von \"" + host + "\" konnte nicht gefunden werden");
        return new Result<>("Lobby konnte nicht gefunden werden");
    }

    /**
     * Entfernt einen Spieler aus einer Lobby
     *
     * @param host     Host der Lobby, aus der der Spieler entfernt werden soll
     * @param username Name des Nutzers, der entfernt werden soll
     */
    public static Result<Integer> removePlayer(String host, String username) {
        String methodSource = "Server - removePlayer";

        for (Lobby lobby : lobbies) {
            if (lobby.host.equals(host)) {
                lobby.removePlayer(username);
                Logger.log(Level.INFO, methodSource, "Spieler \"" + username + "\" aus der Lobby von \"" + host + "\" entfernt");
                return new Result<>(0);
            }
        }

        Logger.log(Level.INFO, methodSource, "Lobby von \"" + host + "\" konnte nicht gefunden werden");
        return new Result<>("Lobby konnte nicht gefunden werden");
    }

    /**
     * Gibt alle offenen Lobbies aus
     *
     * @return Alle offenen Lobbies als Liste
     */
    public static List<Lobby> getLobbies() {
        return lobbies;
    }

    /**
     * Gibt eine Lobby für einen Host aus
     *
     * @param host Der Name des Hosts dem die Lobby gehört
     * @return Die Lobby des Hosts (null, falls Host keine Lobby hat)
     */
    public static Lobby getLobby(String host) {
        String methodSource = "Server - getLobby";

        for (Lobby lobbyElement : lobbies) {
            if (lobbyElement.host.equals(host)) {
                return lobbyElement;
            }
        }

        Logger.log(Level.INFO, methodSource, "Lobby von \"" + host + "\" konnte nicht gefunden werden");
        return null;
    }

    /**
     * Setzt die Liste der offenen Lobbies zurück.
     * Aktuell nur für Testzwecke.
     */
    public static void resetLobbies() {
        lobbies = new ArrayList<>();
    }

    /**
     * Erstellt einen neuen Spielraum anhand einer gegebenen Lobby
     *
     * @param lobby Die Lobby die zu einem Spielraum konvertiert werden soll
     */
    public static void createGameRoomFromLobby(Lobby lobby) {
        String methodSource = "Server - createGameRoomFromLobby";

        for (ServerGameRoom gameRoom : gameRooms) {
            if (gameRoom.host.equals(lobby.host)) {
                gameRooms.remove(gameRoom);
                break;
            }
        }

        ServerGameRoom gameRoom = new ServerGameRoom(lobby.host, convertLobbyPlayersToGameRoomPlayers(lobby.getPlayer()));

        gameRooms.add(gameRoom);
        removeLobby(lobby.host);

        Logger.log(Level.INFO, methodSource, "GameRoom von \"" + gameRoom.host + "\" hinzugefügt");
    }

    /**
     * Gibt einen Spielraum für einen Host aus
     *
     * @param host Der Name des Hosts dem der Spielraum gehört
     * @return Der Spielraum des Hosts (null, falls Host keinen Spielraum hat)
     */
    public static ServerGameRoom getGameRoom(String host) {
        String methodSource = "Server - getGameRoom";

        for (ServerGameRoom gameRoom : gameRooms) {
            if (gameRoom.host.equals(host)) {
                return gameRoom;
            }
        }

        Logger.log(Level.INFO, methodSource, "GameRoom von \"" + host + "\" konnte nicht gefunden werden");
        return null;
    }

    /**
     * Entfernt einen GameRoom
     *
     * @param host ame des Host des GameRooms, welcher entfernt werden soll
     */
    public static void removeGameRoom(String host) {
        String methodSource = "Server - removeLobby";

        for (ServerGameRoom gameRoom : gameRooms) {
            if (gameRoom.host.equals(host)) {
                gameRooms.remove(gameRoom);
                Logger.log(Level.INFO, methodSource, "GameRoom von \"" + host + "\" entfernt");
                break;
            }
        }

        Logger.log(Level.INFO, methodSource, "GameRoom von \"" + host + "\" konnte nicht gefunden werden");
    }

    /**
     * Konvertiert eine Liste von Spielern einer Lobby zu einer Liste von Spielern eines Spielraums
     *
     * @param lobbyPlayers Die Liste der Lobby-Spieler
     * @return Eine Liste mit Spielraum-Spielern
     */
    private static List<Player> convertLobbyPlayersToGameRoomPlayers(List<LobbyPlayer> lobbyPlayers) {
        List<Player> players = new ArrayList<>();

        for (LobbyPlayer lobbyPlayer : lobbyPlayers) {
            if (lobbyPlayer.isBot()) {
                players.add(new Bot(lobbyPlayer.username(), lobbyPlayer.isHard()));
            } else {
                players.add(new HumanPlayer(lobbyPlayer.username()));
            }
        }

        return players;
    }
}