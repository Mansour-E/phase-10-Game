package de.sep.gruppe04.phase10client.rmi;

import de.sep.gruppe04.implementations.*;
import de.sep.gruppe04.phase10shared.interfaces.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class RMIConnectionTest {

    @BeforeAll
    public static void setup() {
        System.setProperty("java.rmi.server.hostname", "127.0.0.1");

        try {
            LocateRegistry.createRegistry(Registry.REGISTRY_PORT);
        } catch (RemoteException exception) {
            fail("TestServer setup error");
        }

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
            Naming.rebind("Account", accountStub);
            Naming.rebind("GameRoom", gameRoomStub);
            Naming.rebind("Lobby", lobbyStub);
            Naming.rebind("Lobbies", lobbiesStub);
            Naming.rebind("Login", loginStub);

        } catch (MalformedURLException | RemoteException exception) {
            fail("TestServer start error");
        }
    }

    @Test
    void connectToQueue() {
        assertEquals("Queue", RMIConnection.connectToQueue());
    }

    @Test
    void connectToLogin() {
    }

    @Test
    void connectToLobbies() {
    }

    @Test
    void connectToAccount() {
    }

    @Test
    void connectToLobby() {
    }
}