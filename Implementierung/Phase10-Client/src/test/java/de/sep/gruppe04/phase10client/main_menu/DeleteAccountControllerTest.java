package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.IAccount;
import de.sep.gruppe04.phase10shared.interfaces.IQueue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class DeleteAccountControllerTest {

    private static RMIConnection rmiConnectionMock;
    private static App appMock;
    private static DeleteAccountController testDeleteAccountController;
    private static IAccount testIAccountStub;
    private static IQueue testIQueueStub;

    @BeforeAll
    public static void setup() {
        testIAccountStub = mock(IAccount.class);
        testIQueueStub = mock(IQueue.class);

        rmiConnectionMock = mock(RMIConnection.class);
        when(rmiConnectionMock.connectToAccount()).thenReturn(testIAccountStub);
        when(rmiConnectionMock.connectToQueue()).thenReturn(testIQueueStub);

        appMock = mock(App.class);
        when(appMock.getCurrentUser()).thenReturn("testUser");

        testDeleteAccountController = new DeleteAccountController();
    }

    @Test
    void initialize() {
        testDeleteAccountController.initialize();
        verify(rmiConnectionMock).connectToAccount();
    }

    @Test
    void onDeletePressed() {
    }

    @Test
    void onBackPressed() {
    }
}