package de.sep.gruppe04.phase10shared.interfaces.server;

import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ILogin extends Remote {
    Result login(String username, String password) throws RemoteException;

    Result registerUser(String username, String password) throws RemoteException;
}
