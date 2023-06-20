package de.sep.gruppe04.phase10client.main_menu;

import de.sep.gruppe04.phase10client.App;
import de.sep.gruppe04.phase10client.rmi.RMIConnection;
import de.sep.gruppe04.phase10shared.interfaces.IAccount;
import de.sep.gruppe04.phase10shared.interfaces.IQueue;
import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.rmi.RemoteException;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mockStatic;

class DeleteAccountControllerTest {

    private static MockedStatic<RMIConnection> rmiConnectionMock;
    private static MockedStatic<App> appMock;
    private static DeleteAccountController testDeleteAccountController;
    private static IAccount testIAccountStub;
    private static IQueue testIQueueStub;

    @BeforeAll
    public static void setup() {
        testIAccountStub = new IAccount() {
            @Override
            public boolean delete(String username) throws RemoteException {
                if (username == "testUser") {
                    return true;
                }
                else
                    return false;
            }

            @Override
            public Result<Stat> stats(String username) throws RemoteException {
                return null;
            }
        };

        testIQueueStub = new IQueue() {
            @Override
            public void create(String username) throws RemoteException {

            }

            @Override
            public void updateType(String username, QueueMessageType type) throws RemoteException {

            }

            @Override
            public QueueMessage<?>[] listen(String username) throws RemoteException {
                return new QueueMessage[0];
            }

            @Override
            public void destroy(String username) throws RemoteException {

            }
        };

        rmiConnectionMock = mockStatic(RMIConnection.class);
        rmiConnectionMock.when(() -> RMIConnection.connectToAccount()).thenReturn(testIAccountStub);
        rmiConnectionMock.when(() -> RMIConnection.connectToQueue()).thenReturn(testIQueueStub);

        appMock = mockStatic(App.class);
        appMock.when(() -> App.getCurrentUser()).thenReturn("testUser");

        testDeleteAccountController = new DeleteAccountController();
    }

    @Test
    void initialize() {
        testDeleteAccountController.initialize();
        testDeleteAccountController.onDeletePressed();
        assertTrue(true);
    }

    @Test
    void onDeletePressed() {
    }

    @Test
    void onBackPressed() {
    }
}