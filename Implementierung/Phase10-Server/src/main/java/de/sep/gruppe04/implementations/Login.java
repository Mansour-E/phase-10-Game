package de.sep.gruppe04.implementations;

import de.sep.gruppe04.database.DBPlayerManager;
import de.sep.gruppe04.phase10shared.exeptions.LoginException;
import de.sep.gruppe04.phase10shared.interfaces.server.ILogin;
import de.sep.gruppe04.phase10shared.objects.Error;
import de.sep.gruppe04.phase10shared.objects.Result;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Login extends UnicastRemoteObject implements ILogin {
    public Login() throws RemoteException {
        // TODO: document why this constructor is empty
    }

    @Override
    public Result login(String username, String password) throws RemoteException {
        if (DBPlayerManager.verifyPassword(username, password)) {
            return new Result("Login erfolgreich");
        } else {
            return new Result(new Error(new LoginException(), "Der Nutzername oder das Passwort sind falsch"));
        }
    }

    @Override
    public Result registerUser(String username, String password) throws RemoteException {
        return DBPlayerManager.registerNewUser(username, password);
    }
}
