package de.sep.gruppe04;

import de.sep.gruppe04.implementations.*;
import de.sep.gruppe04.phase10shared.interfaces.client.IListener;
import de.sep.gruppe04.phase10shared.interfaces.server.*;
import de.sep.gruppe04.phase10shared.objects.Lobby;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class Server {
    private static final int PORT = 1099;

    private static List<Lobby> lobbies;
    private static List<IListener> listeners;

    public Server() {
        super();
    }

    public static void main(String[] args) {
        try {
            IAccount accountStub = new Account();
            IGameRoom gameRoomStub = new GameRoom();
            IHostedLobby hostedLobbyStub = new HostedLobby();
            IJoinedLobby joinedLobbyStub = new JoinedLobby();
            ILobbies lobbiesStub = new Lobbies();
            ILogin loginStub = new Login();

            Registry registry = LocateRegistry.createRegistry(PORT);
            System.out.println("Server - main: Registry kreiert");

            // Registrierung der Dienste Datum und Account
            registry.bind("Account", accountStub);
            System.out.println("Server - main: Account registriert");
            registry.bind("GameRoom", gameRoomStub);
            System.out.println("Server - main: GameRoom registriert");
            registry.bind("HostedLobby", hostedLobbyStub);
            System.out.println("Server - main: HostedLobby registriert");
            registry.bind("JoinedLobby", joinedLobbyStub);
            System.out.println("Server - main: JoinedLobby registriert");
            registry.bind("Lobbies", lobbiesStub);
            System.out.println("Server - main: Lobbies registriert");
            registry.bind("Login", loginStub);
            System.out.println("Server - main: Login registriert");
        } catch (Exception e) {
            System.err.println("Server exception:");
            e.printStackTrace();
        }

        System.out.println("Server - main: Initialisierung abgeschlossen");
    }

    public void addLobby(Lobby lobby) {
        lobbies.add(lobby);
    }

    public void updateUsers(Lobby lobby) {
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

    public void removeLobby(Lobby lobby) {
        for (Lobby lobbyElement: lobbies) {
            if (lobbyElement.id == lobby.id) {
                lobbies.remove(lobbyElement);
                break;
            }
        }
    }

    public void addListener(IListener listener) {
        listeners.add(listener);
    }

    public void removeListener(IListener listener) {
        listeners.remove(listener);
    }
}