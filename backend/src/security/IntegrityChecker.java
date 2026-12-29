package security;

public class IntegrityChecker {

    /**
     * Generates SHA-256 hash for the given data.
     */
    public static String generateHash(String data) {
        return HashUtil.hash(data);
    }

    /**
     * Verifies whether the given data matches the stored hash.
     */
    public static boolean verifyIntegrity(String data, String storedHash) {
        String currentHash = HashUtil.hash(data);
        return currentHash.equals(storedHash);
    }

    /**
     * Verifies integrity of two hash values.
     */
    public static boolean verifyHash(String originalHash, String currentHash) {
        return originalHash != null
                && originalHash.equals(currentHash);
    }

    /**
     * Prints integrity status.
     */
    public static void printIntegrityStatus(String data, String storedHash) {

        if (verifyIntegrity(data, storedHash)) {
            System.out.println("Integrity Check Passed.");
        } else {
            System.out.println("Integrity Check Failed.");
        }
    }
}