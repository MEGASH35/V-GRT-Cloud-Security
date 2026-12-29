package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import util.DBConnection;

public class CloudLogDAO {

    @SuppressWarnings("CallToPrintStackTrace")
    public void addLog(
            String action,
            String description) {

        String sql =
            "INSERT INTO cloud_logs" +
            "(action, description) " +
            "VALUES (?, ?)";

        try (
            Connection con =
                DBConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setString(1, action);
            ps.setString(2, description);

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}