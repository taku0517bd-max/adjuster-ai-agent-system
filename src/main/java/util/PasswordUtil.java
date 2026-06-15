package util;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERATIONS = 120000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private PasswordUtil() {
    }

    public static String hashPassword(String password) {
        byte[] salt = new byte[SALT_LENGTH];
        new SecureRandom().nextBytes(salt);

        byte[] hash = createHash(password.toCharArray(), salt);

        return Base64.getEncoder().encodeToString(salt)
                + ":"
                + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verifyPassword(
            String password,
            String storedPasswordHash) {

        if (password == null
                || storedPasswordHash == null
                || !storedPasswordHash.contains(":")) {
            return false;
        }

        String[] parts = storedPasswordHash.split(":", 2);

        byte[] salt = Base64.getDecoder().decode(parts[0]);
        byte[] storedHash = Base64.getDecoder().decode(parts[1]);
        byte[] inputHash = createHash(password.toCharArray(), salt);

        if (storedHash.length != inputHash.length) {
            return false;
        }

        int difference = 0;

        for (int i = 0; i < storedHash.length; i++) {
            difference |= storedHash[i] ^ inputHash[i];
        }

        return difference == 0;
    }

    private static byte[] createHash(char[] password, byte[] salt) {
        PBEKeySpec spec =
                new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH);

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            return factory.generateSecret(spec).getEncoded();

        } catch (NoSuchAlgorithmException
                | InvalidKeySpecException e) {

            throw new IllegalStateException(
                    "パスワードのハッシュ化に失敗しました。", e);

        } finally {
            spec.clearPassword();
        }
    }

    public static void main(String[] args) {
        String passwordHash = hashPassword("admin123");
        System.out.println(passwordHash);
    }
}