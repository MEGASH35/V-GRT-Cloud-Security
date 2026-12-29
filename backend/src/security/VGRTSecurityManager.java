package security;

public class VGRTSecurityManager {

    /**
     * Encrypt plain text using AES.
     */
    public static String encryptData(String data) {
        return AESUtil.encrypt(data);
    }

    /**
     * Decrypt encrypted text using AES.
     */
    public static String decryptData(String encryptedData) {
        return AESUtil.decrypt(encryptedData);
    }

    /**
     * Generate SHA-256 hash.
     */
    public static String generateHash(String data) {
        return HashUtil.hash(data);
    }

    /**
     * Verify data integrity.
     */
    public static boolean verifyIntegrity(String data, String hash) {
        return IntegrityChecker.verifyIntegrity(data, hash);
    }

    /**
     * Generate a random security key.
     */
    public static String generateSecurityKey() {
        return REAUtil.generateRandomKey(16);
    }

    /**
     * Evaluate user/file risk.
     */
    public static String evaluateRisk(int riskScore) {
        return REAUtil.evaluateRisk(riskScore);
    }

    /**
     * Decide whether access should be granted.
     */
    public static boolean allowAccess(int riskScore) {
        return REAUtil.allowAccess(riskScore);
    }

    /**
     * Display complete security report.
     */
    public static void printSecurityReport(String data, int riskScore) {

        String hash = generateHash(data);

        System.out.println("========== V-GRT SECURITY REPORT ==========");
        System.out.println("Original Data : " + data);

        String encrypted = encryptData(data);
        System.out.println("Encrypted     : " + encrypted);

        String decrypted = decryptData(encrypted);
        System.out.println("Decrypted     : " + decrypted);

        System.out.println("SHA-256 Hash  : " + hash);

        System.out.println("Integrity     : "
                + (verifyIntegrity(data, hash) ? "PASSED" : "FAILED"));

        System.out.println("Security Key  : "
                + generateSecurityKey());

        System.out.println("Risk Score    : " + riskScore);

        System.out.println("Risk Level    : "
                + evaluateRisk(riskScore));

        System.out.println("Access        : "
                + (allowAccess(riskScore) ? "GRANTED" : "DENIED"));

        System.out.println("===========================================");
    }
}