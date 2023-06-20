package de.sep.gruppe04.phase10client.rmi;

import de.sep.gruppe04.phase10shared.interfaces.ILobbies;
import de.sep.gruppe04.phase10shared.interfaces.ILobbyActions;
import de.sep.gruppe04.phase10shared.interfaces.ILogin;
import de.sep.gruppe04.phase10shared.interfaces.IQueue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class RMIConnectionTest {

    private static Naming namingMock;
    private static IQueue queueMock;
    private static ILogin loginMock;
    private static ILobbies lobbiesMock;
    private static ILobbyActions lobbyActionsMock;

    @BeforeAll
    public static void setup() {
        namingMock = mock(Naming.class);
        queueMock = mock(IQueue.class);
        loginMock = mock(ILogin.class);
        lobbiesMock = mock(ILobbies.class);
        lobbyActionsMock = mock(ILobbyActions.class);
    }

    @Test
    void connectToQueue() {
        try {
            when(namingMock.lookup("rmi://45.131.66.123/Queue")).thenReturn(queueMock);
            verify(namingMock).lookup(anyString());
            RMIConnection.connectToQueue();
        } catch (NotBoundException | MalformedURLException | RemoteException e) {
            fail("could not connect to queue");
        }
        //assertEquals("Queue", RMIConnection.connectToQueue());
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