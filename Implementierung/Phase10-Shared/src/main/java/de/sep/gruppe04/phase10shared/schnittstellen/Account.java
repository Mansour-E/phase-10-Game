package de.sep.gruppe04.phase10shared.schnittstellen;
// Interface Account

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Account extends Remote {

    int deposit(int x) throws RemoteException;

    int withdraw(int x) throws RemoteException;
}
