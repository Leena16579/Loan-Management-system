package com.loanmanagement.util;

import java.security.SecureRandom;
import java.security.GeneralSecurityException;
import java.util.Base64;
import java.security.MessageDigest;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    public static String hashPassword(String password)
            throws GeneralSecurityException {

        byte[] salt = new byte[SALT_LENGTH];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            ITERATIONS,
            KEY_LENGTH
        );

        try {
            SecretKeyFactory factory =
                SecretKeyFactory.getInstance(
                    "PBKDF2WithHmacSHA256"
                );

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return ITERATIONS + ":" +
                   Base64.getEncoder().encodeToString(salt) + ":" +
                   Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }

public static boolean verifyPassword(
        String password,
        String storedHash) throws GeneralSecurityException {

    String[] parts = storedHash.split(":");

    if (parts.length != 3) {
        return false;
    }

    int iterations = Integer.parseInt(parts[0]);

    byte[] salt = Base64.getDecoder().decode(parts[1]);
    byte[] originalHash = Base64.getDecoder().decode(parts[2]);

    PBEKeySpec spec = new PBEKeySpec(
        password.toCharArray(),
        salt,
        iterations,
        originalHash.length * 8
    );

    try {

        SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] enteredHash =
            factory.generateSecret(spec).getEncoded();

        return MessageDigest.isEqual(
            originalHash,
            enteredHash
        );

    } finally {
        spec.clearPassword();
    }
}

}
