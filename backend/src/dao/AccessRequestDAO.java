package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.AccessRequest;
import util.DBConnection;

public class AccessRequestDAO {

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean saveRequest(AccessRequest request) {

        String sql =
            "INSERT INTO access_requests " +
            "(username, user_email, file_id, request_status) " +
            "VALUES (?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, request.getUsername());
            ps.setString(2, request.getUserEmail());
            ps.setInt(3, request.getFileId());
            ps.setString(4, request.getRequestStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean approveRequest(int requestId) {

        String sql =
            "UPDATE access_requests " +
            "SET request_status='Approved' " +
            "WHERE id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, requestId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean rejectRequest(int requestId) {

        String sql =
            "UPDATE access_requests " +
            "SET request_status='Rejected' " +
            "WHERE id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, requestId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public AccessRequest getRequestById(int requestId) {

        String sql =
            "SELECT * FROM access_requests " +
            "WHERE id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, requestId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                AccessRequest request =
                    new AccessRequest();

                request.setId(rs.getInt("id"));
                request.setUsername(rs.getString("username"));
                request.setUserEmail(rs.getString("user_email"));
                request.setFileId(rs.getInt("file_id"));
                request.setRequestStatus(
                    rs.getString("request_status")
                );

                return request;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean isApproved(int fileId) {

        String sql =
            "SELECT * FROM access_requests " +
            "WHERE file_id=? " +
            "AND request_status='Approved'";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, fileId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public boolean deleteRequestByFileId(int fileId) {

        String sql =
            "DELETE FROM access_requests " +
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

    @SuppressWarnings("CallToPrintStackTrace")
    public List<AccessRequest> getAllRequests() {

        List<AccessRequest> list =
            new ArrayList<>();

        String sql =
            "SELECT * FROM access_requests " +
            "ORDER BY id DESC";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                AccessRequest request =
                    new AccessRequest();

                request.setId(rs.getInt("id"));
                request.setUsername(rs.getString("username"));
                request.setUserEmail(rs.getString("user_email"));
                request.setFileId(rs.getInt("file_id"));
                request.setRequestStatus(
                    rs.getString("request_status")
                );

                list.add(request);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}