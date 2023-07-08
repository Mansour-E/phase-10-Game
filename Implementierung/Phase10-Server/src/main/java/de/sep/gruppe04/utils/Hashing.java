package de.sep.gruppe04.utils;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;

public class Hashing {
    private Hashing() {
        throw new IllegalStateException();
    }

    /**
     * Funktion, welche ein Passwort hashed
     *
     * @param password Passwort, welches gehashed werden soll
     * @return das gehashed Passwort als String
     */
    public static String hashPassword(String password) {
        Argon2 argon2 = Argon2Factory.create();

        return argon2.hash(10, 65536, 1, password.toCharArray());
    }

    /**
     * Funktion, die ein Passwort mit einem Hash vergleicht
     *
     * @param password Passwort, welches überprüft werden soll
     * @param hash     Der Hash, der dem Passwort entsprechen soll
     * @return True, falls Passwort dem Hash entspricht
     */
    public static boolean verifyPassword(String password, String hash) {
        Argon2 argon2 = Argon2Factory.create();

        return argon2.verify(hash, password.toCharArray());
    }
}
