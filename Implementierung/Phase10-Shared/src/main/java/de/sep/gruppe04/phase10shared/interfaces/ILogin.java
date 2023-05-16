package de.sep.gruppe04.phase10shared.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ILogin extends Remote {
    boolean login(String userName, String password) throws RemoteException;
}
