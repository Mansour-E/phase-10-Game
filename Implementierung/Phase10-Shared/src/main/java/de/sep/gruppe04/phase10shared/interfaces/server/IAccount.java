package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.Result;
import de.sep.gruppe04.phase10shared.objects.Stat;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IAccount extends Remote {
    boolean delete (String username) throws RemoteException;

    Result<Stat> stats(String username) throws RemoteException;
}
