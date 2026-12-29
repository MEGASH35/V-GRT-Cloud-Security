package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBConnection;

public class CloudProviderDAO {

    @SuppressWarnings("CallToPrintStackTrace")
    public int getTotalFiles() {

        String sql =
                "SELECT COUNT(*) FROM files";

        try (
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery()
        ) {

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public int getApprovedClients() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM access_requests " +
                "WHERE request_status='Approved'";

        try (
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery()
        ) {

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public int getPendingRequests() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM access_requests " +
                "WHERE request_status='Pending'";

        try (
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery()
        ) {

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public int getRejectedRequests() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM access_requests " +
                "WHERE request_status='Rejected'";

        try (
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery()
        ) {

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
}