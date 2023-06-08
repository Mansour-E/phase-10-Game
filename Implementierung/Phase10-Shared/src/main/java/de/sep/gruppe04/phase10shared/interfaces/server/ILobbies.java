package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.Lobby;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ILobbies extends Remote {
    Result<Integer> join(int lobbyId, String username) throws RemoteException;

    Result<Integer> createLobby(String username) throws RemoteException;

    Lobby[] getLobbies() throws RemoteException;
}
