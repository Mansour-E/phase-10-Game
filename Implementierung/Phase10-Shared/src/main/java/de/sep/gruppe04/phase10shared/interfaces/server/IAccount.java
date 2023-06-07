package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IAccount extends Remote {
    Result<Integer> delete (String username) throws RemoteException;

    Result<Integer> stats(String username) throws RemoteException;
}
