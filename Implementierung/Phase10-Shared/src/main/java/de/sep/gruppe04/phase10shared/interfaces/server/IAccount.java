package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IAccount extends Remote {
    Result delete (String username) throws RemoteException;

    Result stats(String username) throws RemoteException;
}
