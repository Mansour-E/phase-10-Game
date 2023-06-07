package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IHostedLobby extends IJoinedLobby, Remote {
    Result<Integer> addBot(boolean hard) throws RemoteException;

    Result<Integer> kick(String username) throws RemoteException;

    void startGame() throws RemoteException;
}
