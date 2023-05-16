package de.sep.gruppe04.implementierungen;

import de.sep.gruppe04.phase10shared.interfaces.ILogin;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Login extends UnicastRemoteObject implements ILogin {
    public Login() throws RemoteException {
        // TODO: document why this constructor is empty
    }

    @Override
    public boolean login(String userName, String password) throws RemoteException {
        return false;
    }
}
