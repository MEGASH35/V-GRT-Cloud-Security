package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.SecurityKey;
import util.DBConnection;

public class KeyDAO {

    /*====================================
            SAVE KEY
    ====================================*/
    @SuppressWarnings("CallToPrintStackTrace")
    public boolean saveKey(SecurityKey key) {

        String sql =
            "INSERT INTO security_keys(file_id, secret_key) " +
            "VALUES(?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, key.getFileId());
            ps.setString(2, key.getSecretKey());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    /*====================================
            GET KEY BY FILE ID
    ====================================*/
    @SuppressWarnings("CallToPrintStackTrace")
    public String getKeyByFileId(int fileId) {

        String sql =
            "SELECT secret_key " +
            "FROM security_keys " +
            "WHERE file_id=? " +
            "ORDER BY id DESC LIMIT 1";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, fileId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getString("secret_key");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    /*====================================
            GET COMPLETE KEY RECORD
    ====================================*/
    @SuppressWarnings("CallToPrintStackTrace")
    public SecurityKey getSecurityKey(int fileId) {

        String sql =
            "SELECT * FROM security_keys " +
            "WHERE file_id=? " +
            "ORDER BY id DESC LIMIT 1";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, fileId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                SecurityKey key =
                    new SecurityKey();

                key.setId(
                    rs.getInt("id"));

                key.setFileId(
                    rs.getInt("file_id"));

                key.setSecretKey(
                    rs.getString("secret_key"));

                return key;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    /*====================================
            DELETE KEY
    ====================================*/
    @SuppressWarnings("CallToPrintStackTrace")
    public boolean deleteKey(int fileId) {

        String sql =
            "DELETE FROM security_keys " +
            "WHERE file_id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, fileId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}