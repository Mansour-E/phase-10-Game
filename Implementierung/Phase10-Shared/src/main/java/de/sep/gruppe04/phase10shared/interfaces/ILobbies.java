package de.sep.gruppe04.phase10shared.interfaces;

import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ILobbies extends Remote {
    Result<Integer> join(String host, String username) throws RemoteException;

    Result<Lobby> createLobby(String username) throws RemoteException;

    Result<Lobby[]> getLobbies() throws RemoteException;
}
