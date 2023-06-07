package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.interfaces.client.ILobbyListener;
import de.sep.gruppe04.phase10shared.objects.Message;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IJoinedLobby extends Remote {
    void register(ILobbyListener listener) throws RemoteException;

    Result<Integer> leave(String username) throws RemoteException;

    Result<Integer> sendMessage(Message message) throws RemoteException;
}
