package util;

import java.util.Base64;

import javax.crypto.SecretKey;

public class KeyGenerator {

    private KeyGenerator() {
        // Prevent object creation
    }

    /**
     * Generate a 128-bit AES SecretKey
     */
    public static SecretKey generateKey() throws Exception {

        javax.crypto.KeyGenerator generator = javax.crypto.KeyGenerator.getInstance("AES");
        generator.init(128);

        return generator.generateKey();
    }

    /**
     * Generate AES Key as Base64 String
     */
    public static String generateAESKey() {

        try {

            SecretKey key = generateKey();

            return Base64.getEncoder().encodeToString(key.getEncoded());

        } catch (Exception e) {

            System.err.println("Error generating AES key: " + e.getMessage());

            return null;
        }
    }
}