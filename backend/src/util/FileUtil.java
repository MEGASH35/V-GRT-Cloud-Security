package util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class FileUtil {

    // Create directory if it doesn't exist
    public static boolean createDirectory(String path) {
        File dir = new File(path);

        if (!dir.exists()) {
            return dir.mkdirs();
        }

        return true;
    }

    // Copy file
    public static boolean copyFile(String source, String destination) {

        try {
            Files.copy(
                    new File(source).toPath(),
                    new File(destination).toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

            return true;

        } catch (IOException e) {
            System.err.println("Copy Error: " + e.getMessage());
            return false;
        }
    }

    // Delete file
    public static boolean deleteFile(String path) {

        File file = new File(path);

        if (file.exists()) {
            return file.delete();
        }

        return false;
    }

    // Check file exists
    public static boolean fileExists(String path) {
        return new File(path).exists();
    }

    // Write text into file
    public static boolean writeFile(String path, String data) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

            writer.write(data);
            return true;

        } catch (IOException e) {
            System.err.println("Write Error: " + e.getMessage());
            return false;
        }
    }

    // Read entire file
    public static String readFile(String path) {

        StringBuilder builder = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = reader.readLine()) != null) {
                builder.append(line).append(System.lineSeparator());
            }

        } catch (IOException e) {
            System.err.println("Read Error: " + e.getMessage());
        }

        return builder.toString();
    }

    // Get file size in bytes
    public static long getFileSize(String path) {

        File file = new File(path);

        if (file.exists()) {
            return file.length();
        }

        return 0;
    }

    // Copy binary file
    public static boolean copyBinaryFile(String source, String destination) {

        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(destination)) {

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            return true;

        } catch (IOException e) {
            System.err.println("Binary Copy Error: " + e.getMessage());
            return false;
        }
    }

    // Get file extension
    public static String getExtension(String filename) {

        int index = filename.lastIndexOf('.');

        if (index == -1) {
            return "";
        }

        return filename.substring(index + 1);
    }

    // Get filename without extension
    public static String getFileNameWithoutExtension(String filename) {

        int index = filename.lastIndexOf('.');

        if (index == -1) {
            return filename;
        }

        return filename.substring(0, index);
    }

    // Rename file
    public static boolean renameFile(String oldPath, String newPath) {

        File oldFile = new File(oldPath);
        File newFile = new File(newPath);

        return oldFile.renameTo(newFile);
    }

    // Get readable file size
    public static String readableFileSize(long size) {

        if (size <= 0)
            return "0 B";

        String[] units = {"B", "KB", "MB", "GB", "TB"};

        int digitGroups = (int) (Math.log10(size) / Math.log10(1024));

        return String.format("%.2f %s",
                size / Math.pow(1024, digitGroups),
                units[digitGroups]);
    }

    // Prevent object creation
    private FileUtil() {
    }
}