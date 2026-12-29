package service;

import security.AESUtil;
import security.HashUtil;
import security.IntegrityChecker;
import security.REAUtil;
import security.VGRTSecurityManager;

public class SecurityService {

    // Encrypt Data
    public String encrypt(String plainText) {
        return AESUtil.encrypt(plainText);
    }

    // Decrypt Data
    public String decrypt(String encryptedText) {
        return AESUtil.decrypt(encryptedText);
    }

    // Generate SHA-256 Hash
    public String generateHash(String data) {
        return HashUtil.hash(data);
    }

    // Verify Data Integrity
    public boolean verifyIntegrity(String data, String storedHash) {
        return IntegrityChecker.verifyIntegrity(data, storedHash);
    }

    // Generate Security Key
    public String generateSecurityKey() {
        return REAUtil.generateRandomKey(16);
    }

    // Evaluate Risk
    public String evaluateRisk(int riskScore) {
        return REAUtil.evaluateRisk(riskScore);
    }

    // Check Access Permission
    public boolean allowAccess(int riskScore) {
        return REAUtil.allowAccess(riskScore);
    }

    // Encrypt + Hash
    public String encryptAndHash(String plainText) {

        String encrypted = encrypt(plainText);
        String hash = generateHash(plainText);

        return "Encrypted Data : " + encrypted
                + "\nHash : " + hash;
    }

    // Complete Security Report
    public void printSecurityReport(String data, int riskScore) {
        VGRTSecurityManager.printSecurityReport(data, riskScore);
    }
}