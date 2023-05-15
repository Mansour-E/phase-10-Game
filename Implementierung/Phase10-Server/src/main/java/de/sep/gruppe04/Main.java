package de.sep.gruppe04;

import de.sep.gruppe04.phase10shared.schnittstellen.Account;
import de.sep.gruppe04.phase10shared.schnittstellen.Datum;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;

public class Main implements Datum, Account {
    // Zustand von Account
    int balance = 0; // Anfangskontostand = 0

    public Main() {
        super();
    }

    @Override
    public int deposit(int x) throws RemoteException {
        System.out.println("Account: deposit aufgerufen");
        balance += x;
        return balance;
    }

    @Override
    public int withdraw(int x) throws RemoteException {
        System.out.println("Account: withdraw aufgerufen");
        balance -= x;
        return balance;
    }

    @Override
    public Date getTime() throws RemoteException {
        System.out.println("Datum: getTime aufgerufen");
        return new Date();
    }

    public static void main(String[] args) {
        try {
            // Remote Objects exportieren, um sie für eingehende Aufrufe
            // bereitzustellen; Kreierung von Servicethreads mit den
            // Objektreferenzen "obj1" und "obj2" und anonymen
            // Portnummern (2. Parameter = 0) (falls der Server hinter
            // einer Firewall platziert ist, kann es sinnvoll sein, diese
            // Portnummern fest einzustellen)
            Main obj1 = new Main();
            Datum stub1 = (Datum) UnicastRemoteObject.exportObject(obj1, 0);
            System.out.println("RMIServer - main: Datum exportiert");

            Main obj2 = new Main();
            Account stub2 = (Account) UnicastRemoteObject.exportObject(obj2, 0);
            System.out.println("RMIServer - main: Account exportiert");

            // Erzeugung des rmiRegistry-Dienstes auf dem lokalen Host
            // Default Port: 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMIServer - main: Registry kreiert");

            // Registrierung der Dienste Datum und Account
            registry.bind("Datum", stub1);
            System.out.println("RMIServer - main: Datum registriert");
            registry.bind("Account", stub2);
            System.out.println("RMIServer - main: Account registriert");
        } catch (Exception e) {
            System.err.println("RMIServer exception:");
            e.printStackTrace();
        }

        // main terminiert; die JVM existiert weiter, mit den
        // Threads zur Verwaltung der exportierten Objekte
        // sowie registry
        System.out.println("RMIServer - main: Terminierung");
    }
}