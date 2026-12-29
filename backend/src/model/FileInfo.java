package model;

public class FileInfo {

    private int id;

    // Unique file name stored on server
    private String fileName;

    // Original file name uploaded by user
    private String originalName;

    // Full path of stored file
    private String filePath;

    // MIME type (application/pdf, text/plain, image/png...)
    private String fileType;

    // File size in bytes
    private long fileSize;

    // Uploaded by
    private String owner;

    // ===========================
    // Getters and Setters
    // ===========================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

}