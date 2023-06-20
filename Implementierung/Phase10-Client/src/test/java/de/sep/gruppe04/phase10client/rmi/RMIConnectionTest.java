package de.sep.gruppe04.phase10client.rmi;

import de.sep.gruppe04.phase10shared.interfaces.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.rmi.Naming;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RMIConnectionTest {

    private static RMIConnection testRMI;
    @Mock
    private static Naming namingMock;
    private static IQueue queueMock;
    private static ILogin loginMock;
    private static ILobbies lobbiesMock;
    private static IAccount accountMock;
    private static ILobbyActions lobbyActionsMock;

    @BeforeAll
    public static void setup() {
        testRMI = new RMIConnection();
    }

    @Test
    void connectToQueue() {
        /**
        try {
            //when(namingMock.lookup("rmi://45.131.66.123/Queue")).thenReturn(queueMock);
            assertEquals(queueMock, testRMI.connectToQueue());
            //verify(namingMock).lookup("rmi://45.131.66.123/Queue");
        } catch (NotBoundException | MalformedURLException | RemoteException e) {
            fail("could not connect to queue");
        }
         **/
        assertEquals(queueMock, testRMI.connectToQueue());
    }

    @Test
    void connectToLogin() {
        assertEquals(loginMock, testRMI.connectToLogin());
    }

    @Test
    void connectToLobbies() {
        assertEquals(lobbiesMock, testRMI.connectToLobbies());
    }

    @Test
    void connectToAccount() {
        assertEquals(accountMock, testRMI.connectToAccount());
    }

    @Test
    void connectToLobby() {
        assertEquals(lobbyActionsMock, testRMI.connectToLobby());
    }
}