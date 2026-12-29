package service;

import java.util.List;

import dao.FileDAO;
import model.FileInfo;
import security.AESUtil;
import security.HashUtil;
import security.IntegrityChecker;

public class FileService {

    private final FileDAO fileDAO;

    public FileService() {
        fileDAO = new FileDAO();
    }

    // Save File
    public boolean saveFile(FileInfo file) {
        return fileDAO.saveFile(file);
    }

    // Get File by ID
   public FileInfo getFileById(int id) {

    return fileDAO.getFileById(id);
}

    // Get All Files
    public List<FileInfo> getAllFiles() {
        return fileDAO.getAllFiles();
    }

    // Update File
    public boolean updateFile(FileInfo file) {
        return fileDAO.updateFile(file);
    }

    // Delete File
    public boolean deleteFile(int id) {
        return fileDAO.deleteFile(id);
    }

    // Encrypt File Content
    public String encryptContent(String content) {
        return AESUtil.encrypt(content);
    }

    // Decrypt File Content
    public String decryptContent(String encryptedContent) {
        return AESUtil.decrypt(encryptedContent);
    }

    // Generate SHA-256 Hash
    public String generateHash(String content) {
        return HashUtil.hash(content);
    }

    // Verify Integrity
    public boolean verifyIntegrity(String content, String storedHash) {
        return IntegrityChecker.verifyIntegrity(content, storedHash);
    }
}