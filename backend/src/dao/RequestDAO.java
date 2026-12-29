package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.AccessRequest;
import util.DBConnection;
public class RequestDAO {

    private static final String INSERT_REQUEST =
            "INSERT INTO access_requests(username, user_email, file_id, request_status) VALUES(?,?,?,?)";

    private static final String SELECT_BY_ID =
            "SELECT * FROM access_requests WHERE id=?";

    private static final String SELECT_ALL =
            "SELECT * FROM access_requests";

    private static final String APPROVE_REQUEST =
            "UPDATE access_requests SET request_status='Approved' WHERE id=?";

    private static final String REJECT_REQUEST =
            "UPDATE access_requests SET request_status='Rejected' WHERE id=?";

    private static final String DELETE_REQUEST =
            "DELETE FROM access_requests WHERE id=?";

    // Save Request
    @SuppressWarnings("CallToPrintStackTrace")
    public boolean saveRequest(AccessRequest request) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(INSERT_REQUEST)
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

    // Get Request By ID
    @SuppressWarnings("CallToPrintStackTrace")
    public AccessRequest getRequestById(int id) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)
        ) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    AccessRequest request = new AccessRequest();

                    request.setId(rs.getInt("id"));
                    request.setUsername(rs.getString("username"));
                    request.setUserEmail(rs.getString("user_email"));
                    request.setFileId(rs.getInt("file_id"));
                    request.setRequestStatus(rs.getString("request_status"));

                    return request;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    // Get All Requests
    @SuppressWarnings("CallToPrintStackTrace")
    public List<AccessRequest> getAllRequests() {

        List<AccessRequest> requests = new ArrayList<>();

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(SELECT_ALL);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                AccessRequest request = new AccessRequest();

                request.setId(rs.getInt("id"));
                request.setUsername(rs.getString("username"));
                request.setUserEmail(rs.getString("user_email"));
                request.setFileId(rs.getInt("file_id"));
                request.setRequestStatus(rs.getString("request_status"));

                requests.add(request);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return requests;
    }

    // Approve Request
    @SuppressWarnings("CallToPrintStackTrace")
    public boolean approveRequest(int id) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(APPROVE_REQUEST)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Reject Request
    @SuppressWarnings("CallToPrintStackTrace")
    public boolean rejectRequest(int id) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(REJECT_REQUEST)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Delete Request
    @SuppressWarnings("CallToPrintStackTrace")
    public boolean deleteRequest(int id) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(DELETE_REQUEST)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}