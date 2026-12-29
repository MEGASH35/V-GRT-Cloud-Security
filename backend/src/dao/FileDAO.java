package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.FileInfo;
import util.DBConnection;

public class FileDAO {

    // ===========================
    // Save File
    // ===========================

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean saveFile(FileInfo file) {

        String sql = "INSERT INTO files "
                + "(file_name, original_name, file_path, file_type, owner) "
                + "VALUES (?,?,?,?,?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, file.getFileName());
            ps.setString(2, file.getOriginalName());
            ps.setString(3, file.getFilePath());
            ps.setString(4, file.getFileType());
            ps.setString(5, file.getOwner());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // ===========================
    // Get File By ID
    // ===========================

    @SuppressWarnings("CallToPrintStackTrace")
    public FileInfo getFileById(int id) {

        String sql = "SELECT * FROM files WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    FileInfo file = new FileInfo();

                    file.setId(rs.getInt("id"));
                    file.setFileName(rs.getString("file_name"));
                    file.setOriginalName(rs.getString("original_name"));
                    file.setFilePath(rs.getString("file_path"));
                    file.setFileType(rs.getString("file_type"));
                    file.setOwner(rs.getString("owner"));

                    return file;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    // ===========================
    // Get All Files
    // ===========================

    @SuppressWarnings("CallToPrintStackTrace")
    public List<FileInfo> getAllFiles() {

        List<FileInfo> list = new ArrayList<>();

        String sql = "SELECT * FROM files ORDER BY id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                FileInfo file = new FileInfo();

                file.setId(rs.getInt("id"));
                file.setFileName(rs.getString("file_name"));
                file.setOriginalName(rs.getString("original_name"));
                file.setFilePath(rs.getString("file_path"));
                file.setFileType(rs.getString("file_type"));
                file.setOwner(rs.getString("owner"));

                list.add(file);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // ===========================
    // Update File
    // ===========================

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean updateFile(FileInfo file) {

        String sql = "UPDATE files SET "
                + "file_name=?, "
                + "original_name=?, "
                + "file_path=?, "
                + "file_type=?, "
                + "owner=? "
                + "WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, file.getFileName());
            ps.setString(2, file.getOriginalName());
            ps.setString(3, file.getFilePath());
            ps.setString(4, file.getFileType());
            ps.setString(5, file.getOwner());
            ps.setInt(6, file.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // ===========================
    // Delete File
    // ===========================

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean deleteFile(int id) {

        String sql = "DELETE FROM files WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

}