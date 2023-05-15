package de.sep.gruppe04.phase10shared.schnittstellen;
// Interface Datum

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Date;

public interface Datum extends Remote {
    Date getTime() throws RemoteException;
}
