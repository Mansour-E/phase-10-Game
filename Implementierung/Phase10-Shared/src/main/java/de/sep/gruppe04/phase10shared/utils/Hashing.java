package de.sep.gruppe04.phase10shared.utils;

import de.sep.gruppe04.phase10shared.objects.Error;
import de.sep.gruppe04.phase10shared.objects.Result;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Base64;

public class Hashing {
    private Hashing() {
        throw new IllegalStateException();
    }

    /**
     *
     * @param password password to be hashed
     * @return hashed password
     */
    public static Result hashPassword(String password) {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536, 128);

        try {
            SecretKeyFactory f = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            byte[] hash = f.generateSecret(spec).getEncoded();
            Base64.Encoder enc = Base64.getEncoder();

            return new Result(enc.encodeToString(hash));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException exception) {
            return new Result(new Error(exception, "Da ist ein Fehler beim verschlüsseln des Passworts aufgetreten. Bitte starte das Spiel neu."));
        }
    }
}
