package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.interfaces.client.IOpenLobbiesListener;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ILobbies extends Remote {
    void register(IOpenLobbiesListener listener) throws RemoteException;

    void delist(IOpenLobbiesListener listener) throws RemoteException;

    Result<Integer> join(int lobbyId, String username) throws RemoteException;

    Result<Integer> createLobby(String username) throws RemoteException;
}
