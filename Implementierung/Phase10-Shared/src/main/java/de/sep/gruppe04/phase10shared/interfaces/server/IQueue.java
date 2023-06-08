package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.queue.QueueMessage;
import de.sep.gruppe04.phase10shared.objects.queue.QueueMessageType;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IQueue extends Remote {
    void create(String username) throws RemoteException;

    void updateType(String username, QueueMessageType type) throws RemoteException;

    QueueMessage<?>[] listen(String username) throws RemoteException;

    void destroy(String username) throws RemoteException;

}
