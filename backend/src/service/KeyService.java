package service;

import dao.KeyDAO;
import model.SecurityKey;
import security.REAUtil;

public class KeyService {

    private final KeyDAO keyDAO;

    public KeyService() {
        keyDAO = new KeyDAO();
    }

    // Save Security Key
    public boolean saveKey(SecurityKey key) {
        return keyDAO.saveKey(key);
    }

    // Generate 16-character Security Key
    public String generateSecurityKey() {
        return REAUtil.generateRandomKey(16);
    }

    // Create and Save Key for a File
    public boolean generateAndSaveKey(int fileId) {

        String secretKey = generateSecurityKey();

        SecurityKey key = new SecurityKey();
        key.setFileId(fileId);
        key.setSecretKey(secretKey);

        return keyDAO.saveKey(key);
    }

    // Generate Custom Length Key
    public String generateCustomKey(int length) {
        return REAUtil.generateRandomKey(length);
    }

    // Validate Key
    public boolean validateKey(String key) {

        return key != null
                && !key.trim().isEmpty()
                && key.length() >= 16;
    }
}