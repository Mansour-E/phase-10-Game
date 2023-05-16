package de.sep.gruppe04;

import de.sep.gruppe04.implementierungen.Login;
import de.sep.gruppe04.phase10shared.interfaces.ILogin;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    private static final int PORT = 1099;

    public Server() {
        super();
    }

    public static void main(String[] args) {
        try {
            ILogin loginStub = new Login();

            Registry registry = LocateRegistry.createRegistry(PORT);
            System.out.println("Server - main: Registry kreiert");

            // Registrierung der Dienste Datum und Account
            registry.bind("Login", loginStub);
            System.out.println("Server - main: LogIn registriert");
        } catch (Exception e) {
            System.err.println("Server exception:");
            e.printStackTrace();
        }

        System.out.println("Server - main: Initialisierung abgeschlossen");
    }


}